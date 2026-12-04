package com.fatal.modules.visuals;
import com.fatal.module.Category;
import com.fatal.module.Module;
import net.minecraft.client.MinecraftClient;
public class Ambience extends Module {
    public Ambience() { super("Ambience", "Modifica o ambiente visual do mundo", Category.VISUALS); }
    @Override public void onTick(MinecraftClient mc) {}
}