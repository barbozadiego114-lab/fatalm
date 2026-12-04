package com.fatal.modules.visuals;
import com.fatal.module.Category;
import com.fatal.module.Module;
import com.fatal.module.ModuleManager;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
public class ArrayList extends Module {
    public ArrayList() { super("Array List", "Exibe lista de módulos ativos na tela", Category.VISUALS); }
    @Override public void onTick(MinecraftClient mc) {}
    @Override
    public void onRender(DrawContext ctx, float delta) {
        var mc = MinecraftClient.getInstance();
        if (mc == null || mc.textRenderer == null) return;
        int y = 2;
        for (var mod : ModuleManager.getAll()) {
            if (!mod.enabled || mod == this) continue;
            String text = "§c" + mod.name;
            int x = mc.getWindow().getScaledWidth() - mc.textRenderer.getWidth(mod.name) - 4;
            ctx.drawTextWithShadow(mc.textRenderer, text, x, y, 0xFFFFFFFF);
            y += mc.textRenderer.fontHeight + 1;
        }
    }
}