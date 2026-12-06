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
import net.minecraft.block.ShulkerBoxBlock;
import net.minecraft.client.item.TooltipContext;
import net.minecraft.item.Item;
import net.minecraft.item.Items;
import net.minecraft.nbt.NbtCompound;
import net.minecraft.nbt.NbtList;
import net.minecraft.text.Text;
import net.minecraft.util.Formatting;

import java.util.Collections;
import java.util.List;

public class BuiltInShulkerBoxFactory implements TooltipFactory {

    @Override
    public String getCode() {
        return "builtin_shulker_box";
    }

    @Override
    public List<Text> getTooltipText(Item item, NbtCompound tag, TooltipContext context) {
        if (!ShulkerBoxBlock.isShulkerBox(item)) return Collections.emptyList();

        if (!tag.contains("BlockEntityTag")) return Collections.emptyList();

        NbtCompound blockEntityTag = tag.getCompound("BlockEntityTag");
        if (!blockEntityTag.contains("Items")) return Collections.emptyList();

        NbtList itemsList = blockEntityTag.getList("Items", 10);
        if (itemsList.isEmpty()) return Collections.emptyList();

        List<Text> lines = new ArrayList<>();
        lines.add(Text.translatable("text.advancednbttooltip.tooltip.shulker_box").formatted(Formatting.GRAY));
        lines.add(Text.literal("  ").append(Text.translatable("text.advancednbttooltip.tooltip.shulker_box.items", itemsList.size())).formatted(Formatting.WHITE));

        int shown = 0;
        for (int i = 0; i < itemsList.size() && shown < 5; i++) {
            NbtCompound itemTag = itemsList.getCompound(i);
            int slot = itemTag.getByte("Slot");
            int count = itemTag.getByte("Count");
            String itemId = itemTag.getString("id");
            
            net.minecraft.item.Item containedItem = net.minecraft.registry.Registries.ITEM.get(net.minecraft.util.Identifier.tryParse(itemId));
            if (containedItem != net.minecraft.item.Items.AIR) {
                lines.add(Text.literal("    ").append(Text.literal("Slot " + slot + ": ")).formatted(Formatting.DARK_GRAY)
                    .append(containedItem.getName().formatted(Formatting.WHITE))
                    .append(Text.literal(" x" + count).formatted(Formatting.GRAY)));
                shown++;
            }
        }

        if (itemsList.size() > 5) {
            lines.add(Text.literal("    ").append(Text.translatable("text.advancednbttooltip.tooltip.shulker_box.and_more", itemsList.size() - 5)).formatted(Formatting.GRAY));
        }

        return lines;
    }

    public static void register() {
        JsonTooltips.registerFactory(new BuiltInShulkerBoxFactory());
    }
}