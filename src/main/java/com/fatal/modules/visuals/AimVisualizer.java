package com.fatal.modules.visuals;
import com.fatal.module.Category;
import com.fatal.module.Module;
import net.minecraft.client.MinecraftClient;
public class AimVisualizer extends Module {
    public AimVisualizer() { super("Aim Visualizer", "Mostra as rotações serverside em tempo real", Category.VISUALS); }
    @Override public void onTick(MinecraftClient mc) {}
}