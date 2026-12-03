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

import me.b0iizz.advancednbttooltip.AdvancedNBTTooltips;
import me.b0iizz.advancednbttooltip.config.ConfigManager;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.tooltip.TooltipComponent;
import net.minecraft.item.ItemStack;
import net.minecraft.text.Text;

import java.util.List;

/**
 * Renders custom tooltips for items in the HUD
 *
 * @author B0IIZZ
 */
public class CustomTooltipRenderer {

	/**
	 * Renders the tooltip for an item stack
	 *
	 * @param context The draw context
	 * @param stack The item stack
	 * @param x The x position
	 * @param y The y position
	 */
	public static void renderTooltip(DrawContext context, ItemStack stack, int x, int y) {
		if (!ConfigManager.isHudRenderingEnabled())
			return;

		List<TooltipComponent> tooltip = AdvancedNBTTooltips.getTooltipComponents(stack);
		if (tooltip.isEmpty())
			return;

		int lineLimit = ConfigManager.getHudTooltipLineLimt();
		if (tooltip.size() > lineLimit)
			tooltip = tooltip.subList(0, lineLimit);

		int color = ConfigManager.getHudTooltipColor();
		context.drawTooltip(MinecraftClient.getInstance().textRenderer, tooltip, x, y, color);
	}

}
