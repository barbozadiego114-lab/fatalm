package com.fatal.modules.visuals;
import com.fatal.module.Category;
import com.fatal.module.Module;
import net.minecraft.client.MinecraftClient;
public class Nametags extends Module {
    public Nametags() { super("Nametags", "Exibe nomes de players com informações extras", Category.VISUALS); }
    @Override public void onTick(MinecraftClient mc) {}
}