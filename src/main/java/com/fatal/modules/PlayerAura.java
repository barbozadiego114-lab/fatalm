package com.fatal.modules;
import net.minecraft.client.MinecraftClient;
import net.minecraft.particle.ParticleTypes;
import net.minecraft.particle.SimpleParticleType;

public class PlayerAura {
    public boolean enabled = false;
    private int theme = 0;
    private final String[] THEMES = {"Verde","Vermelho","Roxo","Branco","Ciano"};
    private long lastSpawn = 0;

    public String getThemeName() { return THEMES[theme]; }
    public void nextTheme() { theme = (theme + 1) % THEMES.length; }

    public void tick(MinecraftClient mc) {
        if (!enabled || mc.player == null || mc.world == null) return;
        long now = System.currentTimeMillis();
        if (now - lastSpawn < 50) return;
        lastSpawn = now;
        double x = mc.player.getX();
        double y = mc.player.getY() + mc.player.getHeight() / 2.0;
        double z = mc.player.getZ();
        double r = 0.6;
        SimpleParticleType p = getParticle();
        for (int i = 0; i < 6; i++) {
            double angle = (Math.PI * 2 / 6) * i + (now * 0.003);
            double px = x + Math.cos(angle) * r;
            double pz = z + Math.sin(angle) * r;
            mc.world.addParticle(p, false, false, px, y, pz, 0, 0.02, 0);
        }
    }

    private SimpleParticleType getParticle() {
        return switch (theme) {
            case 1 -> ParticleTypes.FLAME;
            case 2 -> ParticleTypes.WITCH;
            case 3 -> ParticleTypes.CLOUD;
            case 4 -> ParticleTypes.SPLASH;
            default -> ParticleTypes.COMPOSTER;
        };
    }
}
