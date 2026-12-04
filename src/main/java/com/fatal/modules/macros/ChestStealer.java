package com.fatal.modules.macros;
import com.fatal.module.Category;
import com.fatal.module.Module;
import net.minecraft.client.MinecraftClient;
public class ChestStealer extends Module {
    public ChestStealer() { super("ChestStealer", "Rouba todos itens de baús abertos automaticamente", Category.MACROS); }
    @Override public void onTick(MinecraftClient mc) {}
}