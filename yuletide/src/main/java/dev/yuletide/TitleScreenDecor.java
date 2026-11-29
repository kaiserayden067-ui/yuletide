package dev.yuletide;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gl.RenderPipelines;
import net.minecraft.client.font.TextRenderer;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.util.Identifier;
import net.minecraft.util.Util;

import java.util.Random;

/** Everything drawn on top of the vanilla title screen. */
public class TitleScreenDecor {
    private static final Identifier WORDMARK = YuletideClient.id("textures/gui/wordmark.png");

    private static final int FLAKES = 140;
    private final float[] x = new float[FLAKES];
    private final float[] y = new float[FLAKES];
    private final float[] speed = new float[FLAKES];
    private final float[] drift = new float[FLAKES];
    private final int[] size = new int[FLAKES];
    private final Random rng = new Random();
    private boolean seeded;
    private long lastNanos = System.nanoTime();

    private void seed(int w, int h) {
        for (int i = 0; i < FLAKES; i++) respawn(i, w, h, true);
        seeded = true;
    }

    private void respawn(int i, int w, int h, boolean anywhere) {
        x[i] = rng.nextFloat() * w;
        y[i] = anywhere ? rng.nextFloat() * h : -4;
        size[i] = 1 + rng.nextInt(3);
        speed[i] = 12f + size[i] * 10f + rng.nextFloat() * 10f; // px / second
        drift[i] = (rng.nextFloat() - 0.5f) * 14f;
    }

    public void render(DrawContext ctx, int w, int h) {
        if (!seeded) seed(w, h);
        long now = System.nanoTime();
        float dt = Math.min((now - lastNanos) / 1_000_000_000f, 0.1f);
        lastNanos = now;
        long tick = Util.getMeasuringTimeMs() / 50;

        // Soft vignette tint so the panorama feels wintry.
        ctx.fillGradient(0, 0, w, h / 3, 0x40102A4A, 0x00000000);
        ctx.fillGradient(0, h - 40, w, h, 0x00000000, 0x60FFFFFF);

        Christmas.garland(ctx, w, 0, tick);

        // Snowflakes.
        for (int i = 0; i < FLAKES; i++) {
            y[i] += speed[i] * dt;
            x[i] += (drift[i] + (float) Math.sin((y[i] + i * 13) / 22f) * 8f) * dt;
            if (y[i] > h + 2 || x[i] < -4 || x[i] > w + 4) respawn(i, w, h, false);
            int a = 120 + size[i] * 45;
            int c = (Math.min(a, 255) << 24) | 0xFFFFFF;
            ctx.fill((int) x[i], (int) y[i], (int) x[i] + size[i], (int) y[i] + size[i], c);
        }

        // Wordmark, top-left under the garland.
        ctx.drawTexture(RenderPipelines.GUI_TEXTURED, WORDMARK, 4, 14, 0f, 0f, 160, 40, 512, 128, 512, 128);
        // ^ draws the whole 512x128 texture scaled into 160x40.

        // Countdown badge, bottom-centre.
        TextRenderer tr = MinecraftClient.getInstance().textRenderer;
        String msg = Christmas.countdownText();
        int tw = tr.getWidth(msg);
        int bx = (w - tw) / 2;
        int by = h - 34;
        ctx.fill(bx - 8, by - 4, bx + tw + 8, by + 13, Christmas.PANEL);
        ctx.fill(bx - 8, by - 4, bx + tw + 8, by - 3, Christmas.RED);
        ctx.fill(bx - 8, by + 12, bx + tw + 8, by + 13, Christmas.GREEN);
        ctx.drawTextWithShadow(tr, msg, bx, by, Christmas.GOLD);
    }
}
