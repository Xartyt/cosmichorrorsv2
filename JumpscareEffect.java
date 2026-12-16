package com.cosmichorror.client;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.sound.PositionedSoundInstance;
import net.minecraft.sound.SoundEvent;
import net.minecraft.sound.SoundEvents;

public final class JumpscareEffect {
    public static void start(int ticks) {
        GlitchManager.jumpscareTotal = Math.max(1, ticks);
        GlitchManager.jumpscareTicks = ticks;

        MinecraftClient mc = MinecraftClient.getInstance();
        // Vanilla sesleri ust uste bindirerek "patlama" etkisi. Ozel .ogg istersen sonradan ekleriz.
        SoundEvent[] sounds = {
                SoundEvents.ENTITY_WARDEN_ROAR,
                SoundEvents.ENTITY_GHAST_SCREAM,
                SoundEvents.ENTITY_ENDER_DRAGON_GROWL,
                SoundEvents.ENTITY_WARDEN_SONIC_BOOM
        };
        for (SoundEvent s : sounds) {
            for (int i = 0; i < 2; i++) {
                mc.getSoundManager().play(PositionedSoundInstance.master(s, 0.6f + 0.1f * i, 1.0f));
            }
        }
    }

    /** Ekrani kaplayan siyah-beyaz efekt (HUD ve ekranlarin ustunde). */
    public static void render(DrawContext ctx) {
        int t = GlitchManager.jumpscareTicks;
        if (t <= 0) return;
        int w = ctx.getScaledWindowWidth();
        int h = ctx.getScaledWindowHeight();

        if (ClientState.safeMode) {
            // Strobe yok: tek beyaz parlama, yumusakca sonuyor.
            int alpha = (int) (230 * (t / (float) GlitchManager.jumpscareTotal));
            ctx.fill(0, 0, w, h, (alpha << 24) | 0xFFFFFF);
        } else {
            boolean white = (GlitchManager.tickCounter / 3) % 2 == 0;
            ctx.fill(0, 0, w, h, white ? 0xF2FFFFFF : 0xF2000000);
        }
    }

    private JumpscareEffect() {}
}
