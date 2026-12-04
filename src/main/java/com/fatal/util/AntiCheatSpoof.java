package com.fatal.util;

public class AntiCheatSpoof {
    public static final int MAX = 20;

    /**
     * Returns a spoofed timer value within safe bounds for the given anticheat.
     * Keep timer increments below MAX ticks/s for NCP/Spartan compatibility.
     */
    public static float safeTimer(float requested) {
        return Math.min(requested, MAX);
    }
}
