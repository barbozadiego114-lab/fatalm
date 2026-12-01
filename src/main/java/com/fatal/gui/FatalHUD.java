package com.fatal.gui;

import com.fatal.FatalClient;
import com.fatal.modules.SelfDestruct;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import org.lwjgl.glfw.GLFW;

public class FatalHUD {
    private static final int TOGGLE_KEY = GLFW.GLFW_KEY_INSERT;
    private long lastToggle = 0;
    private long lastClick = 0;

    public void render(DrawContext ctx) {
        MinecraftClient mc = MinecraftClient.getInstance();
        if (mc.player == null) return;

        long now = System.currentTimeMillis();
        if (GLFW.glfwGetKey(mc.getWindow().getHandle(), TOGGLE_KEY) == GLFW.GLFW_PRESS
                && now - lastToggle > 300) {
            lastToggle = now;
            FatalClient.guiVisible = !FatalClient.guiVisible;
        }

        // overlay de tema de cor
        int themeColor = FatalClient.worldTheme.getColor();
        if (themeColor != 0) {
            ctx.fill(0, 0, mc.getWindow().getScaledWidth(), mc.getWindow().getScaledHeight(), themeColor);
        }

        int x = 4, y = 4;
        ctx.fill(x - 2, y - 2, x + 170, y + 160, 0xAA000000);
        ctx.drawText(mc.textRenderer, "§c§lFATAL §7— lifesteal Cheetos do fatalo", x, y, 0xFFFFFFFF, false);
        y += 12;

        double mx = mc.mouse.getX() / mc.getWindow().getScaleFactor();
        double my = mc.mouse.getY() / mc.getWindow().getScaleFactor();
        boolean lmb = GLFW.glfwGetMouseButton(mc.getWindow().getHandle(), GLFW.GLFW_MOUSE_BUTTON_LEFT) == GLFW.GLFW_PRESS
                && now - lastClick > 200;

        y = btn(ctx, mc, "Kill Aura",  x, y, mx, my, lmb, now, () -> FatalClient.killAura.enabled  ^= true, FatalClient.killAura.enabled);
        y = btn(ctx, mc, "Aimbot",     x, y, mx, my, lmb, now, () -> FatalClient.aimbot.enabled    ^= true, FatalClient.aimbot.enabled);
        y = btn(ctx, mc, "Fly",        x, y, mx, my, lmb, now, () -> FatalClient.fly.enabled       ^= true, FatalClient.fly.enabled);
        y = btn(ctx, mc, "Boat Fly",   x, y, mx, my, lmb, now, () -> FatalClient.boatFly.enabled   ^= true, FatalClient.boatFly.enabled);
        y = btn(ctx, mc, "Auto Mace",  x, y, mx, my, lmb, now, () -> FatalClient.autoMace.enabled  ^= true, FatalClient.autoMace.enabled);
        y = btn(ctx, mc, "FreeCam",    x, y, mx, my, lmb, now, () -> FatalClient.freeCam.enabled   ^= true, FatalClient.freeCam.enabled);
        y = btn(ctx, mc, "XRay",       x, y, mx, my, lmb, now, () -> FatalClient.xray.enabled      ^= true, FatalClient.xray.enabled);
        y = btn(ctx, mc, "BK Model",   x, y, mx, my, lmb, now, () -> FatalClient.bkViewModel.enabled ^= true, FatalClient.bkViewModel.enabled);
        y = btn(ctx, mc, "Asas",       x, y, mx, my, lmb, now, () -> FatalClient.wings.enabled     ^= true, FatalClient.wings.enabled);
        y = btn(ctx, mc, "Aura §7[" + FatalClient.playerAura.getThemeName() + "]", x, y, mx, my, lmb, now,
                () -> { if (FatalClient.playerAura.enabled) FatalClient.playerAura.nextTheme(); else FatalClient.playerAura.enabled = true; },
                FatalClient.playerAura.enabled);
        y = btn(ctx, mc, "Tema §7[" + FatalClient.worldTheme.getThemeName() + "]", x, y, mx, my, lmb, now,
                () -> { if (FatalClient.worldTheme.enabled) FatalClient.worldTheme.nextTheme(); else FatalClient.worldTheme.enabled = true; },
                FatalClient.worldTheme.enabled);

        // Self Destruct
        ctx.fill(x - 1, y - 1, x + 105, y + 9, 0xAAFF0000);
        ctx.drawText(mc.textRenderer, "§l[SELF DESTRUCT]", x, y, 0xFFFF4444, false);
        if (lmb && mx >= x - 1 && mx <= x + 105 && my >= y - 1 && my <= y + 9) {
            SelfDestruct.execute();
            lastClick = now;
        }
    }

    private int btn(DrawContext ctx, MinecraftClient mc, String name,
                    int x, int y, double mx, double my, boolean lmb, long now,
                    Runnable action, boolean on) {
        ctx.drawText(mc.textRenderer, (on ? "§a[ON] " : "§c[OFF] ") + "§f" + name, x, y, 0xFFFFFFFF, false);
        if (lmb && mx >= x && mx <= x + 160 && my >= y && my <= y + 9) {
            action.run();
            lastClick = now;
        }
        return y + 10;
    }
}
