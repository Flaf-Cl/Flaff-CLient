package com.flaffclient;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;

public abstract class Module {
    public final String name;
    public boolean enabled;

    protected Module(String name, boolean enabled) {
        this.name = name;
        this.enabled = enabled;
    }

    /** Runs every tick while enabled. */
    public void tick(MinecraftClient mc) {}

    /** One line of HUD text, or null for none. */
    public String text(MinecraftClient mc) { return null; }

    /** Extra custom HUD drawing. */
    public void renderExtra(DrawContext ctx, MinecraftClient mc) {}

    public void onDisable(MinecraftClient mc) {}

    public void toggle(MinecraftClient mc) {
        enabled = !enabled;
        if (!enabled) onDisable(mc);
    }
}
