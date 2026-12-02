package com.fatal.modules;
import net.minecraft.client.MinecraftClient;
public class FullBright{
    public boolean enabled=false;
    public void tick(MinecraftClient mc){
        if(mc.options==null)return;
        mc.options.gamma().setValue(enabled?16.0:1.0);
    }
}
