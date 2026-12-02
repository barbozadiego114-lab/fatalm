package com.fatal.modules;
import net.minecraft.client.MinecraftClient;
public class BunnyHop{
    public boolean enabled=false;
    public void tick(MinecraftClient mc){
        if(!enabled||mc.player==null)return;
        if(mc.player.isOnGround()){
            mc.player.jump();
            mc.player.setSprinting(true);
        }
    }
}
