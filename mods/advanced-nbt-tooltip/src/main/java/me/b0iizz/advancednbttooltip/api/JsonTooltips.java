/*	MIT License

	Copyright (c) 2020-present b0iizz

	Permission is hereby granted, free of charge, to any person obtaining a copy
	of this software and associated documentation files (the "Software"), to deal
	in the Software without restriction, including without limitation the rights
	to use, copy, modify, merge, publish, distribute, sublicense, and/or sell
	copies of the Software, and to permit persons to whom the Software is
	furnished to do so, subject to the following conditions:

	The above copyright notice and this permission notice shall be included in all
	copies or substantial portions of the Software.

	THE SOFTWARE IS PROVIDED "AS IS", WITHOUT WARRANTY OF ANY KIND, EXPRESS OR
	IMPLIED, INCLUDING BUT NOT LIMITED TO THE WARRANTIES OF MERCHANTABILITY,
	FITNESS FOR A PARTICULAR PURPOSE AND NONINFRINGEMENT. IN NO EVENT SHALL THE
	AUTHORS OR COPYRIGHT HOLDERS BE LIABLE FOR ANY CLAIM, DAMAGES OR OTHER
	LIABILITY, WHETHER IN AN ACTION OF CONTRACT, TORT OR OTHERWISE, ARISING FROM,
	OUT OF OR IN CONNECTION WITH THE SOFTWARE OR THE USE OR OTHER DEALINGS IN THE
	SOFTWARE.
*/
package me.b0iizz.advancednbttooltip.api;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParseException;
import me.b0iizz.advancednbttooltip.AdvancedNBTTooltips;
import net.minecraft.client.item.TooltipContext;
import net.minecraft.item.Item;
import net.minecraft.nbt.NbtCompound;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;

import java.util.*;
import java.util.function.Function;

/**
 * The class handling all JSON tooltips.
 *
 * @author B0IIZZ
 */
public class JsonTooltips {

	private static JsonTooltips instance;

	private final Map<String, Function<JsonObject, TooltipFactory>> factories = new HashMap<>();
	private final Map<String, Function<JsonObject, TooltipCondition>> conditions = new HashMap<>();

	/**
	 * @return The singleton instance of this class
	 */
	public static JsonTooltips getInstance() {
		if (instance == null)
			instance = new JsonTooltips();
		return instance;
	}

	/**
	 * Registers a new factory
	 *
	 * @param clazz The class of the factory to register
	 */
	public void registerFactory(Class<? extends TooltipFactory> clazz) {
		TooltipCode code = clazz.getAnnotation(TooltipCode.class);
		if (code == null)
			throw new IllegalArgumentException("Class " + clazz.getName() + " does not have a @TooltipCode annotation");
		factories.put(code.value(), json -> {
			try {
				return clazz.getDeclaredConstructor().newInstance();
			} catch (Exception e) {
				throw new RuntimeException(e);
			}
		});
	}

	/**
	 * Registers a new condition
	 *
	 * @param clazz The class of the condition to register
	 */
	public void registerCondition(Class<? extends TooltipCondition> clazz) {
		TooltipCode code = clazz.getAnnotation(TooltipCode.class);
		if (code == null)
			throw new IllegalArgumentException("Class " + clazz.getName() + " does not have a @TooltipCode annotation");
		conditions.put(code.value(), json -> {
			try {
				return clazz.getDeclaredConstructor().newInstance();
			} catch (Exception e) {
				throw new RuntimeException(e);
			}
		});
	}

	/**
	 * Parses a JSON object into a CustomTooltip
	 *
	 * @param json The JSON object to parse
	 * @return The parsed CustomTooltip
	 */
	public CustomTooltip parse(JsonObject json) {
		CustomTooltip tooltip = new CustomTooltipImpl();

		if (json.has("text")) {
			JsonElement text = json.get("text");
			if (text.isJsonArray()) {
				text.getAsJsonArray().forEach(e -> {
					if (e.isJsonObject())
						tooltip.addText(parseFactory(e.getAsJsonObject()));
				});
			} else if (text.isJsonObject()) {
				tooltip.addText(parseFactory(text.getAsJsonObject()));
			}
		}

		if (json.has("condition")) {
			JsonElement condition = json.get("condition");
			if (condition.isJsonArray()) {
				condition.getAsJsonArray().forEach(e -> {
					if (e.isJsonObject())
						tooltip.addCondition(parseCondition(e.getAsJsonObject()));
				});
			} else if (condition.isJsonObject()) {
				tooltip.addCondition(parseCondition(condition.getAsJsonObject()));
			}
		}

		return tooltip;
	}

	/**
	 * Parses a JSON object into a TooltipFactory
	 *
	 * @param json The JSON object to parse
	 * @return The parsed TooltipFactory
	 */
	public TooltipFactory parseFactory(JsonObject json) {
		if (!json.has("type"))
			throw new JsonParseException("Missing 'type' field in factory");

		String type = json.get("type").getAsString();
		Function<JsonObject, TooltipFactory> factory = factories.get(type);
		if (factory == null)
			throw new JsonParseException("Unknown factory type: " + type);

		return factory.apply(json);
	}

	/**
	 * Parses a JSON object into a TooltipCondition
	 *
	 * @param json The JSON object to parse
	 * @return The parsed TooltipCondition
	 */
	public TooltipCondition parseCondition(JsonObject json) {
		if (!json.has("type"))
			throw new JsonParseException("Missing 'type' field in condition");

		String type = json.get("type").getAsString();
		Function<JsonObject, TooltipCondition> condition = conditions.get(type);
		if (condition == null)
			throw new JsonParseException("Unknown condition type: " + type);

		return condition.apply(json);
	}

	/**
	 * Annotation used to mark a class as a tooltip factory or condition
	 */
	@java.lang.annotation.Retention(java.lang.annotation.RetentionPolicy.RUNTIME)
	@java.lang.annotation.Target(java.lang.annotation.ElementType.TYPE)
	public @interface TooltipCode {
		String value();
	}

	/**
	 * Implementation of CustomTooltip
	 */
	private static class CustomTooltipImpl implements CustomTooltip {
		private final List<TooltipFactory> factories = new ArrayList<>();
		private final List<TooltipCondition> conditions = new ArrayList<>();

		@Override
		public CustomTooltip addText(TooltipFactory text) {
			factories.add(text);
			return this;
		}

		@Override
		public CustomTooltip addCondition(TooltipCondition condition) {
			conditions.add(condition);
			return this;
		}

		@Override
		public boolean test(Item item, NbtCompound tag, TooltipContext context) {
			for (TooltipCondition condition : conditions) {
				if (!condition.test(item, tag, context))
					return false;
			}
			return true;
		}

		@Override
		public List<Text> getTooltip(Item item, NbtCompound tag, TooltipContext context) {
			if (!test(item, tag, context))
				return Collections.emptyList();

			List<Text> result = new ArrayList<>();
			for (TooltipFactory factory : factories) {
				result.addAll(factory.getTooltipText(item, tag, context));
			}
			return result;
		}

		@Override
		public List<Text> getTooltipText(Item item, NbtCompound tag, TooltipContext context) {
			return getTooltip(item, tag, context);
		}
	}
}
