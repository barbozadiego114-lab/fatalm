package com.fatal.modules;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.particle.Particle;
import net.minecraft.particle.ParticleEffect;
import net.minecraft.particle.ParticleTypes;
import java.lang.reflect.Method;

public class PlayerAura {
    public boolean enabled = false;
    private int theme = 0;
    private final String[] THEMES = {"Verde","Vermelho","Roxo","Branco","Ciano"};
    private long lastSpawn = 0;
    private Method addParticleMethod = null;

    public String getThemeName() { return THEMES[theme]; }
    public void nextTheme() { theme = (theme + 1) % THEMES.length; }

    public void tick(MinecraftClient mc) {
        if (!enabled || mc.player == null || mc.world == null) return;
        long now = System.currentTimeMillis();
        if (now - lastSpawn < 60) return;
        lastSpawn = now;
        double x = mc.player.getX();
        double y = mc.player.getY() + 1.0;
        double z = mc.player.getZ();
        double r = 0.7;
        ParticleEffect p = getParticle();
        try {
            if (addParticleMethod == null) {
                addParticleMethod = mc.particleManager.getClass()
                    .getMethod("addParticle", ParticleEffect.class,
                        double.class, double.class, double.class,
                        double.class, double.class, double.class);
            }
            for (int i = 0; i < 8; i++) {
                double angle = (Math.PI * 2.0 / 8.0) * i + (now * 0.004);
                double px = x + Math.cos(angle) * r;
                double pz = z + Math.sin(angle) * r;
                final double fpx = px, fpy = y, fpz = pz;
                final Method m = addParticleMethod;
                mc.execute(() -> {
                    try { m.invoke(mc.particleManager, p, fpx, fpy, fpz, 0.0, 0.03, 0.0); }
                    catch (Exception ignored) {}
                });
            }
        } catch (Exception ignored) {}
    }

    private ParticleEffect getParticle() {
        return switch (theme) {
            case 1 -> ParticleTypes.FLAME;
            case 2 -> ParticleTypes.WITCH;
            case 3 -> ParticleTypes.CLOUD;
            case 4 -> ParticleTypes.SPLASH;
            default -> ParticleTypes.COMPOSTER;
        };
    }
}
