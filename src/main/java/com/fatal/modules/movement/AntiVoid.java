package com.fatal.modules.movement;
import com.fatal.module.Category;
import com.fatal.module.Module;
import net.minecraft.client.MinecraftClient;
import net.minecraft.util.math.Vec3d;
public class AntiVoid extends Module {
    public AntiVoid() { super("AntiVoid", "Previne morte no vazio", Category.MOVEMENT); }
    @Override
    public void onTick(MinecraftClient mc) {
        if (mc.player == null) return;
        if (mc.player.getY() < -60) {
            Vec3d vel = mc.player.getVelocity();
            mc.player.setPitch(-90);
            mc.player.setVelocity(vel.x, Math.max(vel.y, 0.3), vel.z);
        }
    }
}