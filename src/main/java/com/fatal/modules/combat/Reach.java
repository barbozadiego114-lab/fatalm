package com.fatal.modules.combat;
import com.fatal.module.Category;
import com.fatal.module.Module;
import net.minecraft.client.MinecraftClient;
public class Reach extends Module {
    public static float RANGE = 5.5f;
    public Reach() { super("Reach", "Aumenta o alcance de ataque para 5.5 blocos", Category.COMBAT); }
    @Override public void onTick(MinecraftClient mc) {}
}