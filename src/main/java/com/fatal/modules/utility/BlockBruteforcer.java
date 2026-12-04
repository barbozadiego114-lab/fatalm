package com.fatal.modules.utility;
import com.fatal.module.Category;
import com.fatal.module.Module;
import net.minecraft.client.MinecraftClient;
public class BlockBruteforcer extends Module {
    public BlockBruteforcer() { super("Block Bruteforcer", "Revela blocos ocultos via força bruta", Category.UTILITY); }
    @Override public void onTick(MinecraftClient mc) {}
}