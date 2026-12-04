package com.fatal.modules.combat;
import com.fatal.module.Category;
import com.fatal.module.Module;
import net.minecraft.client.MinecraftClient;
import net.minecraft.entity.LivingEntity;
import net.minecraft.util.Hand;
public class ComboHelper extends Module {
    private long last = 0;
    public ComboHelper() { super("Combo Helper", "Auxilia combos com ataques sincronizados", Category.COMBAT); }
    @Override
    public void onTick(MinecraftClient mc) {
        if (mc.player == null || mc.world == null) return;
        long now = System.currentTimeMillis();
        if (now - last < 300) return;
        for (var entity : mc.world.getEntities()) {
            if (!(entity instanceof LivingEntity le) || le == mc.player || !le.isAlive()) continue;
            if (mc.player.distanceTo(le) < 4.0) {
                mc.interactionManager.attackEntity(mc.player, le);
                mc.player.swingHand(Hand.MAIN_HAND);
                last = now; break;
            }
        }
    }
}