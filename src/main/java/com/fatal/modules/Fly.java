package com.fatal.modules;
import net.minecraft.client.MinecraftClient;
public class Fly{
    public boolean enabled=false;
    public void tick(MinecraftClient mc){
        if(mc.player==null)return;
        var a=mc.player.getAbilities();
        if(enabled){a.flying=true;a.allowFlying=true;a.setFlySpeed(0.15f);}
        else if(!a.creativeMode){a.allowFlying=false;a.flying=false;}
    }
}
