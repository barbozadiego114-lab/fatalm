package com.fatal.modules.utility;
import com.fatal.module.Category;
import com.fatal.module.Module;
import net.minecraft.client.MinecraftClient;
import net.minecraft.block.BlockState;
import net.minecraft.util.math.BlockPos;
public class AutoTool extends Module {
    public AutoTool() { super("Auto Tool", "Seleciona automaticamente a melhor ferramenta", Category.UTILITY); }
    @Override
    public void onTick(MinecraftClient mc) {
        if (mc.player == null || mc.crosshairTarget == null) return;
        if (mc.crosshairTarget instanceof net.minecraft.util.hit.BlockHitResult bhr) {
            BlockPos pos = bhr.getBlockPos();
            if (mc.world == null) return;
            BlockState state = mc.world.getBlockState(pos);
            var inv = mc.player.getInventory();
            int best = -1;
            float bestSpeed = 1f;
            for (int i = 0; i < 9; i++) {
                float speed = inv.getStack(i).getMiningSpeedMultiplier(state);
                if (speed > bestSpeed) { bestSpeed = speed; best = i; }
            }
            if (best >= 0) inv.selectedSlot = best;
        }
    }
}