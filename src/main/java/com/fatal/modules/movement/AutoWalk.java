package com.fatal.modules.movement;
import com.fatal.module.Category;
import com.fatal.module.Module;
import net.minecraft.client.MinecraftClient;
public class AutoWalk extends Module {
    public AutoWalk() { super("Auto Walk", "Anda para frente automaticamente", Category.MOVEMENT); }
    @Override
    public void onTick(MinecraftClient mc) {
        if (mc.player == null) return;
        mc.options.forwardKey.setPressed(true);
    }
    @Override
    public void onDisable() {
        var mc = MinecraftClient.getInstance();
        if (mc != null) mc.options.forwardKey.setPressed(false);
    }
}