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
package me.b0iizz.advancednbttooltip.misc;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import me.b0iizz.advancednbttooltip.AdvancedNBTTooltips;
import me.b0iizz.advancednbttooltip.api.CustomTooltip;
import me.b0iizz.advancednbttooltip.api.JsonTooltips;
import net.minecraft.resource.ResourceManager;
import net.minecraft.resource.ResourceReloader;
import net.minecraft.util.Identifier;
import net.minecraft.util.profiler.Profiler;

import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.Map;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.Executor;

/**
 * Resource manager for JSON tooltips
 *
 * @author B0IIZZ
 */
public class JsonTooltipResourceManager implements ResourceReloader {

	private final Map<Identifier, CustomTooltip> tooltips;

	/**
	 * Creates a new JsonTooltipResourceManager
	 *
	 * @param tooltips The map to store tooltips in
	 */
	public JsonTooltipResourceManager(Map<Identifier, CustomTooltip> tooltips) {
		this.tooltips = tooltips;
	}

	@Override
	public CompletableFuture<Void> reload(
		Synchronizer synchronizer,
		ResourceManager resourceManager,
		Executor prepareExecutor,
		Executor applyExecutor
	) {
		return CompletableFuture.supplyAsync(() -> {
			tooltips.clear();

			for (Identifier id : resourceManager.findResources("tooltips", path -> path.getPath().endsWith(".json"))) {
				try (InputStream stream = resourceManager.getResource(id).orElseThrow().getInputStream()) {
					JsonElement element = JsonParser.parseReader(new InputStreamReader(stream));
					if (element.isJsonObject()) {
						CustomTooltip tooltip = JsonTooltips.getInstance().parse(element.getAsJsonObject());
						tooltips.put(id, tooltip);
					}
				} catch (Exception e) {
					System.err.println("Failed to load tooltip: " + id);
					e.printStackTrace();
				}
			}

			return null;
		}, prepareExecutor).thenCompose(synchronizer::whenPrepared);
	}

	@Override
	public String getName() {
		return "Advanced NBT Tooltips - JSON Tooltips";
	}

}