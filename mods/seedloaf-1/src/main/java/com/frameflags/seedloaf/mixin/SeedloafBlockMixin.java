package com.frameflags.seedloaf.mixin;

import net.minecraft.block.Blocks;
import net.minecraft.item.ItemConvertible;
import net.minecraft.item.Items;
import net.minecraft.recipe.Ingredient;
import net.minecraft.recipe.RecipeSerializer;
import net.minecraft.recipe.ShapedRecipe;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.util.Identifier;
import net.minecraft.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(Blocks.class)
public class SeedloafBlockMixin {
    @Inject(method = "<clinit>", at = @At("TAIL"))
    private static void init(CallbackInfo ci) {
        registerSeedLoafRecipe();
    }
    
    private static void registerSeedLoafRecipe() {
        ShapedRecipe recipe = new ShapedRecipe(
            Identifier.of("seedloaf", "seed_loaf"),
            "",
            1, 3,
            Ingredient.ofItems(Items.WHEAT_SEEDS),
            ItemStack.EMPTY,
            new ItemStack(Seedloaf.SEED_LOAF)
        );
        
        Registry.register(Registries.RECIPE_SERIALIZER, Identifier.of("seedloaf", "seed_loaf"), recipe);
    }
}
