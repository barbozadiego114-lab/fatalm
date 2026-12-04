package com.fatal.modules.utility;
import com.fatal.module.Category;
import com.fatal.module.Module;
import net.minecraft.client.MinecraftClient;
public class Scaffold extends Module {
    public Scaffold() { super("Scaffold", "Coloca blocos automaticamente sob o player", Category.UTILITY); }
    @Override public void onTick(MinecraftClient mc) {}
}