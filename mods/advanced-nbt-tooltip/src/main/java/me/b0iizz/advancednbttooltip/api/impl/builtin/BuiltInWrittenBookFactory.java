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
import net.minecraft.nbt.NbtString;
import net.minecraft.text.Text;
import net.minecraft.util.Formatting;

import java.util.Collections;
import java.util.List;

public class BuiltInWrittenBookFactory implements TooltipFactory {

    @Override
    public String getCode() {
        return "builtin_written_book";
    }

    @Override
    public List<Text> getTooltipText(Item item, NbtCompound tag, TooltipContext context) {
        if (item != Items.WRITTEN_BOOK) return Collections.emptyList();

        if (!tag.contains("author") && !tag.contains("title") && !tag.contains("pages")) {
            return Collections.emptyList();
        }

        List<Text> lines = new ArrayList<>();
        lines.add(Text.translatable("text.advancednbttooltip.tooltip.written_book").formatted(Formatting.GRAY));

        if (tag.contains("title")) {
            String titleJson = tag.getString("title");
            Text title = Text.Serializer.fromJson(titleJson);
            lines.add(Text.literal("  ").append(Text.translatable("text.advancednbttooltip.tooltip.written_book.title")).formatted(Formatting.WHITE)
                .append(Text.literal(": ")).append(title).formatted(Formatting.GRAY));
        }

        if (tag.contains("author")) {
            String author = tag.getString("author");
            lines.add(Text.literal("  ").append(Text.translatable("text.advancednbttooltip.tooltip.written_book.author")).formatted(Formatting.WHITE)
                .append(Text.literal(": ")).append(Text.literal(author)).formatted(Formatting.GRAY));
        }

        if (tag.contains("pages")) {
            NbtList pages = tag.getList("pages", 8);
            lines.add(Text.literal("  ").append(Text.translatable("text.advancednbttooltip.tooltip.written_book.pages", pages.size())).formatted(Formatting.GRAY));
        }

        return lines;
    }

    public static void register() {
        JsonTooltips.registerFactory(new BuiltInWrittenBookFactory());
    }
}