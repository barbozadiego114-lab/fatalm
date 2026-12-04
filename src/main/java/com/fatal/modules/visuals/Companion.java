package com.fatal.modules.visuals;
import com.fatal.module.Category;
import com.fatal.module.Module;
import net.minecraft.client.MinecraftClient;
public class Companion extends Module {
    public Companion() { super("Companion", "Exibe uma imagem flutuante personalizada na tela", Category.VISUALS); }
    @Override public void onTick(MinecraftClient mc) {}
}