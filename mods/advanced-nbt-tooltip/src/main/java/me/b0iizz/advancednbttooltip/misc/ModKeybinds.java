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
package me.b0iizz.advancednbttooltip.misc;

import me.b0iizz.advancednbttooltip.AdvancedNBTTooltips;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.text.Text;
import org.lwjgl.glfw.GLFW;

/**
 * Handles keybindings for the mod
 *
 * @author B0IIZZ
 */
public class ModKeybinds {

	public static KeyBinding toggleTooltips;
	public static KeyBinding toggleHud;
	public static KeyBinding openTooltipsScreen;

	/**
	 * Initializes the keybindings
	 */
	public static void initKeyBindings() {
		toggleTooltips = KeyBindingHelper.registerKeyBinding(new KeyBinding(
			"key." + AdvancedNBTTooltips.modid + ".toggle_tooltips",
			GLFW.GLFW_KEY_UNKNOWN,
			"category." + AdvancedNBTTooltips.modid + ".general"
		));

		toggleHud = KeyBindingHelper.registerKeyBinding(new KeyBinding(
			"key." + AdvancedNBTTooltips.modid + ".toggle_hud",
			GLFW.GLFW_KEY_UNKNOWN,
			"category." + AdvancedNBTTooltips.modid + ".general"
		));

		openTooltipsScreen = KeyBindingHelper.registerKeyBinding(new KeyBinding(
			"key." + AdvancedNBTTooltips.modid + ".open_tooltips_screen",
			GLFW.GLFW_KEY_UNKNOWN,
			"category." + AdvancedNBTTooltips.modid + ".general"
		));
	}

	/**
	 * Updates the keybindings
	 */
	public static void updateKeyBindings() {
		if (toggleTooltips.wasPressed()) {
			// Toggle tooltips
		}
		if (toggleHud.wasPressed()) {
			// Toggle HUD
		}
		if (openTooltipsScreen.wasPressed()) {
			// Open tooltips screen
		}
	}

}
