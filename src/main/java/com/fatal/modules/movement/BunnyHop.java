package com.fatal.modules.movement;
import com.fatal.module.Category;
import com.fatal.module.Module;
import net.minecraft.client.MinecraftClient;
public class BunnyHop extends Module {
    public BunnyHop() { super("BunnyHop", "Pula automaticamente ao tocar o chão", Category.MOVEMENT); }
    @Override
    public void onTick(MinecraftClient mc) {
        if (mc.player == null) return;
        if (mc.player.isOnGround() && (mc.player.forwardSpeed != 0 || mc.player.sidewaysSpeed != 0)) {
            mc.player.jump();
        }
    }
}