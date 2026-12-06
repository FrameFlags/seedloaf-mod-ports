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
import me.b0iizz.advancednbttooltip.api.TooltipFactory;
import net.minecraft.client.item.TooltipContext;
import net.minecraft.item.Item;
import net.minecraft.item.Items;
import net.minecraft.nbt.NbtCompound;
import net.minecraft.nbt.NbtList;
import net.minecraft.text.Text;
import net.minecraft.util.Formatting;

import java.util.Collections;
import java.util.List;

public class BuiltInFireworkFactory implements TooltipFactory {

    @Override
    public String getCode() {
        return "builtin_firework";
    }

    @Override
    public List<Text> getTooltipText(Item item, NbtCompound tag, TooltipContext context) {
        if (item != Items.FIREWORK_ROCKET && item != Items.FIREWORK_STAR) return Collections.emptyList();

        if (!tag.contains("Fireworks")) return Collections.emptyList();

        NbtCompound fireworksTag = tag.getCompound("Fireworks");
        NbtList explosionsList = fireworksTag.getList("Explosions", 10);
        if (explosionsList.isEmpty()) return Collections.emptyList();

        List<Text> lines = new ArrayList<>();
        lines.add(Text.translatable("text.advancednbttooltip.tooltip.firework").formatted(Formatting.GRAY));

        int flightDuration = fireworksTag.getByte("Flight");
        if (flightDuration > 0) {
            lines.add(Text.literal("  ").append(Text.translatable("text.advancednbttooltip.tooltip.firework.flight", flightDuration)).formatted(Formatting.AQUA));
        }

        for (int i = 0; i < explosionsList.size(); i++) {
            NbtCompound explosion = explosionsList.getCompound(i);
            int type = explosion.getByte("Type");
            NbtList colors = explosion.getList("Colors", 3);
            NbtList fadeColors = explosion.getList("FadeColors", 3);
            boolean flicker = explosion.getBoolean("Flicker");
            boolean trail = explosion.getBoolean("Trail");

            String typeName = switch (type) {
                case 0 -> "small_ball";
                case 1 -> "large_ball";
                case 2 -> "star";
                case 3 -> "creeper";
                case 4 -> "burst";
                default -> "unknown";
            };

            Text explosionText = Text.translatable("text.advancednbttooltip.tooltip.firework.type." + typeName).formatted(Formatting.WHITE);
            
            if (!colors.isEmpty()) {
                StringBuilder colorStr = new StringBuilder();
                for (int j = 0; j < colors.size(); j++) {
                    if (j > 0) colorStr.append(", ");
                    colorStr.append(String.format("#%06X", colors.getInt(j)));
                }
                explosionText = explosionText.append(Text.literal(" [").formatted(Formatting.GRAY))
                    .append(Text.literal(colorStr.toString()).formatted(Formatting.YELLOW))
                    .append(Text.literal("]").formatted(Formatting.GRAY));
            }

            lines.add(Text.literal("  ").append(explosionText));
        }

        return lines;
    }

    public static void register() {
        JsonTooltips.registerFactory(new BuiltInFireworkFactory());
    }
}