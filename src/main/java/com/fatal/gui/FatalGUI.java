package com.fatal.gui;

import com.fatal.module.Category;
import com.fatal.module.Module;
import com.fatal.module.ModuleManager;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.text.Text;

import java.util.List;

public class FatalGUI extends Screen {

    // === Layout constants ===
    private static final int PANEL_W      = 460;
    private static final int PANEL_H      = 310;
    private static final int SIDEBAR_W    = 115;
    private static final int HEADER_H     = 28;
    private static final int ROW_H        = 42;
    private static final int TOGGLE_R     = 7;   // toggle radius

    // === Colors ===
    private static final int C_BG         = 0xEE0D0000;   // painel principal: vermelho bem escuro
    private static final int C_SIDEBAR    = 0xEE060000;   // sidebar: quase preto-vermelho
    private static final int C_HEADER     = 0xFF1A0000;   // header strip
    private static final int C_SEL_CAT    = 0xCC3A0000;   // categoria selecionada
    private static final int C_ROW_EVEN   = 0x661A0000;   // linha par
    private static final int C_ROW_ODD    = 0x33000000;   // linha ímpar
    private static final int C_ROW_HOVER  = 0x992E0000;   // hover da linha
    private static final int C_BORDER     = 0xFF880000;   // borda
    private static final int C_ACCENT     = 0xFFFF2222;   // vermelho destaque (enabled toggle)
    private static final int C_TOGGLE_OFF = 0xFF444444;   // toggle desligado
    private static final int C_WHITE      = 0xFFFFFFFF;
    private static final int C_GRAY       = 0xFFAAAAAA;
    private static final int C_DARK_GRAY  = 0xFF666666;
    private static final int C_BADGE_BG   = 0xFF660000;   // badge de módulos ativos

    // === State ===
    private int panelX, panelY;
    private Category selectedCategory = Category.COMBAT;
    private int scrollOffset = 0;

    // Drag state
    private boolean dragging = false;
    private double dragDX, dragDY;

    // Hover tracking
    private int hoverModuleIndex = -1;

    public FatalGUI() {
        super(Text.literal("FATAL CLIENTE"));
    }

    @Override
    protected void init() {
        panelX = (width  - PANEL_W) / 2;
        panelY = (height - PANEL_H) / 2;
    }

    @Override
    public boolean shouldPause() {
        return false;
    }

