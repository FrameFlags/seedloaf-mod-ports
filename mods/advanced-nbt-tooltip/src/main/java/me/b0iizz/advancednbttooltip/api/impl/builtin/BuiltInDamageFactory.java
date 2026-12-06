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
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NbtCompound;
import net.minecraft.text.Text;
import net.minecraft.util.Formatting;

import java.util.Collections;
import java.util.List;

public class BuiltInDamageFactory implements TooltipFactory {

    @Override
    public String getCode() {
        return "builtin_damage";
    }

    @Override
    public List<Text> getTooltipText(Item item, NbtCompound tag, TooltipContext context) {
        if (!item.isDamageable()) return Collections.emptyList();

        int damage = tag.getInt("Damage");
        int maxDamage = item.getMaxDamage();
        if (maxDamage <= 0) return Collections.emptyList();

        int remaining = maxDamage - damage;
        double percent = (double) remaining / maxDamage * 100;

        Text label = Text.translatable("text.advancednbttooltip.tooltip.durability").formatted(Formatting.GRAY);
        Text value = Text.translatable("text.advancednbttooltip.tooltip.durability.value", remaining, maxDamage, String.format("%.1f", percent));

        Formatting color = Formatting.GREEN;
        if (percent < 25) color = Formatting.RED;
        else if (percent < 50) color = Formatting.YELLOW;

        return List.of(label, value.formatted(color));
    }

    public static void register() {
        JsonTooltips.registerFactory(new BuiltInDamageFactory());
    }
}