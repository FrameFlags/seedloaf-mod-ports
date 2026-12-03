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
import me.b0iizz.advancednbttooltip.api.CustomTooltip;
import me.b0iizz.advancednbttooltip.config.ConfigManager;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;

import java.util.List;

/**
 * Screen for managing tooltips
 *
 * @author B0IIZZ
 */
public class TooltipsScreen extends Screen {

	private final Screen parent;
	private List<CustomTooltip> tooltips;
	private int selectedIndex = -1;

	/**
	 * Creates a new TooltipsScreen
	 *
	 * @param parent The parent screen
	 */
	public TooltipsScreen(Screen parent) {
		super(Text.translatable("gui." + AdvancedNBTTooltips.modid + ".tooltips.title"));
		this.parent = parent;
	}

	@Override
	protected void init() {
		tooltips = AdvancedNBTTooltips.getRegisteredTooltips().stream()
				.map(Map.Entry::getValue)
				.toList();

		int y = 40;
		for (int i = 0; i < tooltips.size(); i++) {
			final int index = i;
			CustomTooltip tooltip = tooltips.get(i);
			Identifier id = AdvancedNBTTooltips.getRegisteredTooltips().stream()
					.filter(e -> e.getValue() == tooltip)
					.map(Map.Entry::getKey)
					.findFirst()
					.orElse(AdvancedNBTTooltips.id("unknown"));

			boolean enabled = ConfigManager.isEnabled(id);
			ButtonWidget button = ButtonWidget.builder(Text.literal((enabled ? "§a" : "§c") + id.toString()), btn -> {
				ConfigManager.toggle(id);
				btn.setMessage(Text.literal((ConfigManager.isEnabled(id) ? "§a" : "§c") + id.toString()));
			}).dimensions(width / 2 - 100, y, 200, 20).build();
			addDrawableChild(button);
			y += 24;
		}

		addDrawableChild(ButtonWidget.builder(Text.translatable("gui.done"), btn -> {
			client.setScreen(parent);
		}).dimensions(width / 2 - 100, height - 30, 200, 20).build());
	}

	@Override
	public void close() {
		client.setScreen(parent);
	}

}