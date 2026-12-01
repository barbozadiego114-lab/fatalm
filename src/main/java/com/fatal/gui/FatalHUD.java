package com.fatal.gui;

import com.fatal.FatalClient;
import com.fatal.modules.SelfDestruct;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import org.lwjgl.glfw.GLFW;

public class FatalHUD {
    private static final int MENU_KEY  = GLFW.GLFW_KEY_RIGHT_SHIFT;
    private static final int PANIC_KEY = GLFW.GLFW_KEY_DELETE;
    private long lastToggle = 0;
    private long lastClick  = 0;
    private long lastPanic  = 0;
    private int selectedCat = 0;
    private final String[] CATS = {"Combat","Movement","Player","Render","World"};

    private double[] mousePos(MinecraftClient mc) {
        double[] cx = new double[1], cy = new double[1];
        GLFW.glfwGetCursorPos(mc.getWindow().getHandle(), cx, cy);
        int fw = mc.getWindow().getFramebufferWidth();
        int fh = mc.getWindow().getFramebufferHeight();
        int sw = mc.getWindow().getScaledWidth();
        int sh = mc.getWindow().getScaledHeight();
        double sx = fw > 0 ? (cx[0] / fw) * sw : cx[0];
        double sy = fh > 0 ? (cy[0] / fh) * sh : cy[0];
        return new double[]{ sx, sy };
    }

