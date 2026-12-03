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
package me.b0iizz.advancednbttooltip.api.impl.builtin;

import me.b0iizz.advancednbttooltip.api.JsonTooltips;
import me.b0iizz.advancednbttooltip.api.JsonTooltips.TooltipCode;
import me.b0iizz.advancednbttooltip.api.TooltipCondition;
import me.b0iizz.advancednbttooltip.api.TooltipFactory;
import net.minecraft.client.item.TooltipContext;
import net.minecraft.item.Item;
import net.minecraft.nbt.NbtCompound;
import net.minecraft.text.Text;

import java.util.ArrayList;
import java.util.List;

/**
 * @author B0IIZZ
 */
@TooltipCode("builtin_conditional")
public class ConditionalFactory implements TooltipFactory {

	private final List<TooltipCondition> conditions = new ArrayList<>();
	private final List<TooltipFactory> factories = new ArrayList<>();

	public void addCondition(TooltipCondition condition) {
		conditions.add(condition);
	}

	public void addFactory(TooltipFactory factory) {
		factories.add(factory);
	}

	@Override
	public List<Text> getTooltipText(Item item, NbtCompound tag, TooltipContext context) {
		for (TooltipCondition condition : conditions) {
			if (!condition.test(item, tag, context))
				return Collections.emptyList();
		}

		List<Text> result = new ArrayList<>();
		for (TooltipFactory factory : factories) {
			result.addAll(factory.getTooltipText(item, tag, context));
		}
		return result;
	}

	public static class Parser {
		public static ConditionalFactory parse(JsonTooltips jsonTooltips, com.google.gson.JsonObject json) {
			ConditionalFactory factory = new ConditionalFactory();
			if (json.has("condition")) {
				com.google.gson.JsonElement condition = json.get("condition");
				if (condition.isJsonArray()) {
					condition.getAsJsonArray().forEach(e -> {
						if (e.isJsonObject())
							factory.addCondition(jsonTooltips.parseCondition(e.getAsJsonObject()));
					});
				} else if (condition.isJsonObject()) {
					factory.addCondition(jsonTooltips.parseCondition(condition.getAsJsonObject()));
				}
			}
			if (json.has("text")) {
				com.google.gson.JsonElement text = json.get("text");
				if (text.isJsonArray()) {
					text.getAsJsonArray().forEach(e -> {
						if (e.isJsonObject())
							factory.addFactory(jsonTooltips.parseFactory(e.getAsJsonObject()));
					});
				} else if (text.isJsonObject()) {
					factory.addFactory(jsonTooltips.parseFactory(text.getAsJsonObject()));
				}
			}
			return factory;
		}
	}

}