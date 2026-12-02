package com.fatal.modules;
import net.minecraft.client.MinecraftClient;
public class HighJump{
    public boolean enabled=false;
    public void tick(MinecraftClient mc){
        if(!enabled||mc.player==null)return;
        if(mc.player.isOnGround()&&mc.options.jumpKey.isPressed()){
            mc.player.addVelocity(0,0.5,0);
        }
    }
}
