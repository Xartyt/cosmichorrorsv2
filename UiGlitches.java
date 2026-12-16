package com.cosmichorror.client;

import net.fabricmc.fabric.api.client.screen.v1.ScreenEvents;
import net.fabricmc.fabric.api.client.screen.v1.Screens;
import net.minecraft.client.gui.screen.GameMenuScreen;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.client.gui.widget.ClickableWidget;
import net.minecraft.text.Text;
import net.minecraft.text.TranslatableTextContent;
import net.minecraft.util.Formatting;

/** Esc menusu: "Oyundan Cik" dugmesi ara ara "Kaçamazsın" olur. Ayrica jumpscare'i ekranlarin ustune cizer. */
public final class UiGlitches {
    private static ButtonWidget quit;
    private static Text original;

    public static void register() {
        ScreenEvents.AFTER_INIT.register((client, screen, w, h) -> {
            ScreenEvents.afterRender(screen).register((s, ctx, mx, my, delta) -> JumpscareEffect.render(ctx));

            if (!(screen instanceof GameMenuScreen)) return;
            quit = null;
            for (ClickableWidget cw : Screens.getButtons(screen)) {
                if (cw instanceof ButtonWidget b
                        && b.getMessage().getContent() instanceof TranslatableTextContent t
                        && (t.getKey().equals("menu.returnToMenu") || t.getKey().equals("menu.disconnect"))) {
                    quit = b;
                    original = b.getMessage();
                }
            }
            ScreenEvents.afterTick(screen).register(s -> {
                if (quit == null) return;
                if (GlitchManager.escFlashTicks > 0) {
                    GlitchManager.escFlashTicks--;
                    quit.setMessage(Text.literal("Kaçamazsın").formatted(Formatting.DARK_RED));
                } else {
                    quit.setMessage(original);
                    if (GlitchManager.R.nextInt(500) == 0) GlitchManager.escFlashTicks = 6;
                }
            });
        });
    }

    private UiGlitches() {}
}
