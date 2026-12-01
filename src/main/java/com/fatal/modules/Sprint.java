package com.fatal.modules;
import net.minecraft.client.MinecraftClient;
public class Sprint{
    public boolean enabled=false;
    public void tick(MinecraftClient mc){
        if(!enabled||mc.player==null)return;
        mc.player.setSprinting(true);
    }
}
