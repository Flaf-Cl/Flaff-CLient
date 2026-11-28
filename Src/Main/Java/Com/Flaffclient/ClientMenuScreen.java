package com.flaffclient;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.text.Text;

public class ClientMenuScreen extends Screen {
    public ClientMenuScreen() {
        super(Text.literal("Flaff Client"));
    }

    private static Text label(Module m) {
        return Text.literal(m.name + ": " + (m.enabled ? "ACIK" : "KAPALI"));
    }

    @Override
    protected void init() {
        int w = 150, h = 28, gap = 6;
        int startX = this.width / 2 - w - gap / 2;
        int startY = 40;
        int i = 0;
        for (Module m : ModuleManager.MODULES) {
            int col = i % 2, row = i / 2;
            int x = startX + col * (w + gap);
            int y = startY + row * (h + gap);
            ButtonWidget[] ref = new ButtonWidget[1];
            ref[0] = ButtonWidget.builder(label(m), b -> {
                m.toggle(MinecraftClient.getInstance());
                b.setMessage(label(m));
            }).dimensions(x, y, w, h).build();
            this.addDrawableChild(ref[0]);
            i++;
        }
        int rows = (ModuleManager.MODULES.size() + 1) / 2;
        this.addDrawableChild(ButtonWidget.builder(Text.literal("Kapat"), b -> this.close())
                .dimensions(this.width / 2 - 60, startY + rows * (h + gap) + 6, 120, h).build());
    }

    @Override
    public void render(DrawContext ctx, int mouseX, int mouseY, float delta) {
        this.renderBackground(ctx);
        super.render(ctx, mouseX, mouseY, delta);
        ctx.drawCenteredTextWithShadow(this.textRenderer, this.title, this.width / 2, 15, 0xFFFFFF);
    }
}
