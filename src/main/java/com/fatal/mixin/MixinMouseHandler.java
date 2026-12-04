package com.fatal.mixin;

import com.fatal.module.ModuleManager;
import com.fatal.modules.visuals.FreeCam;
import net.minecraft.client.Mouse;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(Mouse.class)
public class MixinMouseHandler {

    @Inject(method = "updateMouse", at = @At("HEAD"), cancellable = true)
    private void onUpdateMouse(CallbackInfo ci) {
        var freecam = (FreeCam) ModuleManager.getByName("Freecam");
        // When freecam is on, we don't cancel mouse — camera moves freely
        // This is a placeholder; full freecam needs camera entity swap via mixin
    }
}
