package com.flaffclient;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;

public class Hud {
    public static void render(DrawContext ctx) {
        MinecraftClient mc = MinecraftClient.getInstance();
        if (mc.player == null || mc.options.hudHidden) return;
        int y = 4;
        for (Module m : ModuleManager.MODULES) {
            if (!m.enabled) continue;
            String t = m.text(mc);
            if (t != null) {
                ctx.drawText(mc.textRenderer, t, 4, y, 0xFFFFFF, true);
                y += 11;
            }
            m.renderExtra(ctx, mc);
        }
    }
}
