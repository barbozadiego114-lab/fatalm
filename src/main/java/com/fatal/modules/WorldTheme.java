package com.fatal.modules;

import net.minecraft.client.MinecraftClient;

public class WorldTheme {
    public boolean enabled = false;
    public int theme = 0;

    public static final String[] NAMES = {
        "Normal", "Sangue", "Oceano", "Floresta", "Inferno", "Galáxia"
    };

    // RGBA aplicado como overlay no HUD render
    public static final int[] COLORS = {
        0x00000000, // normal — sem filtro
        0x33FF0000, // sangue — vermelho
        0x330000FF, // oceano — azul
        0x3300FF44, // floresta — verde
        0x33FF6600, // inferno — laranja
        0x33AA00FF  // galáxia — roxo
    };

    public void nextTheme() {
        theme = (theme + 1) % NAMES.length;
    }

    public String getThemeName() {
        return NAMES[theme];
    }

    public int getColor() {
        return enabled ? COLORS[theme] : 0x00000000;
    }
}
