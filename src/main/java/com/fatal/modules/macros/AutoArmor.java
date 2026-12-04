package com.fatal.modules.macros;
import com.fatal.module.Category;
import com.fatal.module.Module;
import net.minecraft.client.MinecraftClient;
public class AutoArmor extends Module {
    public AutoArmor() { super("AutoArmor", "Equipa armadura automaticamente do inventário", Category.MACROS); }
    @Override public void onTick(MinecraftClient mc) {}
}