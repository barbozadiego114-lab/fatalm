package com.fatal.modules;
import net.minecraft.client.MinecraftClient;
import net.minecraft.entity.vehicle.BoatEntity;
public class BoatFly {
    public boolean enabled = false;
    public float speed = 1.2f;
    public void tick(MinecraftClient mc) {
        if (!enabled || mc.player == null) return;
        if (!(mc.player.getVehicle() instanceof BoatEntity b)) return;
        var v = b.getVelocity();
        boolean up = mc.options.jumpKey.isPressed();
        boolean dn = mc.options.sneakKey.isPressed();
        double y = up ? 0.1 : dn ? -0.1 : v.y * 0.6;
        b.setVelocity(v.x * speed, y, v.z * speed);
        b.setOnGround(false);
    }
}
