package com.fatal.modules.visuals;
import com.fatal.module.Category;
import com.fatal.module.Module;
import net.minecraft.client.MinecraftClient;
public class FreeCam extends Module {
    private float savedYaw, savedPitch;
    private boolean saved = false;
    public FreeCam() { super("Freecam", "Movimento livre da câmera sem mover o player", Category.VISUALS); }
    @Override
    public void onEnable() {
        var mc = MinecraftClient.getInstance();
        if (mc.player != null) { savedYaw = mc.player.getYaw(); savedPitch = mc.player.getPitch(); saved = true; }
    }
    @Override
    public void onDisable() {
        var mc = MinecraftClient.getInstance();
        if (mc.player != null && saved) { mc.player.setYaw(savedYaw); mc.player.setPitch(savedPitch); }
        saved = false;
    }
    @Override
    public void onTick(MinecraftClient mc) {}
}