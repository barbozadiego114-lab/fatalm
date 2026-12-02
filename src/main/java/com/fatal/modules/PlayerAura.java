package com.fatal.modules;

import net.minecraft.client.MinecraftClient;
import net.minecraft.particle.ParticleTypes;
import net.minecraft.particle.ParticleEffect;

public class PlayerAura {
    public boolean enabled = false;
    public int colorTheme = 0;
    private int tick = 0;
    public static final String[] NAMES = {"Roxo","Vermelho","Azul","Verde","Dourado"};

    public void tick(MinecraftClient mc) {
        if (!enabled || mc.player == null || mc.world == null) return;
        tick++;
        if (tick % 2 != 0) return;
        double x = mc.player.getX();
        double y = mc.player.getY();
        double z = mc.player.getZ();
        double t = tick * 0.15;
        ParticleEffect particle = getParticle();
        for (int i = 0; i < 6; i++) {
            double angle = t + (Math.PI * 2.0 / 6) * i;
            mc.world.addParticle(particle,
                x + Math.cos(angle) * 0.6,
                y + 0.5,
                z + Math.sin(angle) * 0.6,
                0.0, 0.05, 0.0);
        }
    }

    private ParticleEffect getParticle() {
        return switch (colorTheme) {
            case 1 -> ParticleTypes.FLAME;
            case 2 -> ParticleTypes.SPLASH;
            case 3 -> ParticleTypes.HAPPY_VILLAGER;
            case 4 -> ParticleTypes.ENCHANT;
            default -> ParticleTypes.WITCH;
        };
    }

    public String getThemeName() { return NAMES[colorTheme]; }
    public void nextTheme() { colorTheme = (colorTheme + 1) % NAMES.length; }
}
