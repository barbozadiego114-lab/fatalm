package com.fatal.modules.movement;
import com.fatal.module.Category;
import com.fatal.module.Module;
import net.minecraft.client.MinecraftClient;
public class Fly extends Module {
    public Fly() { super("Fly", "Voa livremente no ar", Category.MOVEMENT); }
    @Override
    public void onTick(MinecraftClient mc) {
        if (mc.player == null) return;
        var abilities = mc.player.getAbilities();
        abilities.allowFlying = true;
        abilities.flying = true;
    }
    @Override
    public void onDisable() {
        var mc = MinecraftClient.getInstance();
        if (mc.player == null) return;
        var abilities = mc.player.getAbilities();
        abilities.allowFlying = false;
        abilities.flying = false;
    }
}