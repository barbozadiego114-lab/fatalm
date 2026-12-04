package com.fatal.modules.visuals;
import com.fatal.module.Category;
import com.fatal.module.Module;
import net.minecraft.client.MinecraftClient;
public class ChestESP extends Module {
    public ChestESP() { super("ChestESP", "Destaca baús através das paredes", Category.VISUALS); }
    @Override public void onTick(MinecraftClient mc) {}
}