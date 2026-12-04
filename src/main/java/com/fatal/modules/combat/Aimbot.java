package com.fatal.modules.combat;
import com.fatal.module.Category;
import com.fatal.module.Module;
import net.minecraft.client.MinecraftClient;
import net.minecraft.entity.LivingEntity;
public class Aimbot extends Module {
    public Aimbot() { super("Aimbot", "Mira automaticamente em entidades", Category.COMBAT); }
    @Override
    public void onTick(MinecraftClient mc) {
        if (mc.player == null || mc.world == null) return;
        LivingEntity target = null;
        double closest = 8.0;
        for (var entity : mc.world.getEntities()) {
            if (!(entity instanceof LivingEntity le) || le == mc.player || !le.isAlive()) continue;
            double d = mc.player.distanceTo(le);
            if (d < closest) { closest = d; target = le; }
        }
        if (target != null) {
            var from = mc.player.getEyePos(); var to = target.getEyePos();
            double dx=to.x-from.x, dy=to.y-from.y, dz=to.z-from.z, dist=Math.sqrt(dx*dx+dz*dz);
            mc.player.setYaw((float)(Math.toDegrees(Math.atan2(dz,dx))-90));
            mc.player.setPitch((float)(-Math.toDegrees(Math.atan2(dy,dist))));
        }
    }
}