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
import com.google.gson.JsonParseException;
import com.google.gson.JsonParser;
import me.b0iizz.advancednbttooltip.AdvancedNBTTooltips;
import me.b0iizz.advancednbttooltip.api.CustomTooltip;
import me.b0iizz.advancednbttooltip.api.JsonTooltips;
import net.minecraft.resource.Resource;
import net.minecraft.resource.ResourceManager;
import net.minecraft.resource.ResourceType;
import net.minecraft.util.Identifier;
import net.minecraft.util.profiler.Profiler;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.Map;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.Executor;

/**
 * Resource manager for loading JSON tooltips from resource packs.
 *
 * @author B0IIZZ
 */
public class JsonTooltipResourceManager implements net.minecraft.resource.ResourceManager.ReloadListener {
    private static final Logger LOGGER = LoggerFactory.getLogger("AdvancedNBTTooltips/JsonTooltipResourceManager");
    private static final String TOOLTIP_DIR = "tooltip";
    private final Map<Identifier, CustomTooltip> tooltips;

    public JsonTooltipResourceManager(Map<Identifier, CustomTooltip> tooltips) {
        this.tooltips = tooltips;
    }

    @Override
    public CompletableFuture<Void> reload(
            ResourceManager resourceManager,
            Executor executor,
            Executor executor2) {
        return CompletableFuture.supplyAsync(() -> {
            tooltips.clear();
            for (Identifier id : resourceManager.findResources(TOOLTIP_DIR, path -> path.getPath().endsWith(".json"))) {
                String path = id.getPath();
                if (!path.startsWith(TOOLTIP_DIR + "/")) continue;
                String name = path.substring(TOOLTIP_DIR.length() + 1, path.length() - 5);
                Identifier tooltipId = AdvancedNBTTooltips.id(name);
                try (InputStream stream = resourceManager.getResource(id).orElseThrow().getInputStream()) {
                    JsonElement element = JsonParser.parseReader(new InputStreamReader(stream));
                    if (element.isJsonObject()) {
                        CustomTooltip tooltip = JsonTooltips.getInstance().getGson().fromJson(element, CustomTooltip.class);
                        tooltips.put(tooltipId, tooltip);
                    }
                } catch (JsonParseException e) {
                    LOGGER.error("Failed to parse tooltip {}: {}", tooltipId, e.getMessage());
                } catch (Exception e) {
                    LOGGER.error("Failed to load tooltip {}", tooltipId, e);
                }
            }
            return null;
        }, executor).thenAcceptAsync(v -> {}, executor2);
    }

    @Override
    public Identifier getFabricId() {
        return AdvancedNBTTooltips.id("json_tooltip_resource_manager");
    }
}
