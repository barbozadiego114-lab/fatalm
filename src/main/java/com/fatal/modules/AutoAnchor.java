package com.fatal.modules;
import net.minecraft.client.MinecraftClient;
import net.minecraft.item.Items;
import net.minecraft.util.Hand;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.Vec3d;
public class AutoAnchor {
    public boolean enabled = false;
    public void tick(MinecraftClient mc) {
        if (!enabled || mc.player == null || mc.world == null) return;
        var stack = mc.player.getMainHandStack();
        if (stack.getItem() != Items.RESPAWN_ANCHOR) return;
        BlockPos pos = mc.player.getBlockPos().down();
        mc.interactionManager.interactBlock(mc.player, Hand.MAIN_HAND,
            new BlockHitResult(Vec3d.ofCenter(pos), Direction.UP, pos, false));
    }
}
