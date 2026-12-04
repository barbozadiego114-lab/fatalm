package com.fatal.modules.movement;
import com.fatal.module.Category;
import com.fatal.module.Module;
import net.minecraft.client.MinecraftClient;
public class HighJump extends Module {
    public HighJump() { super("HighJump", "Pula muito mais alto", Category.MOVEMENT); }
    @Override
    public void onTick(MinecraftClient mc) {
        if (mc.player == null) return;
        if (mc.player.isOnGround() && mc.player.getVelocity().y > 0) {
            mc.player.addVelocity(0, 0.8, 0);
        }
    }
}