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
import me.b0iizz.advancednbttooltip.config.ConfigManager;
import me.b0iizz.advancednbttooltip.gui.TooltipsScreen;
import me.shedaniel.clothconfig2.api.ConfigBuilder;
import me.shedaniel.clothconfig2.api.ConfigCategory;
import me.shedaniel.clothconfig2.api.ConfigEntryBuilder;
import me.shedaniel.clothconfig2.gui.entries.TextListEntry;
import me.shedaniel.clothconfig2.impl.builders.SubCategoryBuilder;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.text.Text;
import terraformersmc.modmenu.api.ConfigScreenFactory;
import terraformersmc.modmenu.api.ModMenuApi;

/**
 * ModMenu integration
 *
 * @author B0IIZZ
 */
public class ModMenuEntry implements ModMenuApi {

	@Override
	public ConfigScreenFactory<?> getModConfigScreenFactory() {
		return parent -> {
			ConfigBuilder builder = ConfigBuilder.create()
				.setParentScreen(parent)
				.setTitle(Text.translatable("modmenu." + AdvancedNBTTooltips.modid + ".config.title"))
				.setSavingRunnable(() -> {
					// Config is auto-saved by AutoConfig
				});

			ConfigCategory general = builder.getOrCreateCategory(Text.translatable("category." + AdvancedNBTTooltips.modid + ".general"));
			ConfigEntryBuilder entryBuilder = builder.entryBuilder();

			general.addEntry(entryBuilder.startBooleanToggle(Text.translatable("config." + AdvancedNBTTooltips.modid + ".enable_tooltips"), ConfigManager.getTooltipToggle())
				.setDefaultValue(true)
				.setSaveConsumer(newValue -> ConfigManager.getConfig().general.enableTooltips = newValue)
				.build());

			general.addEntry(entryBuilder.startEnumSelector(Text.translatable("config." + AdvancedNBTTooltips.modid + ".tooltip_position"), AdvancedNBTTooltips.TooltipPosition.class, ConfigManager.getTooltipPosition())
				.setDefaultValue(AdvancedNBTTooltips.TooltipPosition.TOP)
				.setSaveConsumer(newValue -> ConfigManager.getConfig().general.tooltipPosition = newValue)
				.build());

			general.addEntry(entryBuilder.startBooleanToggle(Text.translatable("config." + AdvancedNBTTooltips.modid + ".main_menu_update_notice"), ConfigManager.getMainMenuUpdateNoticeToggle())
				.setDefaultValue(true)
				.setSaveConsumer(newValue -> ConfigManager.getConfig().general.mainMenuUpdateNotice = newValue)
				.build());

			general.addEntry(entryBuilder.startBooleanToggle(Text.translatable("config." + AdvancedNBTTooltips.modid + ".override_hideflags"), ConfigManager.overrideHideFlags())
				.setDefaultValue(true)
				.setSaveConsumer(newValue -> ConfigManager.getConfig().general.overrideHideFlags = newValue)
				.build());

			ConfigCategory hud = builder.getOrCreateCategory(Text.translatable("category." + AdvancedNBTTooltips.modid + ".hud"));

			hud.addEntry(entryBuilder.startBooleanToggle(Text.translatable("config." + AdvancedNBTTooltips.modid + ".enable_hud_rendering"), ConfigManager.isHudRenderingEnabled())
				.setDefaultValue(true)
				.setSaveConsumer(newValue -> ConfigManager.getConfig().hud.enableHudRendering = newValue)
				.build());

			hud.addEntry(entryBuilder.startBooleanToggle(Text.translatable("config." + AdvancedNBTTooltips.modid + ".toggle_dropped_item"), ConfigManager.getDroppedItemToggle())
				.setDefaultValue(true)
				.setSaveConsumer(newValue -> ConfigManager.getConfig().hud.toggleDroppedItem = newValue)
				.build());

			hud.addEntry(entryBuilder.startBooleanToggle(Text.translatable("config." + AdvancedNBTTooltips.modid + ".toggle_item_frame"), ConfigManager.getItemFrameToggle())
				.setDefaultValue(true)
				.setSaveConsumer(newValue -> ConfigManager.getConfig().hud.toggleItemFrame = newValue)
				.build());

			hud.addEntry(entryBuilder.startBooleanToggle(Text.translatable("config." + AdvancedNBTTooltips.modid + ".toggle_armor_stand"), ConfigManager.getArmorStandToggle())
				.setDefaultValue(true)
				.setSaveConsumer(newValue -> ConfigManager.getConfig().hud.toggleArmorStand = newValue)
				.build());

			hud.addEntry(entryBuilder.startIntField(Text.translatable("config." + AdvancedNBTTooltips.modid + ".tooltip_line_limit"), ConfigManager.getHudTooltipLineLimt())
				.setDefaultValue(7)
				.setMin(0)
				.setMax(10)
				.setSaveConsumer(newValue -> ConfigManager.getConfig().hud.tooltipLineLimit = newValue)
				.build());

			hud.addEntry(entryBuilder.startColorField(Text.translatable("config." + AdvancedNBTTooltips.modid + ".tooltip_color"), ConfigManager.getHudTooltipColor())
				.setDefaultValue(0x270080)
				.setSaveConsumer(newValue -> ConfigManager.getConfig().hud.tooltipColor = newValue)
				.build());

			hud.addEntry(entryBuilder.startEnumSelector(Text.translatable("config." + AdvancedNBTTooltips.modid + ".hud_tooltip_position"), AdvancedNBTTooltips.HudTooltipPosition.class, ConfigManager.getHudTooltipPosition())
				.setDefaultValue(AdvancedNBTTooltips.HudTooltipPosition.TOP_LEFT)
				.setSaveConsumer(newValue -> ConfigManager.getConfig().hud.hudTooltipPosition = newValue)
				.build());

			hud.addEntry(entryBuilder.startEnumSelector(Text.translatable("config." + AdvancedNBTTooltips.modid + ".hud_tooltip_z_index"), AdvancedNBTTooltips.HudTooltipZIndex.class, ConfigManager.getHudTooltipZIndex())
				.setDefaultValue(AdvancedNBTTooltips.HudTooltipZIndex.TOP)
				.setSaveConsumer(newValue -> ConfigManager.getConfig().hud.hudTooltipZ = newValue)
				.build());

			ConfigCategory misc = builder.getOrCreateCategory(Text.translatable("category." + AdvancedNBTTooltips.modid + ".misc"));

			misc.addEntry(entryBuilder.startBooleanToggle(Text.translatable("config." + AdvancedNBTTooltips.modid + ".show_max_enchantment_level"), ConfigManager.getShowMaxEnchantmentLevel())
				.setDefaultValue(true)
				.setSaveConsumer(newValue -> ConfigManager.getConfig().misc.showMaxEnchantmentLevel = newValue)
				.build());

			return builder.build();
		};
	}

}
