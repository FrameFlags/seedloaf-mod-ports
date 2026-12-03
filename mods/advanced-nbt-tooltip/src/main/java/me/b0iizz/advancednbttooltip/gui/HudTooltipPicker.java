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
import net.minecraft.client.gui.hud.InGameHud;
import net.minecraft.client.render.Camera;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.entity.Entity;
import net.minecraft.entity.decoration.ItemFrameEntity;
import net.minecraft.entity.item.ItemEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.util.hit.EntityHitResult;
import net.minecraft.util.hit.HitResult;
import net.minecraft.util.math.Vec3d;

/**
 * Picks the item to show HUD tooltip for
 *
 * @author B0IIZZ
 */
public class HudTooltipPicker {

	private static ItemEntity targetItemEntity;
	private static ItemFrameEntity targetItemFrame;

	/**
	 * Sets up the HUD tooltip picker
	 */
	public static void setup() {
		// Setup is done in the mixin
	}

	/**
	 * Gets the item stack to show tooltip for
	 *
	 * @return The item stack, or null if none
	 */
	public static ItemStack getTargetStack() {
		if (!ConfigManager.isHudRenderingEnabled())
			return null;

		MinecraftClient client = MinecraftClient.getInstance();
		if (client.player == null || client.world == null)
			return null;

		HitResult hitResult = client.crosshairTarget;
		if (hitResult == null || hitResult.getType() != HitResult.Type.ENTITY)
			return null;

		EntityHitResult entityHit = (EntityHitResult) hitResult;
		Entity entity = entityHit.getEntity();

		if (entity instanceof ItemEntity itemEntity) {
			if (!ConfigManager.getDroppedItemToggle())
				return null;
			targetItemEntity = itemEntity;
			return itemEntity.getStack();
		} else if (entity instanceof ItemFrameEntity itemFrame) {
			if (!ConfigManager.getItemFrameToggle())
				return null;
			targetItemFrame = itemFrame;
			return itemFrame.getHeldItemStack();
		}

		return null;
	}

	/**
	 * Checks if we're currently rendering a HUD tooltip
	 *
	 * @return true if rendering HUD tooltip
	 */
	public static boolean isRenderingHud() {
		return targetItemEntity != null || targetItemFrame != null;
	}

	/**
	 * Clears the target
	 */
	public static void clearTarget() {
		targetItemEntity = null;
		targetItemFrame = null;
	}

}
