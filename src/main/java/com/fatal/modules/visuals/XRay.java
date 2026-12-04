package com.fatal.modules.visuals;
import com.fatal.module.Category;
import com.fatal.module.Module;
import net.minecraft.client.MinecraftClient;
public class XRay extends Module {
    public boolean isActive = false;
    public XRay() { super("XRay", "Revela minérios e baús através dos blocos", Category.VISUALS); }
    @Override
    public void onEnable()  { isActive = true;  }
    @Override
    public void onDisable() { isActive = false; }
    @Override public void onTick(MinecraftClient mc) {}
}