package com.fatal.modules;
import com.fatal.util.RotationUtil;
import net.minecraft.client.MinecraftClient;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.player.PlayerEntity;
public class Aimbot{
    public boolean enabled=false;
    public void tick(MinecraftClient mc){
        if(!enabled||mc.player==null||mc.world==null)return;
        LivingEntity t=null;double md=36;
        for(var e:mc.world.getEntities()){
            if(!(e instanceof PlayerEntity p))continue;
            if(p==mc.player||!p.isAlive())continue;
            double d=mc.player.squaredDistanceTo(p);
            if(d<md){md=d;t=p;}
        }
        if(t==null)return;
        float[]r=RotationUtil.getRotations(mc.player,t);
        mc.player.setYaw(r[0]);mc.player.setPitch(r[1]);
    }
}
