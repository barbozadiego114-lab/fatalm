package com.fatal.modules;
import net.minecraft.client.MinecraftClient;
import net.minecraft.util.math.Vec3d;
public class FreeCam{
    public boolean enabled=false;
    private Vec3d sp;private float sy,sp2;
    public void tick(MinecraftClient mc){
        if(mc.player==null)return;
        if(enabled&&sp==null){
            sp=mc.player.position();sy=mc.player.getYaw();sp2=mc.player.getPitch();
            mc.player.noClip=true;mc.player.getAbilities().flying=true;
        }else if(!enabled&&sp!=null){
            mc.player.noClip=false;mc.player.getAbilities().flying=false;
            mc.player.requestTeleport(sp.x,sp.y,sp.z);
            mc.player.setYaw(sy);mc.player.setPitch(sp2);sp=null;
        }
    }
}