    // ─────────────────────────────────────────────────────────────────────────
    //  RENDER
    // ─────────────────────────────────────────────────────────────────────────
    @Override
    public void render(DrawContext ctx, int mouseX, int mouseY, float delta) {
        // translucent background
        ctx.fill(0, 0, width, height, 0x60000000);

        int px = panelX, py = panelY;
        int pw = PANEL_W,  ph = PANEL_H;

        // ── outer border (1px) ────────────────────────────────────────────
        ctx.fill(px - 1, py - 1, px + pw + 1, py + ph + 1, C_BORDER);

        // ── main panel bg ─────────────────────────────────────────────────
        ctx.fill(px, py, px + pw, py + ph, C_BG);

        // ── header ───────────────────────────────────────────────────────
        ctx.fill(px, py, px + pw, py + HEADER_H, C_HEADER);
        // accent line under header
        ctx.fill(px, py + HEADER_H - 1, px + pw, py + HEADER_H, C_ACCENT);

        // header text: "FATAL CLIENTE"
        int titleX = px + SIDEBAR_W + (pw - SIDEBAR_W) / 2;
        int titleY = py + HEADER_H / 2 - textRenderer.fontHeight / 2;
        drawCenteredText(ctx, "§cFATAL §fCLIENTE", titleX, titleY);

        // category name right of title
        String catLabel = "§7" + selectedCategory.displayName.toUpperCase();
        int catLabelX = px + pw - textRenderer.getWidth(net.minecraft.text.Text.literal(selectedCategory.displayName.toUpperCase())) - 8;
        ctx.drawTextWithShadow(textRenderer, selectedCategory.displayName.toUpperCase(), catLabelX, titleY, 0xFF880000);

        // ── sidebar ───────────────────────────────────────────────────────
        ctx.fill(px, py + HEADER_H, px + SIDEBAR_W, py + ph, C_SIDEBAR);
        // sidebar right border
        ctx.fill(px + SIDEBAR_W, py + HEADER_H, px + SIDEBAR_W + 1, py + ph, C_BORDER);

        // "BoyzMacros" equivalent top tag
        ctx.drawTextWithShadow(textRenderer, "§4FATAL §7v2.0", px + 6, py + HEADER_H + 5, C_WHITE);
        ctx.fill(px, py + HEADER_H + 16, px + SIDEBAR_W, py + HEADER_H + 17, 0xFF330000);

        int catY = py + HEADER_H + 20;
        for (Category cat : Category.values()) {
            boolean selected = cat == selectedCategory;
            int enabledCount = ModuleManager.countEnabled(cat);

            // row bg
            int rowBg = selected ? C_SEL_CAT : C_SIDEBAR;
            ctx.fill(px, catY, px + SIDEBAR_W, catY + 20, rowBg);

            if (selected) {
                // left accent bar
                ctx.fill(px, catY, px + 2, catY + 20, C_ACCENT);
            }

            // category name
            String catText = (selected ? "§f" : "§7") + cat.displayName;
            ctx.drawTextWithShadow(textRenderer, catText, px + 7, catY + 5, C_WHITE);

            // badge (count of enabled modules in category)
            if (enabledCount > 0) {
                String badge = String.valueOf(enabledCount);
                int bw = textRenderer.getWidth(badge) + 4;
                int bx = px + SIDEBAR_W - bw - 4;
                ctx.fill(bx, catY + 4, bx + bw, catY + 15, C_BADGE_BG);
                ctx.drawTextWithShadow(textRenderer, "§c" + badge, bx + 2, catY + 5, C_WHITE);
            }

            catY += 20;
        }

        // ── module list ───────────────────────────────────────────────────
        List<Module> modules = ModuleManager.getByCategory(selectedCategory);
        int contentX = px + SIDEBAR_W + 1;
        int contentY = py + HEADER_H;
        int contentW = pw - SIDEBAR_W - 1;
        int contentH = ph - HEADER_H;

        // Determine hover module from mouse
        hoverModuleIndex = -1;
        if (mouseX >= contentX && mouseX < contentX + contentW) {
            int relY = mouseY - contentY + scrollOffset;
            if (relY >= 0) {
                int idx = relY / ROW_H;
                if (idx < modules.size()) hoverModuleIndex = idx;
            }
        }

        // scissor-like clipping via checking bounds per row
        int visibleRows = contentH / ROW_H;
        int maxScroll   = Math.max(0, modules.size() * ROW_H - contentH);
        scrollOffset    = Math.min(scrollOffset, maxScroll);

        for (int i = 0; i < modules.size(); i++) {
            Module mod = modules.get(i);
            int ry = contentY + i * ROW_H - scrollOffset;

            // skip if out of panel bounds
            if (ry + ROW_H <= contentY || ry >= contentY + contentH) continue;

            // row bg
            boolean hover = (i == hoverModuleIndex);
            int rowBg = hover ? C_ROW_HOVER : (i % 2 == 0 ? C_ROW_EVEN : C_ROW_ODD);
            ctx.fill(contentX, ry, contentX + contentW, ry + ROW_H, rowBg);

            // bottom separator
            ctx.fill(contentX, ry + ROW_H - 1, contentX + contentW, ry + ROW_H, 0x33880000);

            // module name
            ctx.drawTextWithShadow(textRenderer, "§f" + mod.name, contentX + 10, ry + 8, C_WHITE);

            // description
            String desc = mod.description;
            if (textRenderer.getWidth(desc) > contentW - 60) {
                desc = textRenderer.trimToWidth(desc, contentW - 65) + "...";
            }
            ctx.drawTextWithShadow(textRenderer, "§7" + desc, contentX + 10, ry + 20, C_GRAY);

            // toggle button
            int tx = contentX + contentW - 22;
            int ty = ry + ROW_H / 2;
            drawToggle(ctx, tx, ty, mod.enabled);
        }

        // scrollbar (if needed)
        if (maxScroll > 0) {
            int sbH = (int)((float)contentH / (modules.size() * ROW_H) * contentH);
            int sbY = contentY + (int)((float)scrollOffset / maxScroll * (contentH - sbH));
            ctx.fill(px + pw - 3, sbY, px + pw - 1, sbY + sbH, C_ACCENT);
        }

        // ── empty state ───────────────────────────────────────────────────
        if (modules.isEmpty()) {
            String msg = "Nenhum módulo aqui";
            int mx2 = contentX + (contentW - textRenderer.getWidth(msg)) / 2;
            int my2 = contentY + contentH / 2;
            ctx.drawTextWithShadow(textRenderer, "§7" + msg, mx2, my2, C_GRAY);
        }

        super.render(ctx, mouseX, mouseY, delta);
    }

    // ─────────────────────────────────────────────────────────────────────────
    //  TOGGLE DRAW
    // ─────────────────────────────────────────────────────────────────────────
    private void drawToggle(DrawContext ctx, int cx, int cy, boolean enabled) {
        int trackW = 20, trackH = 10;
        int tx = cx - trackW / 2;
        int ty = cy - trackH / 2;

        // track
        int trackColor = enabled ? 0x88FF0000 : 0x88444444;
        fillRounded(ctx, tx, ty, tx + trackW, ty + trackH, trackColor);

        // knob
        int knobX = enabled ? tx + trackW - trackH : tx;
        int knobColor = enabled ? C_ACCENT : C_TOGGLE_OFF;
        fillRounded(ctx, knobX, ty - 1, knobX + trackH + 2, ty + trackH + 1, knobColor);
    }

