package com.fatal.util;
import net.minecraft.entity.player.PlayerEntity;
public class AntiCheatSpoof{
    private static final float MAX=15f;
    public static void smoothRotate(PlayerEntity p,float ty,float tp){
        float cy=p.getYaw(),cp=p.getPitch();
        float dy=wrap(ty-cy),dp=tp-cp;
        p.setYaw(cy+(Math.abs(dy)>MAX?Math.signum(dy)*MAX:dy));
        p.setPitch(cp+(Math.abs(dp)>MAX?Math.signum(dp)*MAX:dp));
    }
    private static float wrap(float d){
        d%=360f;if(d>=180f)d-=360f;if(d<-180f)d+=360f;return d;
    }
}
