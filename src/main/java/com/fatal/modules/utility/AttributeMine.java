package com.fatal.modules.utility;
import com.fatal.module.Category;
import com.fatal.module.Module;
import net.minecraft.client.MinecraftClient;
public class AttributeMine extends Module {
    public AttributeMine() { super("Attribute Mine", "Técnica de mineração mais rápida via atributos", Category.UTILITY); }
    @Override public void onTick(MinecraftClient mc) {}
}