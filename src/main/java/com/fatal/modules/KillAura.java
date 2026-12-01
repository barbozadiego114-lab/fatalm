package com.fatal.modules;
import com.fatal.util.*;
import net.minecraft.client.MinecraftClient;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.util.Hand;
public class KillAura {
    public boolean enabled=false;
    private long last=0;
    public void tick(MinecraftClient mc){
        if(!enabled||mc.player==null||mc.world==null)return;
        long now=System.currentTimeMillis();
        if(now-last<85)return;
        LivingEntity t=null;double md=12.25;
        for(var e:mc.world.getEntities()){
            if(!(e instanceof PlayerEntity p))continue;
            if(p==mc.player||!p.isAlive())continue;
            double d=mc.player.squaredDistanceTo(p);
            if(d<md){md=d;t=p;}
        }
        if(t==null)return;
        float[]r=RotationUtil.getRotations(mc.player,t);
        AntiCheatSpoof.smoothRotate(mc.player,r[0],r[1]);
        mc.interactionManager.attackEntity(mc.player,t);
        mc.player.swingHand(Hand.MAIN_HAND);last=now;
    }
}
