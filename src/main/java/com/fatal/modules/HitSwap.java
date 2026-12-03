package com.fatal.modules;
import net.minecraft.client.MinecraftClient;
import net.minecraft.item.ItemStack;
import net.minecraft.registry.tag.ItemTags;
import java.lang.reflect.Field;

public class HitSwap {
    public boolean enabled = false;
    private Field selectedSlotField = null;

    public void tick(MinecraftClient mc) {
        if (!enabled || mc.player == null) return;
        var inv = mc.player.getInventory();
        for (int i = 0; i < 9; i++) {
            ItemStack stack = inv.getStack(i);
            if (stack.isIn(ItemTags.SWORDS) || stack.isIn(ItemTags.AXES)) {
                try {
                    if (selectedSlotField == null) {
                        selectedSlotField = inv.getClass().getDeclaredField("selectedSlot");
                        selectedSlotField.setAccessible(true);
                    }
                    selectedSlotField.setInt(inv, i);
                } catch (Exception ignored) {}
                break;
            }
        }
    }
}
