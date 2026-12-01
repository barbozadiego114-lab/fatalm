package com.fatal.modules;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.render.VertexConsumerProvider;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.util.math.RotationAxis;

public class Wings {
    public boolean enabled = false;
    private float flapAngle = 0;
    private float flapDir = 1;

    public void renderWings(MatrixStack matrices, VertexConsumerProvider vcp, float tickDelta) {
        if (!enabled) return;

        // animação de bater asas
        flapAngle += flapDir * 3f;
        if (flapAngle > 30f || flapAngle < -10f) flapDir *= -1;

        // asa esquerda
        matrices.push();
        matrices.translate(-0.4, 0.2, 0.1);
        matrices.multiply(RotationAxis.POSITIVE_Z.rotationDegrees(-flapAngle));
        renderWingShape(matrices, vcp, false);
        matrices.pop();

        // asa direita
        matrices.push();
cat > src/main/java/com/fatal/modules/PlayerAura.java << 'EOF'
package com.fatal.modules;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.particle.ParticleTypes;
import net.minecraft.util.math.Vec3d;

public class PlayerAura {
    public boolean enabled = false;
    public int colorTheme = 0; // 0=roxo 1=vermelho 2=azul 3=verde 4=dourado

    private final String[][] THEMES = {
        {"roxo",   "Roxo"},
        {"vermelho","Vermelho"},
        {"azul",   "Azul"},
        {"verde",  "Verde"},
        {"dourado","Dourado"}
    };

    private int tick = 0;

    public void tick(MinecraftClient mc) {
        if (!enabled || mc.player == null || mc.world == null) return;
        tick++;
        if (tick % 2 != 0) return;

        ClientWorld world = mc.world;
        Vec3d pos = mc.player.getPos();
        double t = tick * 0.15;

        for (int i = 0; i < 6; i++) {
            double angle = t + (Math.PI * 2 / 6) * i;
            double ox = Math.cos(angle) * 0.6;
            double oz = Math.sin(angle) * 0.6;
            world.addParticle(getParticle(),
                pos.x + ox, pos.y + 0.5, pos.z + oz,
                0, 0.05, 0);
        }
    }

    private net.minecraft.particle.ParticleEffect getParticle() {
        return switch (colorTheme) {
            case 1 -> ParticleTypes.FLAME;
            case 2 -> ParticleTypes.DRIPPING_WATER;
            case 3 -> ParticleTypes.COMPOSTER;
            case 4 -> ParticleTypes.GOLD_ORE_MEDIUM;
            default -> ParticleTypes.WITCH;
        };
    }

    public String getThemeName() {
        return THEMES[colorTheme][1];
    }

    public void nextTheme() {
        colorTheme = (colorTheme + 1) % THEMES.length;
    }
}
