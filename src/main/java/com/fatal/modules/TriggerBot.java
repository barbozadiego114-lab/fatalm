package com.fatal.modules;
import net.minecraft.client.MinecraftClient;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.util.Hand;
public class TriggerBot {
    public boolean enabled = false;
    private long last = 0;
    public void tick(MinecraftClient mc) {
        if (!enabled || mc.player == null || mc.crosshairTarget == null) return;
        long now = System.currentTimeMillis();
        if (now - last < 80) return;
        if (mc.targetedEntity instanceof PlayerEntity p && p.isAlive()) {
            mc.interactionManager.attackEntity(mc.player, p);
            mc.player.swingHand(Hand.MAIN_HAND);
            last = now;
        }
    }
}
