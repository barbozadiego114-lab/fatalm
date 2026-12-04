package com.fatal.modules.movement;
import com.fatal.module.Category;
import com.fatal.module.Module;
import net.minecraft.client.MinecraftClient;
public class Sprint extends Module {
    public Sprint() { super("Sprint", "Sprint automático contínuo", Category.MOVEMENT); }
    @Override
    public void onTick(MinecraftClient mc) {
        if (mc.player == null) return;
        mc.player.setSprinting(true);
    }
}