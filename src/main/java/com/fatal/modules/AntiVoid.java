package com.fatal.modules;
import net.minecraft.client.MinecraftClient;
public class AntiVoid{
    public boolean enabled=false;
    public void tick(MinecraftClient mc){
        if(!enabled||mc.player==null)return;
        if(mc.player.getY()<0&&mc.player.getVelocity().y<-0.5){
            mc.player.setVelocity(mc.player.getVelocity().x,0.1,mc.player.getVelocity().z);
        }
    }
}
