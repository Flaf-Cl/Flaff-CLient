package com.flaffclient;

import net.minecraft.client.MinecraftClient;

import java.util.ArrayList;
import java.util.List;

public class ModuleManager {
    public static final List<Module> MODULES = new ArrayList<>();

    public static void init() {
        MODULES.add(new Modules.Fps());
        MODULES.add(new Modules.Ping());
        MODULES.add(new Modules.Coords());
        MODULES.add(new Modules.Cps());
        MODULES.add(new Modules.Armor());
        MODULES.add(new Modules.Fullbright());
        MODULES.add(new Modules.Sprint());
    }

    public static void tick(MinecraftClient mc) {
        for (Module m : MODULES) {
            if (m.enabled) m.tick(mc);
        }
    }
}
