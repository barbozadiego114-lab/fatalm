package com.fatal.modules;
import net.minecraft.client.MinecraftClient;
public class Criticals{
    public boolean enabled=false;
    public void tick(MinecraftClient mc){
        if(!enabled||mc.player==null)return;
        if(mc.player.isOnGround())mc.player.addVelocity(0,0.11,0);
    }
}
