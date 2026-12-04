package com.fatal.modules.utility;
import com.fatal.module.Category;
import com.fatal.module.Module;
import net.minecraft.client.MinecraftClient;
import net.minecraft.util.math.Vec3d;
public class AntiKB extends Module {
    public AntiKB() { super("AntiKB", "Cancela knockback ao ser atacado", Category.UTILITY); }
    @Override
    public void onTick(MinecraftClient mc) {
        if (mc.player == null) return;
        Vec3d vel = mc.player.getVelocity();
        mc.player.setVelocity(0, vel.y, 0);
    }
}