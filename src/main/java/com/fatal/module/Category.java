package com.fatal.module;

public enum Category {
    COMBAT("Combat", "§c⚔"),
    MOVEMENT("Movement", "§a➤"),
    VISUALS("Visuals", "§b◈"),
    MACROS("Macros", "§e⌛"),
    UTILITY("Utility", "§6⚙"),
    INTERNALS("Internals", "§d⚡"),
    DETECTED("Detected", "§4⚠"),
    EXPLOIT("Exploit", "§c✦"),
    DONUT("Donut", "§5●");

    public final String displayName;
    public final String icon;

    Category(String displayName, String icon) {
        this.displayName = displayName;
        this.icon = icon;
    }
}
