package com.fatal.modules.movement;
import com.fatal.module.Category;
import com.fatal.module.Module;
import net.minecraft.client.MinecraftClient;
public class JumpReset extends Module {
    public JumpReset() { super("Jump Reset", "Pula ao receber knockback para reduzir efeito", Category.MOVEMENT); }
    @Override
    public void onTick(MinecraftClient mc) {
        if (mc.player == null) return;
        double vy = mc.player.getVelocity().y;
        if (!mc.player.isOnGround() && vy > 0.1 && mc.player.hurtTime > 0) {
            mc.player.jump();
        }
    }
}