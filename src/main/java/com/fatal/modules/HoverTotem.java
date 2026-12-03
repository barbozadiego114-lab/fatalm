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
        PlayerInventory inv = mc.player.getInventory();
        for (int i = 0; i < inv.main.size(); i++) {
            if (inv.main.get(i).getItem() == Items.TOTEM_OF_UNDYING) {
                ItemStack totem = inv.main.get(i).copy();
                inv.main.set(i, ItemStack.EMPTY);
                inv.offHand.set(0, totem);
                break;
            }
        }
    }
}
