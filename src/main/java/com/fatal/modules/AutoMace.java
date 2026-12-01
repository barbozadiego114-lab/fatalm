package com.fatal.modules;
import net.minecraft.client.MinecraftClient;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.Items;
import net.minecraft.util.Hand;
public class AutoMace{
    public boolean enabled=false;
    public void tick(MinecraftClient mc){
        if(!enabled||mc.player==null||mc.world==null)return;
        if(mc.player.getMainHandStack().getItem()!=Items.MACE)return;
        if(mc.player.getVelocity().y>=-0.1)return;
        for(var e:mc.world.getEntities()){
            if(!(e instanceof PlayerEntity p))continue;
            if(p==mc.player||!p.isAlive())continue;
            if(mc.player.squaredDistanceTo(p)<9&&mc.player.getY()-p.getY()>=2){
                mc.interactionManager.attackEntity(mc.player,p);
                mc.player.swingHand(Hand.MAIN_HAND);break;
            }
        }
    }
}
