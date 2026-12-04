package com.fatal.modules.combat;
import com.fatal.module.Category;
import com.fatal.module.Module;
import net.minecraft.client.MinecraftClient;
public class Criticals extends Module {
    public Criticals() { super("Criticals", "Garante acertos críticos sem pular", Category.COMBAT); }
    @Override
    public void onTick(MinecraftClient mc) {
        if (mc.player == null) return;
        if (mc.player.isOnGround()) mc.player.addVelocity(0, 0.11, 0);
    }
}