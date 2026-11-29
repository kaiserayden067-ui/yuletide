package dev.yuletide;

import net.minecraft.client.gui.DrawContext;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

/** Shared colours and small drawing helpers (all colours are ARGB). */
public final class Christmas {
    private Christmas() {}

    public static final int RED = 0xFFD62839;
    public static final int GREEN = 0xFF1B7F3B;
    public static final int GOLD = 0xFFF2C14E;
    public static final int WHITE = 0xFFFFFFFF;
    public static final int PANEL = 0xB0101A12;
    public static final int[] LIGHTS = {0xFFFF3B3B, 0xFFFFC23B, 0xFF3BFF6B, 0xFF3BB8FF, 0xFFD13BFF};

    /** Days until the next December 25th (0 on the day itself). */
    public static long daysUntilChristmas() {
        LocalDate today = LocalDate.now();
        LocalDate xmas = LocalDate.of(today.getYear(), 12, 25);
        if (today.isAfter(xmas)) xmas = xmas.plusYears(1);
        return ChronoUnit.DAYS.between(today, xmas);
    }

    public static String countdownText() {
        long d = daysUntilChristmas();
        if (d == 0) return "Merry Christmas!";
        if (d == 1) return "1 day until Christmas";
        return d + " days until Christmas";
    }

    /** Draws a sagging pine garland with blinking lights across the given width. */
    public static void garland(DrawContext ctx, int width, int y, long tick) {
        int segment = 40;
        for (int x = 0; x < width; x++) {
            double t = (x % segment) / (double) segment;
            int sag = (int) Math.round(Math.sin(t * Math.PI) * 9);
            ctx.fill(x, y + sag, x + 1, y + sag + 3, GREEN);
            ctx.fill(x, y + sag + 3, x + 1, y + sag + 4, 0xFF0F5226);
        }
        for (int start = 0; start < width; start += segment) {
            for (int i = 1; i <= 3; i++) {
                int x = start + i * segment / 4;
                double t = (x % segment) / (double) segment;
                int sag = (int) Math.round(Math.sin(t * Math.PI) * 9);
                int idx = (start / segment * 3 + i);
                boolean lit = ((tick / 12) + idx) % 3 != 0;
                int c = LIGHTS[idx % LIGHTS.length];
                int bulb = lit ? c : (c & 0x00FFFFFF) | 0x55000000;
                ctx.fill(x - 1, y + sag + 4, x + 2, y + sag + 8, bulb);
                if (lit) ctx.fill(x - 2, y + sag + 3, x + 3, y + sag + 9, (c & 0x00FFFFFF) | 0x30000000);
            }
        }
    }
}
