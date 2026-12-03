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
 * Renders HUD tooltips for items in the world
 *
 * @author B0IIZZ
 */
public class HudTooltipRenderer {

	private static boolean renderingHud = false;

	/**
	 * Sets up the HUD tooltip renderer
	 */
	public static void setup() {
		// Setup is done in the mixin
	}

	/**
	 * Renders the HUD tooltip
	 *
	 * @param context The draw context
	 */
	public static void render(DrawContext context) {
		if (!ConfigManager.isHudRenderingEnabled())
			return;

		ItemStack stack = HudTooltipPicker.getTargetStack();
		if (stack == null || stack.isEmpty())
			return;

		renderingHud = true;

		List<TooltipComponent> tooltip = AdvancedNBTTooltips.getTooltipComponents(stack);
		if (tooltip.isEmpty()) {
			renderingHud = false;
			return;
		}

		int lineLimit = ConfigManager.getHudTooltipLineLimt();
		if (tooltip.size() > lineLimit)
			tooltip = tooltip.subList(0, lineLimit);

		int x, y;
		MinecraftClient client = MinecraftClient.getInstance();
		int width = client.getWindow().getScaledWidth();
		int height = client.getWindow().getScaledHeight();

		switch (ConfigManager.getHudTooltipPosition()) {
			case TOP_LEFT -> {
				x = 10;
				y = 10;
			}
			case TOP_RIGHT -> {
				x = width - 10;
				y = 10;
			}
			case BOTTOM_LEFT -> {
				x = 10;
				y = height - 10;
			}
			case BOTTOM_RIGHT -> {
				x = width - 10;
				y = height - 10;
			}
			default -> {
				x = width / 2;
				y = height / 2;
			}
		}

		int color = ConfigManager.getHudTooltipColor();
		context.drawTooltip(client.textRenderer, tooltip, x, y, color);

		renderingHud = false;
	}

	/**
	 * Checks if we're currently rendering a HUD tooltip
	 *
	 * @return true if rendering HUD tooltip
	 */
	public static boolean isRenderingHud() {
		return renderingHud;
	}

	/**
	 * Enum for HUD tooltip position
	 */
	public enum HudTooltipPosition {
		TOP_LEFT,
		TOP_RIGHT,
		BOTTOM_LEFT,
		BOTTOM_RIGHT,
		CENTER
	}

	/**
	 * Enum for HUD tooltip Z-index
	 */
	public enum HudTooltipZIndex {
		TOP,
		BOTTOM
	}

}
