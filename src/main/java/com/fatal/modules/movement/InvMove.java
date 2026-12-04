package com.fatal.modules.movement;
import com.fatal.module.Category;
import com.fatal.module.Module;
import net.minecraft.client.MinecraftClient;
public class InvMove extends Module {
    public InvMove() { super("InvMove", "Move enquanto inventário está aberto", Category.MOVEMENT); }
    @Override public void onTick(MinecraftClient mc) {}
}