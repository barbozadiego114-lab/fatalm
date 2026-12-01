package com.fatal.gui;

import com.fatal.FatalClient;
import com.fatal.modules.SelfDestruct;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import org.lwjgl.glfw.GLFW;

public class FatalHUD {
    // SHIFT DIREITO abre/fecha
    private static final int MENU_KEY = GLFW.GLFW_KEY_RIGHT_SHIFT;
    // tecla de pânico — DELETE destrói tudo
    private static final int PANIC_KEY = GLFW.GLFW_KEY_DELETE;

    private long lastToggle = 0;
    private long lastClick = 0;
    private long lastPanic = 0;

    public void render(DrawContext ctx) {
        MinecraftClient mc = MinecraftClient.getInstance();
        if (mc.player == null) return;

        long now = System.currentTimeMillis();
        long handle = mc.getWindow().getHandle();

        // panic key — DELETE destrói silenciosamente
        if (GLFW.glfwGetKey(handle, PANIC_KEY) == GLFW.GLFW_PRESS
                && now - lastPanic > 500) {
            lastPanic = now;
            SelfDestruct.execute();
            return;
        }

        // toggle menu com SHIFT DIREITO
        if (GLFW.glfwGetKey(handle, MENU_KEY) == GLFW.GLFW_PRESS
                && now - lastToggle > 300) {
            lastToggle = now;
            FatalClient.guiVisible = !FatalClient.guiVisible;
        }

        if (!FatalClient.guiVisible) return;

        // overlay de tema
        int themeColor = FatalClient.worldTheme.getColor();
        if (themeColor != 0) {
            ctx.fill(0, 0,
                mc.getWindow().getScaledWidth(),
                mc.getWindow().getScaledHeight(),
                themeColor);
        }

        int x = 4, y = 4;
        ctx.fill(x - 2, y - 2, x + 175, y + 165, 0xAA000000);
        ctx.drawText(mc.textRenderer,
            "§c§lFATAL §7— §fShift D: menu §4Del: destruir",
            x, y, 0xFFFFFFFF, false);
        y += 12;

        double mx = mc.mouse.getX() / mc.getWindow().getScaleFactor();
        double my = mc.mouse.getY() / mc.getWindow().getScaleFactor();
        boolean lmb = GLFW.glfwGetMouseButton(handle, GLFW.GLFW_MOUSE_BUTTON_LEFT)
                == GLFW.GLFW_PRESS && now - lastClick > 200;

        y = btn(ctx, mc, "Kill Aura",  x, y, mx, my, lmb, now, () -> FatalClient.killAura.enabled  ^= true, FatalClient.killAura.enabled);
        y = btn(ctx, mc, "Aimbot",     x, y, mx, my, lmb, now, () -> FatalClient.aimbot.enabled    ^= true, FatalClient.aimbot.enabled);
        y = btn(ctx, mc, "Fly",        x, y, mx, my, lmb, now, () -> FatalClient.fly.enabled       ^= true, FatalClient.fly.enabled);
        y = btn(ctx, mc, "Boat Fly",   x, y, mx, my, lmb, now, () -> FatalClient.boatFly.enabled   ^= true, FatalClient.boatFly.enabled);
        y = btn(ctx, mc, "Auto Mace",  x, y, mx, my, lmb, now, () -> FatalClient.autoMace.enabled  ^= true, FatalClient.autoMace.enabled);
        y = btn(ctx, mc, "FreeCam",    x, y, mx, my, lmb, now, () -> FatalClient.freeCam.enabled   ^= true, FatalClient.freeCam.enabled);
        y = btn(ctx, mc, "XRay",       x, y, mx, my, lmb, now, () -> FatalClient.xray.enabled      ^= true, FatalClient.xray.enabled);
        y = btn(ctx, mc, "Asas",       x, y, mx, my, lmb, now, () -> FatalClient.wings.enabled     ^= true, FatalClient.wings.enabled);
        y = btn(ctx, mc, "Aura §7[" + FatalClient.playerAura.getThemeName() + "]",
                x, y, mx, my, lmb, now,
                () -> { if (FatalClient.playerAura.enabled) FatalClient.playerAura.nextTheme();
                        else FatalClient.playerAura.enabled = true; },
                FatalClient.playerAura.enabled);
        y = btn(ctx, mc, "Tema §7[" + FatalClient.worldTheme.getThemeName() + "]",
                x, y, mx, my, lmb, now,
                () -> { if (FatalClient.worldTheme.enabled) FatalClient.worldTheme.nextTheme();
                        else FatalClient.worldTheme.enabled = true; },
                FatalClient.worldTheme.enabled);

        ctx.drawText(mc.textRenderer, "§8[DEL] §cSelf Destruct", x, y, 0xFFAAAAAA, false);
    }

    private int btn(DrawContext ctx, MinecraftClient mc, String name,
                    int x, int y, double mx, double my, boolean lmb, long now,
                    Runnable action, boolean on) {
        ctx.drawText(mc.textRenderer,
            (on ? "§a[ON] " : "§c[OFF] ") + "§f" + name,
            x, y, 0xFFFFFFFF, false);
        if (lmb && mx >= x && mx <= x + 170 && my >= y && my <= y + 9) {
            action.run();
            lastClick = now;
        }
        return y + 10;
    }
}
