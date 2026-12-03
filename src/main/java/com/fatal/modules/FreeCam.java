package com.fatal.modules;
import net.minecraft.client.MinecraftClient;
public class FreeCam {
    public boolean enabled=false;
    private double sx,sy,sz;
    private float sYaw,sPitch;
    private boolean saved=false;
    public void tick(MinecraftClient mc){
        if(mc.player==null)return;
        if(enabled&&!saved){
            sx=mc.player.getX();sy=mc.player.getY();sz=mc.player.getZ();
            sYaw=mc.player.getYaw();sPitch=mc.player.getPitch();
            saved=true;
            mc.player.noClip=true;
            mc.player.getAbilities().flying=true;
            mc.player.getAbilities().allowFlying=true;
        }else if(!enabled&&saved){
            mc.player.noClip=false;
            mc.player.getAbilities().flying=false;
            mc.player.getAbilities().allowFlying=false;
            mc.player.requestTeleport(sx,sy,sz);
            mc.player.setYaw(sYaw);mc.player.setPitch(sPitch);
            saved=false;
        }
    }
}
