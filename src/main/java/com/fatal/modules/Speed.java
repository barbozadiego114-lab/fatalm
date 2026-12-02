package com.fatal.modules;
import net.minecraft.client.MinecraftClient;
public class Speed{
    public boolean enabled=false;
    public void tick(MinecraftClient mc){
        if(!enabled||mc.player==null)return;
        if(mc.player.forwardSpeed!=0||mc.player.sidewaysSpeed!=0)
            mc.player.setSprinting(true);
        var v=mc.player.getVelocity();
        mc.player.setVelocity(v.x*1.5,v.y,v.z*1.5);
    }
}
