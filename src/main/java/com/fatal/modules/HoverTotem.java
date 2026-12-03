package com.fatal.modules;
import net.minecraft.client.MinecraftClient;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.entity.player.PlayerInventory;

public class HoverTotem {
    public boolean enabled = false;
    public void tick(MinecraftClient mc) {
        if (!enabled || mc.player == null) return;
        if (mc.player.getOffHandStack().getItem() == Items.TOTEM_OF_UNDYING) return;
        var inv = mc.player.getInventory();
        for (int i = 0; i < inv.size(); i++) {
            if (inv.getStack(i).getItem() == Items.TOTEM_OF_UNDYING) {
                ItemStack totem = inv.getStack(i).copy();
                inv.setStack(i, ItemStack.EMPTY);
                mc.player.getInventory().offHand.set(0, totem);
                break;
            }
        }
    }
}
