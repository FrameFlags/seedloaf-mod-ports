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

import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.tooltip.TooltipComponent;
import net.minecraft.text.Text;

import java.util.List;

/**
 * Utility class for tooltip rendering
 *
 * @author B0IIZZ
 */
public class TooltipRenderingUtils {

	/**
	 * Renders a list of tooltip components
	 *
	 * @param context The draw context
	 * @param components The tooltip components
	 * @param x The x position
	 * @param y The y position
	 * @param color The color
	 */
	public static void renderTooltip(DrawContext context, List<TooltipComponent> components, int x, int y, int color) {
		context.drawTooltip(MinecraftClient.getInstance().textRenderer, components, x, y, color);
	}

	/**
	 * Gets the width of a tooltip
	 *
	 * @param components The tooltip components
	 * @return The width
	 */
	public static int getTooltipWidth(List<TooltipComponent> components) {
		int width = 0;
		for (TooltipComponent component : components) {
			int w = component.getWidth(MinecraftClient.getInstance().textRenderer);
			if (w > width)
				width = w;
		}
		return width;
	}

	/**
	 * Gets the height of a tooltip
	 *
	 * @param components The tooltip components
	 * @return The height
	 */
	public static int getTooltipHeight(List<TooltipComponent> components) {
		int height = 0;
		for (TooltipComponent component : components) {
			height += component.getHeight();
		}
		return height;
	}

}
