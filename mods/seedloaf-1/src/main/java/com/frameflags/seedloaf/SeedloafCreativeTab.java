package com.frameflags.seedloaf;

import net.fabricmc.fabric.api.itemgroup.v1.FabricItemGroup;
import net.minecraft.item.ItemStack;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;

public class SeedloafCreativeTab {
    public static void register() {
        FabricItemGroup.build()
            .icon(() -> new ItemStack(Seedloaf.SEED_LOAF))
            .displayName(Text.translatable("itemGroup.seedloaf"))
            .entries((context, entries) -> {
                entries.add(Seedloaf.SEED_LOAF);
            })
            .build();
    }
}
