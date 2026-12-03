package com.fatal.modules;
import net.minecraft.client.MinecraftClient;
public class FpsBoost {
    public boolean enabled=false;
    public void tick(MinecraftClient mc){
        if(mc.options==null)return;
        if(enabled){
            mc.options.getMaxFps().setValue(260);
            mc.options.getViewDistance().setValue(2);
            mc.options.getEntityDistanceScaling().setValue(0.5);
        }
    }
}
