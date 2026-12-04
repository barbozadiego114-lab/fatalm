package com.fatal.modules.movement;
import com.fatal.module.Category;
import com.fatal.module.Module;
import net.minecraft.client.MinecraftClient;
import net.minecraft.util.math.Vec3d;
public class NoFall extends Module {
    public NoFall() { super("NoFall", "Elimina dano de queda", Category.MOVEMENT); }
    @Override
    public void onTick(MinecraftClient mc) {
        if (mc.player == null) return;
        Vec3d vel = mc.player.getVelocity();
        if (vel.y < -0.5) mc.player.setVelocity(vel.x, -0.08, vel.z);
        mc.player.fallDistance = 0;
    }
}