package com.fatal.modules;
import net.minecraft.client.MinecraftClient;
public class Jesus{
    public boolean enabled=false;
    public void tick(MinecraftClient mc){
        if(!enabled||mc.player==null)return;
        if(mc.player.isTouchingWater()||mc.player.isInLava()){
            mc.player.addVelocity(0,0.08,0);
        }
    }
}
