package com.fatal.modules.utility;
import com.fatal.module.Category;
import com.fatal.module.Module;
import net.minecraft.client.MinecraftClient;
import net.minecraft.item.Items;
public class AutoElytra extends Module {
    public AutoElytra() { super("Auto Elytra", "Equipa elytra e ativa voo automaticamente no ar", Category.UTILITY); }
    @Override
    public void onTick(MinecraftClient mc) {
        if (mc.player == null) return;
        var chest = mc.player.getInventory().getArmorStack(2);
        if (!chest.isOf(Items.ELYTRA)) return;
        if (!mc.player.isOnGround() && !mc.player.isFallFlying()
                && mc.player.getVelocity().y < -0.5) {
            mc.player.startFallFlying();
        }
    }
}