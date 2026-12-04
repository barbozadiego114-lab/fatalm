package com.fatal.mixin;

import com.fatal.module.ModuleManager;
import com.fatal.modules.visuals.ArrayList;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.render.GameRenderer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(net.minecraft.client.gui.hud.InGameHud.class)
public class MixinGameRenderer {

    @Inject(method = "render", at = @At("TAIL"))
    private void onHudRender(DrawContext context, float tickDelta, CallbackInfo ci) {
        for (var mod : ModuleManager.getAll()) {
            if (mod.enabled) {
                try {
                    mod.onRender(context, tickDelta);
                } catch (Exception ignored) {}
            }
        }
    }
}
