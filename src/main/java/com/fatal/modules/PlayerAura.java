package com.fatal.modules;

import net.minecraft.client.MinecraftClient;

public class PlayerAura {
    public boolean enabled = false;
    public int colorTheme = 0;
    public static final String[] NAMES = {"Roxo","Vermelho","Azul","Verde","Dourado"};

    public void tick(MinecraftClient mc) {}

    public String getThemeName() { return NAMES[colorTheme]; }
    public void nextTheme() { colorTheme = (colorTheme + 1) % NAMES.length; }
}
