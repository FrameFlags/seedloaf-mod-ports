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
package me.b0iizz.advancednbttooltip.gui;

import com.mojang.logging.LogUtils;
import me.b0iizz.advancednbttooltip.AdvancedNBTTooltips;
import me.b0iizz.advancednbttooltip.api.JsonTooltips;
import me.b0iizz.advancednbttooltip.api.TooltipFactory;
import me.b0iizz.advancednbttooltip.config.ConfigManager;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.tooltip.TooltipComponent;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NbtCompound;
import net.minecraft.nbt.NbtElement;
import net.minecraft.nbt.NbtList;
import net.minecraft.nbt.NbtString;
import net.minecraft.text.Text;
import net.minecraft.util.Formatting;
import org.slf4j.Logger;

import java.util.*;
import java.util.stream.Collectors;

public class TooltipHandler {
    private static final Logger LOGGER = LogUtils.getLogger();

    public static void addNBTComponents(ItemStack stack, List<Text> tooltip) {
        if (stack.isEmpty()) return;

        NbtCompound tag = stack.getNbt();
        if (tag == null) return;

        if (ConfigManager.overrideHideFlags()) {
            int hideFlags = tag.getInt("HideFlags");
            int mask = ConfigManager.getHideflagOverrideBitmask();
            if ((hideFlags & mask) == mask) {
                return;
            }
        }

        List<Text> nbtLines = new ArrayList<>();

        if (ConfigManager.getConfig().general.enableTooltips) {
            nbtLines.addAll(getNBTTooltipLines(tag, 0));
        }

        for (TooltipFactory factory : JsonTooltips.getRegisteredFactories()) {
            if (ConfigManager.isEnabled(AdvancedNBTTooltips.id(factory.getCode()))) {
                try {
                    List<Text> customLines = factory.getTooltipText(stack.getItem(), tag, MinecraftClient.getInstance().world);
                    if (!customLines.isEmpty()) {
                        nbtLines.addAll(customLines);
                    }
                } catch (Exception e) {
                    LOGGER.error("Error in tooltip factory: " + factory.getCode(), e);
                }
            }
        }

        if (!nbtLines.isEmpty()) {
            if (ConfigManager.getTooltipPosition() == AdvancedNBTTooltips.TooltipPosition.TOP) {
                tooltip.addAll(0, nbtLines);
            } else {
                tooltip.addAll(nbtLines);
            }
        }
    }

    public static List<Text> getNBTTooltipLines(NbtCompound tag, int depth) {
        List<Text> lines = new ArrayList<>();
        if (depth > 3) {
            lines.add(Text.literal("  ").append(Text.literal("... (max depth reached)").formatted(Formatting.GRAY)));
            return lines;
        }

        String indent = "  ".repeat(depth + 1);

        for (String key : tag.getKeys()) {
            NbtElement element = tag.get(key);
            if (element == null) continue;

            Text keyText = Text.literal(indent + key + ": ").formatted(Formatting.DARK_AQUA);
            Text valueText = getElementText(element, depth + 1);
            lines.add(keyText.append(valueText));
        }

        return lines;
    }

    private static Text getElementText(NbtElement element, int depth) {
        String indent = "  ".repeat(depth + 1);

        switch (element.getType()) {
            case COMPOUND:
                NbtCompound compound = (NbtCompound) element;
                if (compound.isEmpty()) {
                    return Text.literal("{}").formatted(Formatting.GREEN);
                }
                return Text.literal("{").formatted(Formatting.GREEN);
            case LIST:
                NbtList list = (NbtList) element;
                if (list.isEmpty()) {
                    return Text.literal("[]").formatted(Formatting.GREEN);
                }
                return Text.literal("[").formatted(Formatting.GREEN);
            case STRING:
                return Text.literal("\"" + ((NbtString) element).asString() + "\"").formatted(Formatting.GREEN);
            case BYTE:
                return Text.literal(element.asNumber().byteValue() + "b").formatted(Formatting.AQUA);
            case SHORT:
                return Text.literal(element.asNumber().shortValue() + "s").formatted(Formatting.AQUA);
            case INT:
                return Text.literal(element.asNumber().intValue() + "").formatted(Formatting.AQUA);
            case LONG:
                return Text.literal(element.asNumber().longValue() + "L").formatted(Formatting.AQUA);
            case FLOAT:
                return Text.literal(element.asNumber().floatValue() + "f").formatted(Formatting.AQUA);
            case DOUBLE:
                return Text.literal(element.asNumber().doubleValue() + "d").formatted(Formatting.AQUA);
            case BYTE_ARRAY:
                return Text.literal("[B; ...]").formatted(Formatting.GREEN);
            case INT_ARRAY:
                return Text.literal("[I; ...]").formatted(Formatting.GREEN);
            case LONG_ARRAY:
                return Text.literal("[L; ...]").formatted(Formatting.GREEN);
            default:
                return Text.literal(element.asString()).formatted(Formatting.GRAY);
        }
    }
}