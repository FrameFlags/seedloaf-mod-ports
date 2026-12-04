package me.b0iizz.advancednbttooltip.mixin;

import net.minecraft.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(ItemStack.class)
public class ItemStackMixin {
    @Inject(method = "getTooltipData", at = @At("HEAD"), cancellable = true)
    private void onGetTooltipData(CallbackInfoReturnable<net.minecraft.nbt.NbtCompound> cir) {
    }
}