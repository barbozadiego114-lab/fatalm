package com.fatal.modules;
import net.minecraft.client.MinecraftClient;
public class Spider{
    public boolean enabled=false;
    public void tick(MinecraftClient mc){
        if(!enabled||mc.player==null)return;
        if(mc.player.horizontalCollision)mc.player.addVelocity(0,0.2,0);
    }
}
