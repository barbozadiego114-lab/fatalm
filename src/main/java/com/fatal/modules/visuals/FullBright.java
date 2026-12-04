package com.fatal.modules.visuals;
import com.fatal.module.Category;
import com.fatal.module.Module;
import net.minecraft.client.MinecraftClient;
public class FullBright extends Module {
    public FullBright() { super("FullBright", "Iluminação máxima em qualquer ambiente", Category.VISUALS); }
    @Override
    public void onTick(MinecraftClient mc) {
        if (mc.options == null) return;
        mc.options.getGamma().setValue(100.0);
    }
    @Override
    public void onDisable() {
        var mc = MinecraftClient.getInstance();
        if (mc != null && mc.options != null) mc.options.getGamma().setValue(1.0);
    }
}