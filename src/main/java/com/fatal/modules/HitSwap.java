package com.fatal.modules;
import net.minecraft.client.MinecraftClient;
import net.minecraft.item.SwordItem;
import net.minecraft.item.AxeItem;
public class HitSwap {
    public boolean enabled = false;
    public void tick(MinecraftClient mc) {
        if (!enabled || mc.player == null) return;
        var inv = mc.player.getInventory();
        for (int i = 0; i < 9; i++) {
            var item = inv.getStack(i).getItem();
            if (item instanceof SwordItem || item instanceof AxeItem) {
                inv.selectedSlot = i; break;
            }
        }
    }
}
