package com.cosmichorror.client;

import net.fabricmc.fabric.api.client.rendering.v1.HudRenderCallback;
import net.minecraft.client.MinecraftClient;

/** Ust ve alta ince siyah sinema seridi + (hud katmaninda) jumpscare efekti. */
public final class LetterboxRenderer {
    /** Ekran yuksekliginin yuzde kaci (0.04 = %4). */
    public static final float BAR_RATIO = 0.04f;

    public static void register() {
        HudRenderCallback.EVENT.register((ctx, tick) -> {
            int w = ctx.getScaledWindowWidth();
            int h = ctx.getScaledWindowHeight();
            if (ClientState.letterbox) {
                int bar = Math.max(1, Math.round(h * BAR_RATIO));
                ctx.fill(0, 0, w, bar, 0xFF000000);
                ctx.fill(0, h - bar, w, h, 0xFF000000);
            }
            // Ekran aciksa efekti UiGlitches (afterRender) cizer; cift cizim olmasin.
            if (MinecraftClient.getInstance().currentScreen == null) {
                JumpscareEffect.render(ctx);
            }
        });
    }

    private LetterboxRenderer() {}
}
