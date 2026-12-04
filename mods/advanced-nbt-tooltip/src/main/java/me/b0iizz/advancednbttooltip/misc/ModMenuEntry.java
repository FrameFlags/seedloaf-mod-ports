package me.b0iizz.advancednbttooltip.misc;

import me.b0iizz.advancednbttooltip.config.Config;
import me.b0iizz.advancednbttooltip.config.ConfigManager;
import me.shedaniel.clothconfig2.api.ConfigBuilder;
import me.shedaniel.clothconfig2.api.ConfigEntryBuilder;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.text.Text;
import terraformersmc.modmenu.api.ConfigScreenFactory;
import terraformersmc.modmenu.api.ModMenuApi;

public class ModMenuEntry implements ModMenuApi {
    @Override
    public ConfigScreenFactory<?> getModConfigScreenFactory() {
        return parent -> Config.createConfigScreen(parent);
    }
}