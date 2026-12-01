package com.fatal.modules;

public class WorldTheme {
    public boolean enabled = false;
    public int theme = 0;

    public static final String[] NAMES = {"Normal","Sangue","Oceano","Floresta","Inferno","Galáxia"};
    public static final int[] COLORS = {
        0x00000000,
        0x33FF0000,
        0x330000FF,
        0x3300FF44,
        0x33FF6600,
        0x33AA00FF
    };

    public void nextTheme() { theme = (theme + 1) % NAMES.length; }
    public String getThemeName() { return NAMES[theme]; }
    public int getColor() { return enabled ? COLORS[theme] : 0x00000000; }
}
