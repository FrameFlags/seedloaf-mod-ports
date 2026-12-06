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
import com.google.gson.JsonParser;
import com.mojang.logging.LogUtils;
import me.b0iizz.advancednbttooltip.AdvancedNBTTooltips;
import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.resource.ResourceManager;
import net.minecraft.resource.ResourceType;
import net.minecraft.util.Identifier;
import org.slf4j.Logger;

import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.*;
import java.util.stream.Collectors;

public class JsonTooltips {
    private static final Logger LOGGER = LogUtils.getLogger();
    private static final List<TooltipFactory> REGISTERED_FACTORIES = new ArrayList<>();
    private static final Map<String, TooltipFactory> FACTORY_MAP = new HashMap<>();

    public static void registerFactory(TooltipFactory factory) {
        if (FACTORY_MAP.containsKey(factory.getCode())) {
            LOGGER.warn("Tooltip factory with code '{}' already registered", factory.getCode());
            return;
        }
        REGISTERED_FACTORIES.add(factory);
        FACTORY_MAP.put(factory.getCode(), factory);
        LOGGER.info("Registered tooltip factory: {}", factory.getCode());
    }

    public static List<TooltipFactory> getRegisteredFactories() {
        return Collections.unmodifiableList(REGISTERED_FACTORIES);
    }

    public static TooltipFactory getFactory(String code) {
        return FACTORY_MAP.get(code);
    }

    public static void loadJsonTooltips(ResourceManager resourceManager) {
    }

    @FunctionalInterface
    public interface TooltipCode {
        String value();
    }
}