package com.fatal.modules;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.particle.ParticleManager;
import net.minecraft.particle.ParticleTypes;

public class PlayerAura {
    public boolean enabled = false;
    private int theme = 0;
    private final String[] THEMES = {"Verde","Vermelho","Roxo","Branco","Ciano"};
    private long lastSpawn = 0;

    public String getThemeName() { return THEMES[theme]; }
    public void nextTheme() { theme = (theme + 1) % THEMES.length; }

    public void tick(MinecraftClient mc) {
        if (!enabled || mc.player == null) return;
        long now = System.currentTimeMillis();
        if (now - lastSpawn < 50) return;
        lastSpawn = now;
        double x = mc.player.getX();
        double y = mc.player.getY() + mc.player.getHeight() / 2.0;
        double z = mc.player.getZ();
        double r = 0.6;
        for (int i = 0; i < 6; i++) {
            double angle = (Math.PI * 2 / 6) * i + (now * 0.003);
            double px = x + Math.cos(angle) * r;
            double pz = z + Math.sin(angle) * r;
            float[] vel = getColor();
            mc.world.addParticle(getParticle(), px, y, pz, vel[0], vel[1], vel[2]);
        }
    }

    private net.minecraft.particle.ParticleEffect getParticle() {
        return switch (theme) {
            case 1 -> ParticleTypes.FLAME;
            case 2 -> ParticleTypes.WITCH;
            case 3 -> ParticleTypes.CLOUD;
            case 4 -> ParticleTypes.DRIPPING_WATER;
            default -> ParticleTypes.COMPOSTER;
        };
    }

    private float[] getColor() {
        return switch (theme) {
            case 1 -> new float[]{0.05f, 0, 0};
            case 2 -> new float[]{0.02f, 0, 0.05f};
            case 3 -> new float[]{0.02f, 0.02f, 0.02f};
            case 4 -> new float[]{0, 0.02f, 0.05f};
            default -> new float[]{0, 0.05f, 0};
        };
    }
}
