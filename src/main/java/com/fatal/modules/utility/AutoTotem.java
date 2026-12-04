package com.fatal.modules.utility;
import com.fatal.module.Category;
import com.fatal.module.Module;
import net.minecraft.client.MinecraftClient;
import net.minecraft.item.Items;
public class AutoTotem extends Module {
    public AutoTotem() { super("Auto Totem", "Equipa tótem automaticamente na offhand", Category.UTILITY); }
    @Override
    public void onTick(MinecraftClient mc) {
        if (mc.player == null || mc.interactionManager == null) return;
        var inv = mc.player.getInventory();
        if (!mc.player.getOffHandStack().isOf(Items.TOTEM_OF_UNDYING)) {
            for (int i = 0; i < inv.size(); i++) {
                if (inv.getStack(i).isOf(Items.TOTEM_OF_UNDYING)) {
                    mc.interactionManager.clickSlot(0, i, 0, net.minecraft.screen.slot.SlotActionType.PICKUP, mc.player);
                    mc.interactionManager.clickSlot(0, 45, 0, net.minecraft.screen.slot.SlotActionType.PICKUP, mc.player);
                    mc.interactionManager.clickSlot(0, i, 0, net.minecraft.screen.slot.SlotActionType.PICKUP, mc.player);
                    break;
                }
            }
        }
    }
}