package com.fatal.modules.visuals;
import com.fatal.module.Category;
import com.fatal.module.Module;
import net.minecraft.client.MinecraftClient;
public class FpsBoost extends Module {
    public FpsBoost() { super("FpsBoost", "Aumenta FPS reduzindo processamento visual", Category.VISUALS); }
    @Override
    public void onTick(MinecraftClient mc) {
        if (mc.options == null) return;
        mc.options.maxFps.setValue(260);
    }
    @Override
    public void onDisable() {
        var mc = MinecraftClient.getInstance();
        if (mc != null && mc.options != null) mc.options.maxFps.setValue(60);
    }
}