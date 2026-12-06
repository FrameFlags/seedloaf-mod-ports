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
import net.minecraft.nbt.NbtCompound;
import net.minecraft.nbt.NbtList;
import net.minecraft.nbt.NbtString;
import net.minecraft.text.Text;
import net.minecraft.util.Formatting;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class BuiltInLoreFactory implements TooltipFactory {

    @Override
    public String getCode() {
        return "builtin_lore";
    }

    @Override
    public List<Text> getTooltipText(Item item, NbtCompound tag, TooltipContext context) {
        if (!tag.contains("display")) return Collections.emptyList();

        NbtCompound displayTag = tag.getCompound("display");
        if (!displayTag.contains("Lore")) return Collections.emptyList();

        NbtList loreList = displayTag.getList("Lore", 8);
        if (loreList.isEmpty()) return Collections.emptyList();

        List<Text> lines = new ArrayList<>();
        lines.add(Text.translatable("text.advancednbttooltip.tooltip.lore").formatted(Formatting.GRAY));

        for (int i = 0; i < loreList.size(); i++) {
            NbtString loreStr = (NbtString) loreList.get(i);
            Text lore = Text.Serializer.fromJson(loreStr.asString());
            lines.add(Text.literal("  ").append(lore).formatted(Formatting.DARK_PURPLE));
        }

        return lines;
    }

    public static void register() {
        JsonTooltips.registerFactory(new BuiltInLoreFactory());
    }
}