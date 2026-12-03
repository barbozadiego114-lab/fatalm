package com.fatal.modules;
import net.minecraft.client.MinecraftClient;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.util.Hand;
public class OverTick {
    public boolean enabled = false;
    private long last = 0;
    public void tick(MinecraftClient mc) {
        if (!enabled || mc.player == null || mc.world == null) return;
        long now = System.currentTimeMillis();
        if (now - last < 40) return;
        for (var e : mc.world.getEntities()) {
            if (!(e instanceof PlayerEntity p)) continue;
            if (p == mc.player || !p.isAlive()) continue;
            if (mc.player.squaredDistanceTo(p) < 16) {
                mc.interactionManager.attackEntity(mc.player, p);
                mc.player.swingHand(Hand.MAIN_HAND);
                last = now; break;
            }
        }
    }
}
