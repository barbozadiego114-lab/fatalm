package com.fatal.modules;

import net.minecraft.client.MinecraftClient;
import net.minecraft.particle.ParticleTypes;
import net.minecraft.util.math.Vec3d;

public class PlayerAura {
    public boolean enabled = false;
    public int colorTheme = 0;
    private int tick = 0;

    public static final String[] NAMES = {"Roxo","Vermelho","Azul","Verde","Dourado"};

    public void tick(MinecraftClient mc) {
        if (!enabled || mc.player == null || mc.world == null) return;
        tick++;
        if (tick % 2 != 0) return;
        Vec3d pos = mc.player.position();
        double t = tick * 0.15;
        for (int i = 0; i < 6; i++) {
            double angle = t + (Math.PI * 2 / 6) * i;
            mc.world.addParticle(
                getParticle(),
                pos.x + Math.cos(angle) * 0.6,
                pos.y + 0.5,
                pos.z + Math.sin(angle) * 0.6,
                0, 0.05, 0
            );
        }
    }

    private net.minecraft.particle.ParticleEffect getParticle() {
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