    // Simple filled rect (Minecraft doesn't have rounded rect natively, we fake it)
    private void fillRounded(DrawContext ctx, int x1, int y1, int x2, int y2, int color) {
        ctx.fill(x1 + 1, y1, x2 - 1, y2, color);
        ctx.fill(x1, y1 + 1, x2, y2 - 1, color);
    }

    private void drawCenteredText(DrawContext ctx, String text, int cx, int y) {
        // strip formatting for width calc
        String plain = text.replaceAll("§.", "");
        int x = cx - textRenderer.getWidth(plain) / 2;
        ctx.drawTextWithShadow(textRenderer, text, x, y, C_WHITE);
    }

    // ─────────────────────────────────────────────────────────────────────────
    //  INPUT
    // ─────────────────────────────────────────────────────────────────────────
    @Override
    public boolean mouseClicked(double mouseX, double mouseY, int button) {
        int px = panelX, py = panelY;

        // header drag start
        if (mouseX >= px && mouseX < px + PANEL_W && mouseY >= py && mouseY < py + HEADER_H) {
            dragging = true;
            dragDX = mouseX - px;
            dragDY = mouseY - py;
            return true;
        }

        // sidebar category click
        int catY = py + HEADER_H + 20;
        for (Category cat : Category.values()) {
            if (mouseX >= px && mouseX < px + SIDEBAR_W && mouseY >= catY && mouseY < catY + 20) {
                if (selectedCategory != cat) {
                    selectedCategory = cat;
                    scrollOffset = 0;
                }
                return true;
            }
            catY += 20;
        }

        // module toggle click
        int contentX = px + SIDEBAR_W + 1;
        int contentY = py + HEADER_H;
        int contentW = PANEL_W - SIDEBAR_W - 1;
        int contentH = PANEL_H - HEADER_H;

        if (mouseX >= contentX && mouseX < contentX + contentW &&
            mouseY >= contentY && mouseY < contentY + contentH) {
            List<Module> modules = ModuleManager.getByCategory(selectedCategory);
            int relY = (int)(mouseY - contentY) + scrollOffset;
            int idx  = relY / ROW_H;
            if (idx >= 0 && idx < modules.size()) {
                // check toggle area
                int tx = contentX + contentW - 22;
                if (mouseX >= tx - 12 && mouseX <= tx + 12) {
                    modules.get(idx).toggle();
                } else {
                    modules.get(idx).toggle(); // click anywhere on row
                }
                return true;
            }
        }

        return super.mouseClicked(mouseX, mouseY, button);
    }

    @Override
    public boolean mouseDragged(double mouseX, double mouseY, int button, double deltaX, double deltaY) {
        if (dragging) {
            panelX = (int)(mouseX - dragDX);
            panelY = (int)(mouseY - dragDY);
            // clamp to screen
            panelX = Math.max(0, Math.min(width  - PANEL_W, panelX));
            panelY = Math.max(0, Math.min(height - PANEL_H, panelY));
            return true;
        }
        return super.mouseDragged(mouseX, mouseY, button, deltaX, deltaY);
    }

    @Override
    public boolean mouseReleased(double mouseX, double mouseY, int button) {
        dragging = false;
        return super.mouseReleased(mouseX, mouseY, button);
    }

    @Override
    public boolean mouseScrolled(double mouseX, double mouseY, double horizontalAmount, double verticalAmount) {
        int contentX = panelX + SIDEBAR_W + 1;
        int contentY = panelY + HEADER_H;
        int contentW = PANEL_W - SIDEBAR_W - 1;
        int contentH = PANEL_H - HEADER_H;

        if (mouseX >= contentX && mouseX < contentX + contentW &&
            mouseY >= contentY && mouseY < contentY + contentH) {
            List<Module> modules = ModuleManager.getByCategory(selectedCategory);
            int maxScroll = Math.max(0, modules.size() * ROW_H - contentH);
            scrollOffset = Math.max(0, Math.min(maxScroll, scrollOffset - (int)(verticalAmount * 15)));
            return true;
        }
        return super.mouseScrolled(mouseX, mouseY, horizontalAmount, verticalAmount);
    }

    @Override
    public boolean keyPressed(int keyCode, int scanCode, int modifiers) {
        // ESC closes
        if (keyCode == 256) {
            assert this.client != null;
            this.client.setScreen(null);
            return true;
        }
        return super.keyPressed(keyCode, scanCode, modifiers);
    }
}
