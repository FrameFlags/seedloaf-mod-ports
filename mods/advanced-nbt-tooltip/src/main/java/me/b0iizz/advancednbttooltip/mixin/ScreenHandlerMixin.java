package me.b0iizz.advancednbttooltip.mixin;

import net.minecraft.screen.ScreenHandler;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(ScreenHandler.class)
public class ScreenHandlerMixin {
    @Inject(method = "getCursorStack", at = @At("HEAD"), cancellable = true)
    private void onGetCursorStack(CallbackInfoReturnable<net.minecraft.item.ItemStack> cir) {
    }
    
    @Inject(method = "setCursorStack", at = @At("HEAD"))
    private void onSetCursorStack(net.minecraft.item.ItemStack stack, CallbackInfoReturnable<net.minecraft.item.ItemStack> cir) {
    }
}