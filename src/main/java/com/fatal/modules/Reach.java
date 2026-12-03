package com.fatal.modules;
import net.minecraft.client.MinecraftClient;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.util.Hand;
public class Reach {
    public boolean enabled = false;
    public float range = 5.5f;
    private long last = 0;
    public void tick(MinecraftClient mc) {
        if (!enabled || mc.player == null || mc.world == null) return;
        long now = System.currentTimeMillis();
        if (now - last < 100) return;
        for (var e : mc.world.getEntities()) {
            if (!(e instanceof PlayerEntity p)) continue;
            if (p == mc.player || !p.isAlive()) continue;
            if ((float)mc.player.distanceTo(p) < range) {
                mc.interactionManager.attackEntity(mc.player, p);
                mc.player.swingHand(Hand.MAIN_HAND);
                last = now; break;
            }
        }
    }
}
