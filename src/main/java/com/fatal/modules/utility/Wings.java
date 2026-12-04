package com.fatal.modules.utility;
import com.fatal.module.Category;
import com.fatal.module.Module;
import net.minecraft.client.MinecraftClient;
public class Wings extends Module {
    private float flapAngle = 0;
    private int flapDir = 1;
    public Wings() { super("Wings", "Adiciona asas visuais animadas ao player", Category.UTILITY); }
    @Override
    public void onTick(MinecraftClient mc) {
        flapAngle += 0.15f * flapDir;
        if (flapAngle > 1.0f || flapAngle < -1.0f) flapDir = -flapDir;
    }
}