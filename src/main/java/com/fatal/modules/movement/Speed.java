package com.fatal.modules.movement;
import com.fatal.module.Category;
import com.fatal.module.Module;
import net.minecraft.client.MinecraftClient;
import net.minecraft.util.math.Vec3d;
public class Speed extends Module {
    public Speed() { super("Speed", "Aumenta a velocidade de movimento", Category.MOVEMENT); }
    @Override
    public void onTick(MinecraftClient mc) {
        if (mc.player == null) return;
        Vec3d vel = mc.player.getVelocity();
        if (mc.player.forwardSpeed != 0 || mc.player.sidewaysSpeed != 0) {
            float yaw = (float) Math.toRadians(mc.player.getYaw());
            mc.player.setVelocity(
                -Math.sin(yaw) * mc.player.forwardSpeed * 0.8 + Math.cos(yaw) * mc.player.sidewaysSpeed * 0.8,
                vel.y,
                Math.cos(yaw) * mc.player.forwardSpeed * 0.8 + Math.sin(yaw) * mc.player.sidewaysSpeed * 0.8
            );
        }
    }
}