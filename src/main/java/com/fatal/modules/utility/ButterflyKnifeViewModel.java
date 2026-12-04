package com.fatal.modules.utility;
import com.fatal.module.Category;
import com.fatal.module.Module;
import net.minecraft.client.MinecraftClient;
public class ButterflyKnifeViewModel extends Module {
    public float angle = 0;
    public ButterflyKnifeViewModel() { super("Butterfly Knife", "Animação de faca borboleta no view model", Category.UTILITY); }
    @Override
    public void onTick(MinecraftClient mc) {
        angle = (angle + 3f) % 360f;
    }
}