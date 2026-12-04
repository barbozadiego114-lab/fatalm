package com.fatal.modules.visuals;
import com.fatal.module.Category;
import com.fatal.module.Module;
import net.minecraft.client.MinecraftClient;
public class Tracers extends Module {
    public Tracers() { super("Tracers", "Linhas visuais até entidades", Category.VISUALS); }
    @Override public void onTick(MinecraftClient mc) {}
}