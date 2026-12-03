package com.fatal.modules;
import net.minecraft.client.MinecraftClient;
import net.minecraft.block.Block;
import net.minecraft.block.Blocks;
import java.util.Set;
public class XRay {
    public boolean enabled=false;
    public static boolean isActive=false;
    public static final Set<Block> VISIBLE=Set.of(
        Blocks.DIAMOND_ORE,Blocks.DEEPSLATE_DIAMOND_ORE,
        Blocks.IRON_ORE,Blocks.DEEPSLATE_IRON_ORE,
        Blocks.GOLD_ORE,Blocks.DEEPSLATE_GOLD_ORE,
        Blocks.ANCIENT_DEBRIS,Blocks.CHEST,Blocks.ENDER_CHEST
    );
    public void tick(MinecraftClient mc){
        isActive=enabled;
        if(enabled&&mc.worldRenderer!=null)mc.worldRenderer.reload();
    }
}
