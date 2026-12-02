package com.fatal.modules;

import net.minecraft.client.MinecraftClient;
import net.minecraft.item.Items;
import net.minecraft.item.ItemStack;
import net.minecraft.util.Hand;

public class AutoTotem {
    public boolean enabled = false;

    public void tick(MinecraftClient mc) {
        if (!enabled || mc.player == null) return;
        if (mc.player.getOffHandStack().getItem() == Items.TOTEM_OF_UNDYING) return;
        var inv = mc.player.getInventory();
        for (int i = 0; i < inv.size(); i++) {
            ItemStack stack = inv.getStack(i);
            if (stack.getItem() == Items.TOTEM_OF_UNDYING) {
                mc.interactionManager.clickSlot(
                    mc.player.currentScreenHandler.syncId,
                    i < 9 ? i + 36 : i,
                    0,
                    net.minecraft.screen.slot.SlotActionType.PICKUP,
                    mc.player
                );
                break;
            }
        }
    }
}
