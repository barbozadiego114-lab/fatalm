package com.fatal.modules.macros;
import com.fatal.module.Category;
import com.fatal.module.Module;
import net.minecraft.client.MinecraftClient;
public class AutoFarm extends Module {
    public AutoFarm() { super("AutoFarm", "Farma plantações automaticamente", Category.MACROS); }
    @Override public void onTick(MinecraftClient mc) {}
}