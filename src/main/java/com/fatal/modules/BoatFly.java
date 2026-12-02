package com.fatal.modules;

import net.minecraft.client.MinecraftClient;
import net.minecraft.entity.vehicle.BoatEntity;

public class BoatFly {
    public boolean enabled = false;
    private static final double SPEED = 0.35;
    private static final double LIFT  = 0.18;

    public void tick(MinecraftClient mc) {
        if (!enabled || mc.player == null) return;
        if (!(mc.player.getVehicle() instanceof BoatEntity b)) return;
        var v = b.getVelocity();
        boolean up   = mc.options.jumpKey.isPressed();
        boolean down = mc.options.sneakKey.isPressed();
        double y = up ? LIFT : down ? -LIFT : v.y * 0.6;
        b.setVelocity(v.x * 1.4, y, v.z * 1.4);
        b.setOnGround(false);
    }
}
