package com.fatal.modules.movement;
import com.fatal.module.Category;
import com.fatal.module.Module;
import net.minecraft.client.MinecraftClient;
public class MoveFix extends Module {
    public MoveFix() { super("Move Fix", "Corrige bugs de movimento ao usar menus", Category.MOVEMENT); }
    @Override
    public void onTick(MinecraftClient mc) {
        if (mc.player == null) return;
        if (mc.currentScreen != null && mc.player.forwardSpeed == 0 && mc.player.sidewaysSpeed == 0) {
            mc.player.setSprinting(false);
        }
    }
}