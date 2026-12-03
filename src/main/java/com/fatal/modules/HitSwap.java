package com.fatal.modules;
import net.minecraft.client.MinecraftClient;
import net.minecraft.item.ItemStack;
import net.minecraft.item.SwordItem;
import net.minecraft.item.AxeItem;
import net.minecraft.registry.tag.ItemTags;

public class HitSwap {
    public boolean enabled = false;
    public void tick(MinecraftClient mc) {
        if (!enabled || mc.player == null) return;
        var inv = mc.player.getInventory();
        for (int i = 0; i < 9; i++) {
            ItemStack stack = inv.getStack(i);
            if (stack.isIn(ItemTags.SWORDS) || stack.isIn(ItemTags.AXES)) {
                inv.selectedSlot = i;
                break;
            }
        }
    }
}
