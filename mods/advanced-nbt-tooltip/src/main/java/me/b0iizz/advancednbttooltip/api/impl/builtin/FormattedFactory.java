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

import me.b0iizz.advancednbttooltip.api.JsonTooltips.TooltipCode;
import me.b0iizz.advancednbttooltip.api.TooltipFactory;
import net.minecraft.client.item.TooltipContext;
import net.minecraft.item.Item;
import net.minecraft.nbt.NbtCompound;
import net.minecraft.text.Text;
import net.minecraft.util.Formatting;

import java.util.ArrayList;
import java.util.List;

/**
 * @author B0IIZZ
 */
@TooltipCode("builtin_formatted")
public class FormattedFactory implements TooltipFactory {

	private String text = "";
	private Formatting formatting = Formatting.WHITE;
	private boolean italic = false;
	private boolean bold = false;
	private boolean underlined = false;
	private boolean strikethrough = false;
	private boolean obfuscated = false;

	public void setText(String text) {
		this.text = text;
	}

	public void setFormatting(Formatting formatting) {
		this.formatting = formatting;
	}

	public void setItalic(boolean italic) {
		this.italic = italic;
	}

	public void setBold(boolean bold) {
		this.bold = bold;
	}

	public void setUnderlined(boolean underlined) {
		this.underlined = underlined;
	}

	public void setStrikethrough(boolean strikethrough) {
		this.strikethrough = strikethrough;
	}

	public void setObfuscated(boolean obfuscated) {
		this.obfuscated = obfuscated;
	}

	@Override
	public List<Text> getTooltipText(Item item, NbtCompound tag, TooltipContext context) {
		List<Text> result = new ArrayList<>();
		Text t = Text.literal(text);
		if (formatting != null)
			t = t.formatted(formatting);
		if (italic)
			t = t.formatted(Formatting.ITALIC);
		if (bold)
			t = t.formatted(Formatting.BOLD);
		if (underlined)
			t = t.formatted(Formatting.UNDERLINE);
		if (strikethrough)
			t = t.formatted(Formatting.STRIKETHROUGH);
		if (obfuscated)
			t = t.formatted(Formatting.OBFUSCATED);
		result.add(t);
		return result;
	}

}
