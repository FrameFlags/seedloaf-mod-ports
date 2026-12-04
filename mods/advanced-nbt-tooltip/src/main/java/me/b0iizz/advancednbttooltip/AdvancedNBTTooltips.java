package me.b0iizz.advancednbttooltip;

import com.mojang.logging.LogUtils;
import me.b0iizz.advancednbttooltip.config.Config;
import me.b0iizz.advancednbttooltip.config.ConfigManager;
import me.b0iizz.advancednbttooltip.gui.TooltipHandler;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.fabricmc.fabric.api.client.rendering.v1.TooltipComponentCallback;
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
    
    public static KeyBinding toggleKeyBinding;
    public static boolean showAdvancedTooltips = true;
    
    private static final Set<CustomTooltip> REGISTERED_TOOLTIPS = Collections.emptySet();
    
    @Override
    public void onInitializeClient() {
        LOGGER.info("Initializing Advanced NBT Tooltips for 1.21.1");
        
        ConfigManager.load();
        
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
        
        TooltipComponentCallback.EVENT.register((stack, tooltipContext, components) -> {
            if (showAdvancedTooltips && ConfigManager.getConfig().showNBT) {
                TooltipHandler.addNBTComponents(stack, components);
            }
        });
        
        LOGGER.info("Advanced NBT Tooltips initialized successfully");
    }
    
    public static Identifier id(String path) {
        return Identifier.of(MOD_ID, path);
    }
    
    public static Set<CustomTooltip> getRegisteredTooltips() {
        return REGISTERED_TOOLTIPS;
    }
}