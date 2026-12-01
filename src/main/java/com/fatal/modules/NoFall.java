package com.fatal.modules;
import net.minecraft.client.MinecraftClient;
public class NoFall{
    public boolean enabled=false;
    public void tick(MinecraftClient mc){
        if(!enabled||mc.player==null)return;
        if(mc.player.getVelocity().y<0)mc.player.setOnGround(true);
    }
}
