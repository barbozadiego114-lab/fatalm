package com.fatal.modules.internals;
import com.fatal.module.Category;
import com.fatal.module.Module;
import com.fatal.module.ModuleManager;
import net.minecraft.client.MinecraftClient;
public class SelfDestruct extends Module {
    public SelfDestruct() { super("SelfDestruct", "Desativa todos os módulos de uma vez (panic button)", Category.INTERNALS); }
    @Override
    public void onEnable() {
        for (var mod : ModuleManager.getAll()) {
            if (mod != this && mod.enabled) {
                mod.toggle();
            }
        }
        this.enabled = false;
    }
    @Override public void onTick(MinecraftClient mc) {}
}