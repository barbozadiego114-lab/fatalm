package com.fatal.modules.movement;
import com.fatal.module.Category;
import com.fatal.module.Module;
import net.minecraft.client.MinecraftClient;
import net.minecraft.entity.vehicle.BoatEntity;
public class BoatFly extends Module {
    public BoatFly() { super("BoatFly", "Voa usando um barco", Category.MOVEMENT); }
    @Override
    public void onTick(MinecraftClient mc) {
        if (mc.player == null) return;
        if (mc.player.getVehicle() instanceof BoatEntity boat) {
            boat.setVelocity(boat.getVelocity().x, 0.1, boat.getVelocity().z);
        }
    }
}