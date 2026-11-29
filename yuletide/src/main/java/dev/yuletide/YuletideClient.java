package dev.yuletide;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.rendering.v1.hud.HudElementRegistry;
import net.fabricmc.fabric.api.client.rendering.v1.hud.VanillaHudElements;
import net.fabricmc.fabric.api.client.screen.v1.ScreenEvents;
import net.minecraft.client.gui.screen.TitleScreen;
import net.minecraft.util.Identifier;

public class YuletideClient implements ClientModInitializer {
    public static final String MOD_ID = "yuletide";

    public static Identifier id(String path) {
        return Identifier.of(MOD_ID, path);
    }

    @Override
    public void onInitializeClient() {
        // Title screen: garland, snow, logo, countdown.
        ScreenEvents.AFTER_INIT.register((client, screen, width, height) -> {
            if (screen instanceof TitleScreen) {
                TitleScreenDecor decor = new TitleScreenDecor();
                ScreenEvents.afterRender(screen).register(
                        (s, ctx, mouseX, mouseY, tickDelta) -> decor.render(ctx, s.width, s.height));
            }
        });

        // In-game HUD: drawn just after the vanilla hotbar.
        HudElementRegistry.attachElementAfter(
                VanillaHudElements.HOTBAR,
                id("christmas_hud"),
                new ChristmasHud());

        // Snow around the player in the world.
        ClientTickEvents.END_CLIENT_TICK.register(WorldSnow::tick);
    }
}
