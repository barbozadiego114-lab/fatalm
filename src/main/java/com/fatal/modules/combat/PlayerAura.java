package com.fatal.modules.combat;
import com.fatal.module.Category;
import com.fatal.module.Module;
import net.minecraft.client.MinecraftClient;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.util.Hand;
public class PlayerAura extends Module {
    public int colorTheme = 0;
    public static final String[] NAMES = {"Roxo","Vermelho","Azul","Verde","Dourado"};
    private long last = 0;
    public PlayerAura() { super("PlayerAura", "Aura visual colorida ao redor do player", Category.COMBAT); }
    @Override
    public void onTick(MinecraftClient mc) {
        if (mc.player == null || mc.world == null) return;
        long now = System.currentTimeMillis();
        if (now - last < 700) return;
        for (var entity : mc.world.getEntities()) {
            if (!(entity instanceof PlayerEntity pe) || pe == mc.player) continue;
            if (mc.player.distanceTo(pe) < 4.5) {
                mc.interactionManager.attackEntity(mc.player, pe);
                mc.player.swingHand(Hand.MAIN_HAND);
                last = now; break;
            }
        }
    }
    public String getThemeName() { return NAMES[colorTheme % NAMES.length]; }
    public void nextTheme() { colorTheme = (colorTheme + 1) % NAMES.length; }
}