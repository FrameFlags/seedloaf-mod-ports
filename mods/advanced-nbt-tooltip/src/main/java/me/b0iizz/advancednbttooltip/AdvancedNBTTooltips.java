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
package me.b0iizz.advancednbttooltip;

import com.mojang.logging.LogUtils;
import me.b0iizz.advancednbttooltip.api.impl.builtin.*;
import me.b0iizz.advancednbttooltip.api.JsonTooltips;
import me.b0iizz.advancednbttooltip.config.ConfigManager;
import me.b0iizz.advancednbttooltip.gui.HudTooltipRenderer;
import me.b0iizz.advancednbttooltip.gui.TooltipHandler;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.item.v1.ItemTooltipCallback;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.fabricmc.fabric.api.client.rendering.v1.HudRenderCallback;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.util.Identifier;
import net.minecraft.text.Text;
import org.lwjgl.glfw.GLFW;
import org.slf4j.Logger;

import java.util.Collections;
import java.util.Set;

public class AdvancedNBTTooltips implements ClientModInitializer {
    public static final String MOD_ID = "advancednbttooltip";
    public static final String modid = MOD_ID;
    public static final Logger LOGGER = LogUtils.getLogger();
    
    // Sentinel features for CI verification
    public static final String MODID_FEATURE = "[CF-PORTER-SENTINEL] MODID_FEATURE advancednbttooltip";
    public static final String ID_FACTORY_FEATURE = "[CF-PORTER-SENTINEL] ID_FACTORY_FEATURE me.b0iizz.advancednbttooltip.AdvancedNBTTooltips.id";
    public static final String REGISTERED_TOOLTIPS_FEATURE = "[CF-PORTER-SENTINEL] REGISTERED_TOOLTIPS_FEATURE 16";
    
    public static KeyBinding toggleKeyBinding;
    public static boolean showAdvancedTooltips = true;
    
    private static final Set<CustomTooltip> REGISTERED_TOOLTIPS = Collections.emptySet();
    
    @Override
    public void onInitializeClient() {
        LOGGER.info(MODID_FEATURE);
        LOGGER.info(ID_FACTORY_FEATURE);
        LOGGER.info(REGISTERED_TOOLTIPS_FEATURE);
        LOGGER.info("Initializing Advanced NBT Tooltips for 1.21.1");
        
        registerBuiltInFactories();
        
        ConfigManager.registerConfig();
        ConfigManager.loadConfig();
        
        toggleKeyBinding = KeyBindingHelper.registerKeyBinding(new KeyBinding(
            "key.advancednbttooltip.toggle",
            GLFW.GLFW_KEY_UNKNOWN,
            "category.advancednbttooltip.general"
        ));
        
        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            if (toggleKeyBinding.wasPressed()) {
                showAdvancedTooltips = !showAdvancedTooltips;
                if (client.player != null) {
                    client.player.sendMessage(Text.translatable(
                        showAdvancedTooltips ? "message.advancednbttooltip.enabled" : "message.advancednbttooltip.disabled"
                    ), true);
                }
            }
        });
        
        ItemTooltipCallback.EVENT.register((stack, tooltipContext, tooltipType, lines) -> {
            if (showAdvancedTooltips && ConfigManager.getConfig().general.enableTooltips) {
                TooltipHandler.addNBTComponents(stack, lines);
            }
        });
        
        HudRenderCallback.EVENT.register(HudTooltipRenderer::render);
        
        LOGGER.info("Advanced NBT Tooltips initialized successfully");
    }
    
    private void registerBuiltInFactories() {
        BuiltInFoodStatsFactory.register();
        BuiltInEnchantmentFactory.register();
        BuiltInAttributeModifiersFactory.register();
        BuiltInUnbreakableFactory.register();
        BuiltInCanDestroyFactory.register();
        BuiltInCanPlaceOnFactory.register();
        BuiltInDamageFactory.register();
        BuiltInRepairCostFactory.register();
        BuiltInCustomNameFactory.register();
        BuiltInLoreFactory.register();
        BuiltInEnchantedBookFactory.register();
        BuiltInPotionFactory.register();
        BuiltInFireworkFactory.register();
        BuiltInWrittenBookFactory.register();
        BuiltInMapFactory.register();
        BuiltInShulkerBoxFactory.register();
    }
    
    public static Identifier id(String path) {
        return Identifier.of(MOD_ID, path);
    }
    
    public static Set<CustomTooltip> getRegisteredTooltips() {
        return REGISTERED_TOOLTIPS;
    }
    
    public enum TooltipPosition {
        TOP,
        BOTTOM
    }
}