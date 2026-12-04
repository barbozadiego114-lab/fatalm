package com.fatal.modules.utility;
import com.fatal.module.Category;
import com.fatal.module.Module;
import net.minecraft.client.MinecraftClient;
public class AntiTrap extends Module {
    public AntiTrap() { super("Anti Trap", "Detecta e evita armadilhas automaticamente", Category.UTILITY); }
    @Override
    public void onTick(MinecraftClient mc) {
        if (mc.player == null || mc.world == null) return;
        var pos = mc.player.getBlockPos();
        boolean trapped = !mc.world.getBlockState(pos.up()).isAir()
                       && !mc.world.getBlockState(pos.up(2)).isAir();
        if (trapped) {
            mc.player.addVelocity(0, 0.4, 0);
        }
    }
}