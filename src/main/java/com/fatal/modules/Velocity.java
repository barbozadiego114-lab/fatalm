package com.fatal.modules;
import net.minecraft.client.MinecraftClient;
public class Velocity{
    public boolean enabled=false;
    public void tick(MinecraftClient mc){
        if(!enabled||mc.player==null)return;
        var v=mc.player.getVelocity();
        mc.player.setVelocity(v.x*0.1,v.y,v.z*0.1);
    }
}
