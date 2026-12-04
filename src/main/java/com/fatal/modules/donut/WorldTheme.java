package com.fatal.modules.donut;
import com.fatal.module.Category;
import com.fatal.module.Module;
import net.minecraft.client.MinecraftClient;
public class WorldTheme extends Module {
    public int theme = 0;
    public static final String[] NAMES  = {"Normal","Sangue","Oceano","Floresta","Inferno","Galáxia"};
    public static final int[]    COLORS = {0xFFFFFF, 0xFF2222, 0x2222FF, 0x22FF22, 0xFF6600, 0xAA22FF};
    public WorldTheme() { super("WorldTheme", "Muda o tema visual do mundo (céu, névoa, cor)", Category.DONUT); }
    @Override
    public void onTick(MinecraftClient mc) {}
    public void nextTheme() { theme = (theme + 1) % NAMES.length; }
    public String getThemeName() { return NAMES[theme]; }
    public int getColor() { return COLORS[theme]; }
}