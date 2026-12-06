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
import me.b0iizz.advancednbttooltip.config.ConfigManager;
import net.minecraft.client.item.TooltipContext;
import net.minecraft.enchantment.Enchantment;
import net.minecraft.enchantment.EnchantmentHelper;
import net.minecraft.item.Item;
import net.minecraft.item.Items;
import net.minecraft.nbt.NbtCompound;
import net.minecraft.nbt.NbtList;
import net.minecraft.registry.Registries;
import net.minecraft.text.Text;
import net.minecraft.util.Formatting;
import net.minecraft.util.Identifier;

import java.util.Collections;
import java.util.List;

public class BuiltInEnchantedBookFactory implements TooltipFactory {

    @Override
    public String getCode() {
        return "builtin_enchanted_book";
    }

    @Override
    public List<Text> getTooltipText(Item item, NbtCompound tag, TooltipContext context) {
        if (item != Items.ENCHANTED_BOOK) return Collections.emptyList();
        if (!ConfigManager.getShowMaxEnchantmentLevel()) return Collections.emptyList();

        NbtList enchList = tag.getList("StoredEnchantments", 10);
        if (enchList.isEmpty()) return Collections.emptyList();

        List<Text> lines = new ArrayList<>();
        lines.add(Text.translatable("text.advancednbttooltip.tooltip.stored_enchantments").formatted(Formatting.GRAY));

        for (int i = 0; i < enchList.size(); i++) {
            NbtCompound enchTag = enchList.getCompound(i);
            String id = enchTag.getString("id");
            int level = enchTag.getInt("lvl");

            Enchantment enchantment = Registries.ENCHANTMENT.get(Identifier.tryParse(id));
            if (enchantment == null) continue;

            int maxLevel = enchantment.getMaxLevel();
            Text enchantText = Text.translatable(enchantment.getTranslationKey());

            if (level > maxLevel) {
                lines.add(Text.literal("  ").append(enchantText).formatted(Formatting.LIGHT_PURPLE)
                    .append(Text.literal(" " + level).formatted(Formatting.GRAY)));
            } else {
                lines.add(Text.literal("  ").append(enchantText).formatted(Formatting.GRAY)
                    .append(Text.literal(" " + level + "/" + maxLevel).formatted(Formatting.DARK_GRAY)));
            }
        }

        return lines;
    }

    public static void register() {
        JsonTooltips.registerFactory(new BuiltInEnchantedBookFactory());
    }
}