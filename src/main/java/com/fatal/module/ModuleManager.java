package com.fatal.module;

import net.minecraft.client.MinecraftClient;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class ModuleManager {
    private static final List<Module> modules = new ArrayList<>();

    public static void register(Module module) {
        modules.add(module);
    }

    public static List<Module> getAll() {
        return modules;
    }

    public static List<Module> getByCategory(Category category) {
        return modules.stream()
                .filter(m -> m.category == category)
                .collect(Collectors.toList());
    }

    public static void tickAll(MinecraftClient mc) {
        for (Module m : modules) {
            if (m.enabled) {
                try {
                    m.onTick(mc);
                } catch (Exception ignored) {}
            }
        }
    }

    public static Module getByName(String name) {
        return modules.stream()
                .filter(m -> m.name.equalsIgnoreCase(name))
                .findFirst().orElse(null);
    }

    public static int countEnabled(Category category) {
        return (int) modules.stream()
                .filter(m -> m.category == category && m.enabled)
                .count();
    }
}
