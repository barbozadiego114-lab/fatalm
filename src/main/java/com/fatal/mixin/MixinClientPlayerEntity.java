package com.fatal.mixin;

import com.fatal.module.ModuleManager;
import com.fatal.modules.combat.Reach;
import net.minecraft.client.network.ClientPlayerEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyReturnValue;

@Mixin(ClientPlayerEntity.class)
public class MixinClientPlayerEntity {

    // Extend attack reach when Reach module is enabled
    @ModifyReturnValue(method = "getBlockInteractionRange", at = @At("RETURN"))
    private double modifyBlockRange(double original) {
        var reach = (Reach) ModuleManager.getByName("Reach");
        return (reach != null && reach.enabled) ? Reach.RANGE : original;
    }

    @ModifyReturnValue(method = "getEntityInteractionRange", at = @At("RETURN"))
    private double modifyEntityRange(double original) {
        var reach = (Reach) ModuleManager.getByName("Reach");
        return (reach != null && reach.enabled) ? Reach.RANGE : original;
    }
}
