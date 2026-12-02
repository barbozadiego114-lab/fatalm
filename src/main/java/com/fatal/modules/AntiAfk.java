package com.fatal.modules;
import net.minecraft.client.MinecraftClient;
public class AntiAfk {
    public boolean enabled = false;
    private int t = 0;
    public void tick(MinecraftClient mc) {
        if (!enabled || mc.player == null) return;
        t++;
        if (t % 100 == 0) mc.player.setYaw(mc.player.getYaw() + 1);
    }
}