    public void render(DrawContext ctx) {
        MinecraftClient mc = MinecraftClient.getInstance();
        if (mc.player == null) return;
        long now = System.currentTimeMillis();
        long h   = mc.getWindow().getHandle();

        if (GLFW.glfwGetKey(h, PANIC_KEY) == GLFW.GLFW_PRESS && now - lastPanic > 500) {
            lastPanic = now; SelfDestruct.execute(); return;
        }
        if (GLFW.glfwGetKey(h, MENU_KEY) == GLFW.GLFW_PRESS && now - lastToggle > 300) {
            lastToggle = now; FatalClient.guiVisible = !FatalClient.guiVisible;
        }
        if (!FatalClient.guiVisible) return;

        int themeColor = FatalClient.worldTheme.getColor();
        if (themeColor != 0)
            ctx.fill(0, 0, mc.getWindow().getScaledWidth(), mc.getWindow().getScaledHeight(), themeColor);

        double[] mp = mousePos(mc);
        double mx = mp[0], my = mp[1];
        boolean lmb = GLFW.glfwGetMouseButton(h, GLFW.GLFW_MOUSE_BUTTON_LEFT) == GLFW.GLFW_PRESS
                && now - lastClick > 200;

        int px = 4, py = 4, catW = 44, panelW = 220;

        ctx.fill(px, py, px + panelW, py + 13, 0xFF1a1a2e);
        ctx.drawText(mc.textRenderer, "§c§lFATAL §7Client  §8[Del=panic]", px + 3, py + 3, 0xFFFFFFFF, false);
        py += 14;

        int cx2 = px;
        for (int i = 0; i < CATS.length; i++) {
            int cc = i == selectedCat ? 0xFFc0392b : 0xFF2c2c3e;
            ctx.fill(cx2, py, cx2 + catW - 1, py + 12, cc);
            ctx.drawText(mc.textRenderer, CATS[i], cx2 + 2, py + 2, 0xFFFFFFFF, false);
            if (lmb && mx >= cx2 && mx < cx2 + catW && my >= py && my < py + 12) {
                selectedCat = i; lastClick = now;
            }
            cx2 += catW;
        }
        py += 13;

        ctx.fill(px, py, px + panelW, py + 200, 0xCC0d0d1a);

        switch (selectedCat) {
            case 0 -> {
                py = mod(ctx,mc,"Kill Aura",    px,py,mx,my,lmb,now,()->FatalClient.killAura.enabled^=true,   FatalClient.killAura.enabled);
                py = mod(ctx,mc,"Aimbot",       px,py,mx,my,lmb,now,()->FatalClient.aimbot.enabled^=true,     FatalClient.aimbot.enabled);
                py = mod(ctx,mc,"Auto Mace",    px,py,mx,my,lmb,now,()->FatalClient.autoMace.enabled^=true,   FatalClient.autoMace.enabled);
                py = mod(ctx,mc,"Anti KB",      px,py,mx,my,lmb,now,()->FatalClient.antiKB.enabled^=true,     FatalClient.antiKB.enabled);
                py = mod(ctx,mc,"Criticals",    px,py,mx,my,lmb,now,()->FatalClient.criticals.enabled^=true,  FatalClient.criticals.enabled);
                py = mod(ctx,mc,"Auto Armor",   px,py,mx,my,lmb,now,()->FatalClient.autoArmor.enabled^=true,  FatalClient.autoArmor.enabled);
            }
            case 1 -> {
                py = mod(ctx,mc,"Fly",          px,py,mx,my,lmb,now,()->FatalClient.fly.enabled^=true,        FatalClient.fly.enabled);
                py = mod(ctx,mc,"Boat Fly",     px,py,mx,my,lmb,now,()->FatalClient.boatFly.enabled^=true,    FatalClient.boatFly.enabled);
                py = mod(ctx,mc,"No Fall",      px,py,mx,my,lmb,now,()->FatalClient.noFall.enabled^=true,     FatalClient.noFall.enabled);
                py = mod(ctx,mc,"Sprint",       px,py,mx,my,lmb,now,()->FatalClient.sprint.enabled^=true,     FatalClient.sprint.enabled);
                py = mod(ctx,mc,"Spider",       px,py,mx,my,lmb,now,()->FatalClient.spider.enabled^=true,     FatalClient.spider.enabled);
            }
            case 2 -> {
                py = mod(ctx,mc,"FreeCam",      px,py,mx,my,lmb,now,()->FatalClient.freeCam.enabled^=true,    FatalClient.freeCam.enabled);
                py = mod(ctx,mc,"Asas Visuais", px,py,mx,my,lmb,now,()->FatalClient.wings.enabled^=true,     FatalClient.wings.enabled);
                py = mod(ctx,mc,"Aura §7["+FatalClient.playerAura.getThemeName()+"]",px,py,mx,my,lmb,now,
                        ()->{if(FatalClient.playerAura.enabled)FatalClient.playerAura.nextTheme();else FatalClient.playerAura.enabled=true;},
                        FatalClient.playerAura.enabled);
                py = mod(ctx,mc,"Auto Totem",   px,py,mx,my,lmb,now,()->FatalClient.autoTotem.enabled^=true, FatalClient.autoTotem.enabled);
            }
            case 3 -> {
                py = mod(ctx,mc,"Chest ESP",    px,py,mx,my,lmb,now,()->FatalClient.chestESP.enabled^=true,   FatalClient.chestESP.enabled);
                py = mod(ctx,mc,"Nametags",     px,py,mx,my,lmb,now,()->FatalClient.nametags.enabled^=true,   FatalClient.nametags.enabled);
                py = mod(ctx,mc,"Tema §7["+FatalClient.worldTheme.getThemeName()+"]",px,py,mx,my,lmb,now,
                        ()->{if(FatalClient.worldTheme.enabled)FatalClient.worldTheme.nextTheme();else FatalClient.worldTheme.enabled=true;},
                        FatalClient.worldTheme.enabled);
            }
            case 4 -> {
                py = mod(ctx,mc,"XRay",         px,py,mx,my,lmb,now,()->FatalClient.xray.enabled^=true,       FatalClient.xray.enabled);
                py = mod(ctx,mc,"Auto Farm",    px,py,mx,my,lmb,now,()->FatalClient.autoFarm.enabled^=true,   FatalClient.autoFarm.enabled);
                py = mod(ctx,mc,"Chest Stealer",px,py,mx,my,lmb,now,()->FatalClient.chestStealer.enabled^=true,FatalClient.chestStealer.enabled);
            }
        }
    }

    private int mod(DrawContext ctx, MinecraftClient mc, String name,
                    int x, int y, double mx, double my, boolean lmb, long now,
                    Runnable action, boolean on) {
        ctx.fill(x, y, x+218, y+10, on ? 0xCC1a3a1a : 0xCC1a1a2e);
        ctx.drawText(mc.textRenderer, "§f" + name, x+4, y+1, 0xFFCCCCCC, false);
        ctx.drawText(mc.textRenderer, on ? "§a●" : "§c●", x+205, y+1, 0xFFFFFFFF, false);
        if (lmb && mx >= x && mx <= x+218 && my >= y && my <= y+10) {
            action.run(); lastClick = now;
        }
        return y + 11;
    }
}
