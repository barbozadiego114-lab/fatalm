package com.fatal.util;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.util.math.Vec3d;
public class RotationUtil{
    public static float[] getRotations(PlayerEntity f,LivingEntity t){
        Vec3d d=t.getBoundingBox().getCenter().subtract(f.getEyePos());
        double dist=d.horizontalLength();
        float yaw=(float)(Math.toDegrees(Math.atan2(d.z,d.x)))-90f;
        float pitch=(float)(-Math.toDegrees(Math.atan2(d.y,dist)));
        return new float[]{yaw,pitch};
    }
}
