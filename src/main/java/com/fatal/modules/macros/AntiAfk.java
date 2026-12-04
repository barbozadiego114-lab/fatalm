package com.fatal.modules.macros;
import com.fatal.module.Category;
import com.fatal.module.Module;
import net.minecraft.client.MinecraftClient;
public class AntiAfk extends Module {
    private int tick = 0;
    public AntiAfk() { super("AntiAfk", "Evita kick por AFK com movimentos aleatórios", Category.MACROS); }
    @Override
    public void onTick(MinecraftClient mc) {
        if (mc.player == null) return;
        tick++;
        if (tick % 100 == 0) mc.player.setYaw(mc.player.getYaw() + 1f);
        if (tick % 200 == 0) mc.player.jump();
    }
}