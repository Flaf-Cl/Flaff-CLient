package com.flaffclient;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.network.PlayerListEntry;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.item.ItemStack;
import net.minecraft.util.math.BlockPos;
import org.lwjgl.glfw.GLFW;

import java.util.ArrayDeque;
import java.util.Deque;

public class Modules {

    public static class Fps extends Module {
        public Fps() { super("FPS", true); }
        @Override public String text(MinecraftClient mc) { return "FPS: " + mc.getCurrentFps(); }
    }

    public static class Ping extends Module {
        public Ping() { super("Ping", true); }
        @Override public String text(MinecraftClient mc) {
            if (mc.getNetworkHandler() == null || mc.player == null) return "Ping: -";
            PlayerListEntry e = mc.getNetworkHandler().getPlayerListEntry(mc.player.getUuid());
            return "Ping: " + (e != null ? e.getLatency() + " ms" : "-");
        }
    }

    public static class Coords extends Module {
        public Coords() { super("Koordinat", true); }
        @Override public String text(MinecraftClient mc) {
            BlockPos p = mc.player.getBlockPos();
            return "XYZ: " + p.getX() + " / " + p.getY() + " / " + p.getZ();
        }
    }

    public static class Cps extends Module {
        private final Deque<Long> clicks = new ArrayDeque<>();
        private boolean prev = false;
        public Cps() { super("CPS", true); }
        @Override public void tick(MinecraftClient mc) {
            boolean down = GLFW.glfwGetMouseButton(mc.getWindow().getHandle(), GLFW.GLFW_MOUSE_BUTTON_LEFT) == GLFW.GLFW_PRESS;
            long now = System.currentTimeMillis();
            if (down && !prev) clicks.addLast(now);
            prev = down;
            while (!clicks.isEmpty() && now - clicks.peekFirst() > 1000) clicks.pollFirst();
        }
        @Override public String text(MinecraftClient mc) { return "CPS: " + clicks.size(); }
    }

    public static class Armor extends Module {
        public Armor() { super("Zirh HUD", true); }
        @Override public void renderExtra(DrawContext ctx, MinecraftClient mc) {
            if (mc.player == null) return;
            int x = ctx.getScaledWindowWidth() - 22;
            int y = ctx.getScaledWindowHeight() / 2 - 40;
            for (int i = 3; i >= 0; i--) {
                ItemStack s = mc.player.getInventory().armor.get(i);
                if (!s.isEmpty()) {
                    ctx.drawItem(s, x, y);
                    ctx.drawItemInSlot(mc.textRenderer, s, x, y);
                }
                y += 20;
            }
        }
    }

    public static class Fullbright extends Module {
        public Fullbright() { super("Full Parlaklik", false); }
        @Override public void tick(MinecraftClient mc) {
            if (!mc.player.hasStatusEffect(StatusEffects.NIGHT_VISION)) {
                mc.player.addStatusEffect(new StatusEffectInstance(
                        StatusEffects.NIGHT_VISION, 1000000, 0, true, false, false));
            }
        }
        @Override public void onDisable(MinecraftClient mc) {
            if (mc.player != null) mc.player.removeStatusEffect(StatusEffects.NIGHT_VISION);
        }
    }

    public static class Sprint extends Module {
        public Sprint() { super("Oto Kosu", false); }
        @Override public void tick(MinecraftClient mc) {
            if (mc.options.forwardKey.isPressed() && !mc.player.isSneaking()
                    && !mc.player.horizontalCollision
                    && mc.player.getHungerManager().getFoodLevel() > 6) {
                mc.player.setSprinting(true);
            }
        }
    }
}
