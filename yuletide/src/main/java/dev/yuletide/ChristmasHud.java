package dev.yuletide;

import net.fabricmc.fabric.api.client.rendering.v1.hud.HudElement;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.font.TextRenderer;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.render.RenderTickCounter;

/** A small festive badge in the top-right corner plus a garland along the top edge. */
public class ChristmasHud implements HudElement {
    @Override
    public void render(DrawContext ctx, RenderTickCounter tickCounter) {
        MinecraftClient mc = MinecraftClient.getInstance();
        if (mc.options.hudHidden || mc.getDebugHud().shouldShowDebugHud()) return;

        int w = ctx.getScaledWindowWidth();
        long tick = mc.world != null ? mc.world.getTime() : 0;

        Christmas.garland(ctx, w, 0, tick);

        TextRenderer tr = mc.textRenderer;
        String msg = Christmas.countdownText();
        int tw = tr.getWidth(msg);
        int x = w - tw - 14;
        int y = 16;
        ctx.fill(x - 4, y - 3, x + tw + 6, y + 11, Christmas.PANEL);
        ctx.fill(x - 4, y - 3, x - 2, y + 11, Christmas.RED);
        ctx.drawTextWithShadow(tr, msg, x + 2, y + 1, Christmas.GOLD);
    }
}
