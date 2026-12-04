package com.fatal.modules.movement;
import com.fatal.module.Category;
import com.fatal.module.Module;
import net.minecraft.client.MinecraftClient;
public class FastStairs extends Module {
    public FastStairs() { super("Fast Stairs", "Sobe escadas sem perder velocidade", Category.MOVEMENT); }
    @Override
    public void onTick(MinecraftClient mc) {
        if (mc.player == null) return;
        if (mc.player.isClimbing() || mc.player.horizontalCollision) {
            mc.player.jump();
        }
    }
}