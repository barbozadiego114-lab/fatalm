package com.fatal.modules;
import net.minecraft.client.MinecraftClient;
import net.minecraft.entity.vehicle.BoatEntity;
public class BoatFly{
    public boolean enabled=false;
    public void tick(MinecraftClient mc){
        if(!enabled||mc.player==null)return;
        if(!(mc.player.getVehicle() instanceof BoatEntity b))return;
        var v=b.getVelocity();
        double y=mc.options.jumpKey.isPressed()?0.08:mc.options.sneakKey.isPressed()?-0.08:v.y*0.6;
        b.setVelocity(v.x,y,v.z);b.setOnGround(false);
    }
}
