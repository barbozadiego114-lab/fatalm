package com.fatal.modules.movement;
import com.fatal.module.Category;
import com.fatal.module.Module;
import net.minecraft.client.MinecraftClient;
public class Spider extends Module {
    public Spider() { super("Spider", "Escala paredes como uma aranha", Category.MOVEMENT); }
    @Override
    public void onTick(MinecraftClient mc) {
        if (mc.player == null) return;
        if (!mc.player.isOnGround() && mc.player.horizontalCollision) {
            mc.player.setVelocity(mc.player.getVelocity().x, 0.2, mc.player.getVelocity().z);
        }
    }
}