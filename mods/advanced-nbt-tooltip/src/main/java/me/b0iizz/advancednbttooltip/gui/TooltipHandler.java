package me.b0iizz.advancednbttooltip.gui;

import me.b0iizz.advancednbttooltip.config.Config;
import me.b0iizz.advancednbttooltip.config.ConfigManager;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.component.type.NbtComponent;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NbtCompound;
import net.minecraft.text.Text;
import net.minecraft.util.Formatting;

import java.util.List;

public class TooltipHandler {

    public static void addNBTComponents(ItemStack stack, List<Text> components) {
        if (stack == null || stack.isEmpty()) {
            return;
        }

        Config config = ConfigManager.getConfig();
        if (config == null || !config.showNBT) {
            return;
        }

        if (config.showItemRegistryName) {
            String id = stack.getItem().toString();
            components.add(Text.literal("id: " + id).formatted(Formatting.DARK_GRAY));
        }

        if (config.showItemDurability && stack.isDamageable()) {
            int max = stack.getMaxDamage();
            int damage = stack.getDamage();
            int remaining = max - damage;
            components.add(Text.literal("Durability: " + remaining + " / " + max).formatted(Formatting.GRAY));
        }

        NbtComponent customData = stack.get(DataComponentTypes.CUSTOM_DATA);
        if (customData != null) {
            NbtCompound nbt = customData.copyNbt();
            if (nbt != null && !nbt.isEmpty()) {
                String nbtString = nbt.toString();
                if (nbtString.length() > 200) {
                    nbtString = nbtString.substring(0, 200) + "...";
                }
                components.add(Text.literal("NBT: " + nbtString).formatted(Formatting.DARK_PURPLE));
            }
        }

        if (config.showBlockEntityData) {
            NbtComponent blockEntityData = stack.get(DataComponentTypes.BLOCK_ENTITY_DATA);
            if (blockEntityData != null) {
                NbtCompound nbt = blockEntityData.copyNbt();
                if (nbt != null && !nbt.isEmpty()) {
                    String s = nbt.toString();
                    if (s.length() > 200) s = s.substring(0, 200) + "...";
                    components.add(Text.literal("BlockEntity: " + s).formatted(Formatting.DARK_AQUA));
                }
            }
        }

        if (config.showEntityData) {
            NbtComponent entityData = stack.get(DataComponentTypes.ENTITY_DATA);
            if (entityData != null) {
                NbtCompound nbt = entityData.copyNbt();
                if (nbt != null && !nbt.isEmpty()) {
                    String s = nbt.toString();
                    if (s.length() > 200) s = s.substring(0, 200) + "...";
                    components.add(Text.literal("Entity: " + s).formatted(Formatting.DARK_GREEN));
                }
            }
        }
    }
}
