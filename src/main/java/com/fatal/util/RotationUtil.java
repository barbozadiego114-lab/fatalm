package com.fatal.util;

import net.minecraft.entity.LivingEntity;
import net.minecraft.util.math.Vec3d;

public class RotationUtil {

    /**
     * Returns {yaw, pitch} in degrees to look from {@code from} at {@code target}'s eye.
     */
    public static float[] getRotations(Vec3d from, LivingEntity target) {
        Vec3d to = target.getEyePos();
        double dx = to.x - from.x;
        double dy = to.y - from.y;
        double dz = to.z - from.z;
        double dist = Math.sqrt(dx * dx + dz * dz);
        float yaw   = (float)(Math.toDegrees(Math.atan2(dz, dx)) - 90.0);
        float pitch = (float)(-Math.toDegrees(Math.atan2(dy, dist)));
        return new float[]{yaw, pitch};
    }

    public static float wrapYaw(float yaw) {
        yaw %= 360f;
        if (yaw >= 180f)  yaw -= 360f;
        if (yaw < -180f) yaw += 360f;
        return yaw;
    }
}
