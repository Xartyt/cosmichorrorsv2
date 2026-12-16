package com.cosmichorror.client;

import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;

import java.util.Random;

/** Rastgele aralikla sahte arayuz bozulmalari (glitch) baslatir ve sayaclari yonetir. */
public final class GlitchManager {
    public static final Random R = new Random();

    public static int heartTicks;     // kalp/durum cubugu titremesi
    public static int f3Ticks;        // F3 koordinatlari bozuk
    public static int escFlashTicks;  // Esc menusunde "Kaçamazsın" yanip sonmesi
    public static int jumpscareTicks; // jumpscare efekti
    public static int jumpscareTotal = 1;
    public static int tickCounter;

    // Glitchler arasi bekleme: MIN..MIN+RANGE saniye. Istedigin gibi degistir.
    private static final int MIN_SECONDS = 30;
    private static final int RANGE_SECONDS = 90;
    private static int countdown = nextDelay();

    private static int nextDelay() {
        return (MIN_SECONDS + R.nextInt(RANGE_SECONDS)) * 20;
    }

    public static boolean heartShaking() { return heartTicks > 0; }
    public static boolean f3Garbled() { return f3Ticks > 0; }

    public static void triggerRandom() {
        switch (R.nextInt(3)) {
            case 0 -> heartTicks = 80;
            case 1 -> f3Ticks = 120;
            default -> escFlashTicks = 8;
        }
    }

    public static String junk(int n) {
        String chars = "0123456789ABCDEF#@%&?!";
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < n; i++) sb.append(chars.charAt(R.nextInt(chars.length())));
        return sb.toString();
    }

    public static void register() {
        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            tickCounter++;
            if (jumpscareTicks > 0) jumpscareTicks--;
            if (client.world == null) return;
            if (heartTicks > 0) heartTicks--;
            if (f3Ticks > 0) f3Ticks--;
            if (--countdown <= 0) {
                triggerRandom();
                countdown = nextDelay();
            }
        });
    }

    private GlitchManager() {}
}
