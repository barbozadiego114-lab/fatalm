package com.fatal.modules.utility;
import com.fatal.module.Category;
import com.fatal.module.Module;
import net.minecraft.client.MinecraftClient;
import net.minecraft.item.Items;
public class ElytraSwap extends Module {
    public ElytraSwap() { super("Elytra Swap", "Troca para elytra automaticamente no ar", Category.UTILITY); }
    @Override
    public void onTick(MinecraftClient mc) {
        if (mc.player == null || mc.interactionManager == null) return;
        boolean falling = !mc.player.isOnGround() && mc.player.getVelocity().y < -1.0;
        if (!falling) return;
        var inv = mc.player.getInventory();
        for (int i = 0; i < inv.size(); i++) {
            if (inv.getStack(i).isOf(Items.ELYTRA)) {
                mc.interactionManager.clickSlot(0, i, 0, net.minecraft.screen.slot.SlotActionType.PICKUP, mc.player);
                mc.interactionManager.clickSlot(0, 6,  0, net.minecraft.screen.slot.SlotActionType.PICKUP, mc.player);
                mc.interactionManager.clickSlot(0, i,  0, net.minecraft.screen.slot.SlotActionType.PICKUP, mc.player);
                break;
            }
        }
    }
}