package com.fatal.modules;

import net.minecraft.client.MinecraftClient;

public class Wings {
    public boolean enabled = false;
    public float flapAngle = 0;
    public float flapDir = 1;

    public void tick(MinecraftClient mc) {
        if (!enabled) return;
        flapAngle += flapDir * 3f;
        if (flapAngle > 30f || flapAngle < -10f) flapDir *= -1;
    }
}
