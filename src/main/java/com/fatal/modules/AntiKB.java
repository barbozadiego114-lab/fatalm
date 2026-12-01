package com.fatal.modules;
import net.minecraft.client.MinecraftClient;
public class AntiKB{
    public boolean enabled=false;
    public void tick(MinecraftClient mc){
        if(!enabled||mc.player==null)return;
        mc.player.setVelocity(mc.player.getVelocity().multiply(0.1,1,0.1));
    }
}
