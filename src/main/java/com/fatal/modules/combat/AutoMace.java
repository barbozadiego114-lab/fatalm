package com.fatal.modules.combat;
import com.fatal.module.Category;
import com.fatal.module.Module;
import net.minecraft.client.MinecraftClient;
import net.minecraft.entity.LivingEntity;
import net.minecraft.item.Items;
import net.minecraft.util.Hand;
public class AutoMace extends Module {
    public AutoMace() { super("AutoMace", "Usa maça automaticamente ao cair sobre inimigos", Category.COMBAT); }
    @Override
    public void onTick(MinecraftClient mc) {
        if (mc.player == null || mc.world == null) return;
        if (!mc.player.getMainHandStack().isOf(Items.MACE)) return;
        if (-mc.player.getVelocity().y < 2.0) return;
        for (var entity : mc.world.getEntities()) {
            if (!(entity instanceof LivingEntity le) || le == mc.player) continue;
            if (mc.player.distanceTo(le) < 3.5) {
                mc.interactionManager.attackEntity(mc.player, le);
                mc.player.swingHand(Hand.MAIN_HAND);
                break;
            }
        }
    }
}