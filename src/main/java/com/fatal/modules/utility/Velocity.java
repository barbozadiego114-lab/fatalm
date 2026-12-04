package com.fatal.modules.utility;
import com.fatal.module.Category;
import com.fatal.module.Module;
import net.minecraft.client.MinecraftClient;
import net.minecraft.util.math.Vec3d;
public class Velocity extends Module {
    public Velocity() { super("Velocity", "Reduz/elimina knockback recebido", Category.UTILITY); }
    @Override
    public void onTick(MinecraftClient mc) {
        if (mc.player == null) return;
        if (mc.player.hurtTime > 0) {
            Vec3d vel = mc.player.getVelocity();
            mc.player.setVelocity(vel.x * 0.0, vel.y, vel.z * 0.0);
        }
    }
}