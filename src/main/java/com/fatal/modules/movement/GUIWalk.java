package com.fatal.modules.movement;
import com.fatal.module.Category;
import com.fatal.module.Module;
import net.minecraft.client.MinecraftClient;
public class GUIWalk extends Module {
    public GUIWalk() { super("GUI Walk", "Permite mover enquanto um menu está aberto", Category.MOVEMENT); }
    @Override
    public void onTick(MinecraftClient mc) {
        // handled via mixin in production; stub here
    }
}