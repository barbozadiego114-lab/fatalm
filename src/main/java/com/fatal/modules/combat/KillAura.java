package com.fatal.modules.combat;
import com.fatal.module.Category;
import com.fatal.module.Module;
import net.minecraft.client.MinecraftClient;
import net.minecraft.entity.LivingEntity;
import net.minecraft.util.Hand;
import net.minecraft.util.math.Vec3d;
public class KillAura extends Module {
    private long lastAttack = 0;
    private static final long COOLDOWN = 600;
    public KillAura() { super("KillAura", "Ataca entidades automaticamente ao redor", Category.COMBAT); }
    @Override
    public void onTick(MinecraftClient mc) {
        if (mc.player == null || mc.world == null) return;
        long now = System.currentTimeMillis();
        if (now - lastAttack < COOLDOWN) return;
        LivingEntity target = null;
        double closest = 4.5;
        for (var entity : mc.world.getEntities()) {
            if (!(entity instanceof LivingEntity le) || le == mc.player || !le.isAlive()) continue;
            double d = mc.player.distanceTo(le);
            if (d < closest) { closest = d; target = le; }
        }
        if (target != null) {
            Vec3d to = target.getEyePos(), from = mc.player.getEyePos();
            double dx=to.x-from.x, dy=to.y-from.y, dz=to.z-from.z, dist=Math.sqrt(dx*dx+dz*dz);
            mc.player.setYaw((float)(Math.toDegrees(Math.atan2(dz,dx))-90));
            mc.player.setPitch((float)(-Math.toDegrees(Math.atan2(dy,dist))));
            mc.interactionManager.attackEntity(mc.player, target);
            mc.player.swingHand(Hand.MAIN_HAND);
            lastAttack = now;
        }
    }
}