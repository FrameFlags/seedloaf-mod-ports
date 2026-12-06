package me.b0iizz.advancednbttooltip.config;

import me.shedaniel.clothconfig2.api.ConfigBuilder;
import me.shedaniel.clothconfig2.api.ConfigCategory;
import me.shedaniel.clothconfig2.api.ConfigEntryBuilder;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.text.Text;

public class Config {
    public boolean showNBT = true;
    public boolean showItemRegistryName = true;
    public boolean showItemDurability = true;
    public boolean showEnchantmentLevels = true;
    public boolean showAttributeModifiers = true;
    public boolean showCustomName = true;
    public boolean showRepairCost = true;
    public boolean showCanBreakPlace = true;
    public boolean showDyeColor = true;
    public boolean showFireworkExplosion = true;
    public boolean showWrittenBookContent = true;
    public boolean showMapData = true;
    public boolean showPotionEffects = true;
    public boolean showSuspiciousStewEffects = true;
    public boolean showBundleContents = true;
    public boolean showShulkerBoxContents = true;
    public boolean showBlockEntityData = true;
    public boolean showEntityData = true;
    public int maxLines = 50;
    public boolean compactMode = false;
    public boolean showOnlyWithAdvancedTooltips = true;
    
    public static Screen createConfigScreen(Screen parent) {
        ConfigBuilder builder = ConfigBuilder.create()
            .setParentScreen(parent)
            .setTitle(Text.translatable("config.advancednbttooltip.title"))
            .setSavingRunnable(ConfigManager::save);
        
        ConfigEntryBuilder entryBuilder = builder.entryBuilder();
        ConfigCategory general = builder.getOrCreateCategory(Text.translatable("config.advancednbttooltip.category.general"));
        ConfigCategory display = builder.getOrCreateCategory(Text.translatable("config.advancednbttooltip.category.display"));
        ConfigCategory advanced = builder.getOrCreateCategory(Text.translatable("config.advancednbttooltip.category.advanced"));
        
        Config config = ConfigManager.getConfig();
        
        general.addEntry(entryBuilder.startBooleanToggle(Text.translatable("config.advancednbttooltip.show_nbt"), config.showNBT)
            .setDefaultValue(true)
            .setSaveConsumer(newValue -> config.showNBT = newValue)
            .build());
        
        display.addEntry(entryBuilder.startBooleanToggle(Text.translatable("config.advancednbttooltip.show_item_registry_name"), config.showItemRegistryName)
            .setDefaultValue(true)
            .setSaveConsumer(newValue -> config.showItemRegistryName = newValue)
            .build());
        display.addEntry(entryBuilder.startBooleanToggle(Text.translatable("config.advancednbttooltip.show_item_durability"), config.showItemDurability)
            .setDefaultValue(true)
            .setSaveConsumer(newValue -> config.showItemDurability = newValue)
            .build());
        display.addEntry(entryBuilder.startBooleanToggle(Text.translatable("config.advancednbttooltip.show_enchantment_levels"), config.showEnchantmentLevels)
            .setDefaultValue(true)
            .setSaveConsumer(newValue -> config.showEnchantmentLevels = newValue)
            .build());
        display.addEntry(entryBuilder.startBooleanToggle(Text.translatable("config.advancednbttooltip.show_attribute_modifiers"), config.showAttributeModifiers)
            .setDefaultValue(true)
            .setSaveConsumer(newValue -> config.showAttributeModifiers = newValue)
            .build());
        display.addEntry(entryBuilder.startBooleanToggle(Text.translatable("config.advancednbttooltip.show_custom_name"), config.showCustomName)
            .setDefaultValue(true)
            .setSaveConsumer(newValue -> config.showCustomName = newValue)
            .build());
        display.addEntry(entryBuilder.startBooleanToggle(Text.translatable("config.advancednbttooltip.show_repair_cost"), config.showRepairCost)
            .setDefaultValue(true)
            .setSaveConsumer(newValue -> config.showRepairCost = newValue)
            .build());
        display.addEntry(entryBuilder.startBooleanToggle(Text.translatable("config.advancednbttooltip.show_can_break_place"), config.showCanBreakPlace)
            .setDefaultValue(true)
            .setSaveConsumer(newValue -> config.showCanBreakPlace = newValue)
            .build());
        display.addEntry(entryBuilder.startBooleanToggle(Text.translatable("config.advancednbttooltip.show_dye_color"), config.showDyeColor)
            .setDefaultValue(true)
            .setSaveConsumer(newValue -> config.showDyeColor = newValue)
            .build());
        display.addEntry(entryBuilder.startBooleanToggle(Text.translatable("config.advancednbttooltip.show_firework_explosion"), config.showFireworkExplosion)
            .setDefaultValue(true)
            .setSaveConsumer(newValue -> config.showFireworkExplosion = newValue)
            .build());
        display.addEntry(entryBuilder.startBooleanToggle(Text.translatable("config.advancednbttooltip.show_written_book_content"), config.showWrittenBookContent)
            .setDefaultValue(true)
            .setSaveConsumer(newValue -> config.showWrittenBookContent = newValue)
            .build());
        display.addEntry(entryBuilder.startBooleanToggle(Text.translatable("config.advancednbttooltip.show_map_data"), config.showMapData)
            .setDefaultValue(true)
            .setSaveConsumer(newValue -> config.showMapData = newValue)
            .build());
        display.addEntry(entryBuilder.startBooleanToggle(Text.translatable("config.advancednbttooltip.show_potion_effects"), config.showPotionEffects)
            .setDefaultValue(true)
            .setSaveConsumer(newValue -> config.showPotionEffects = newValue)
            .build());
        display.addEntry(entryBuilder.startBooleanToggle(Text.translatable("config.advancednbttooltip.show_suspicious_stew_effects"), config.showSuspiciousStewEffects)
            .setDefaultValue(true)
            .setSaveConsumer(newValue -> config.showSuspiciousStewEffects = newValue)
            .build());
        display.addEntry(entryBuilder.startBooleanToggle(Text.translatable("config.advancednbttooltip.show_bundle_contents"), config.showBundleContents)
            .setDefaultValue(true)
            .setSaveConsumer(newValue -> config.showBundleContents = newValue)
            .build());
        display.addEntry(entryBuilder.startBooleanToggle(Text.translatable("config.advancednbttooltip.show_shulker_box_contents"), config.showShulkerBoxContents)
            .setDefaultValue(true)
            .setSaveConsumer(newValue -> config.showShulkerBoxContents = newValue)
            .build());
        display.addEntry(entryBuilder.startBooleanToggle(Text.translatable("config.advancednbttooltip.show_block_entity_data"), config.showBlockEntityData)
            .setDefaultValue(true)
            .setSaveConsumer(newValue -> config.showBlockEntityData = newValue)
            .build());
        display.addEntry(entryBuilder.startBooleanToggle(Text.translatable("config.advancednbttooltip.show_entity_data"), config.showEntityData)
            .setDefaultValue(true)
            .setSaveConsumer(newValue -> config.showEntityData = newValue)
            .build());
        
        advanced.addEntry(entryBuilder.startIntField(Text.translatable("config.advancednbttooltip.max_lines"), config.maxLines)
            .setDefaultValue(50)
            .setMin(1)
            .setMax(200)
            .setSaveConsumer(newValue -> config.maxLines = newValue)
            .build());
        advanced.addEntry(entryBuilder.startBooleanToggle(Text.translatable("config.advancednbttooltip.compact_mode"), config.compactMode)
            .setDefaultValue(false)
            .setSaveConsumer(newValue -> config.compactMode = newValue)
            .build());
        advanced.addEntry(entryBuilder.startBooleanToggle(Text.translatable("config.advancednbttooltip.show_only_with_advanced_tooltips"), config.showOnlyWithAdvancedTooltips)
            .setDefaultValue(true)
            .setSaveConsumer(newValue -> config.showOnlyWithAdvancedTooltips = newValue)
            .build());
        
        return builder.build();
    }
}
