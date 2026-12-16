package com.cosmichorror.client;

/** Istemci tarafi ayarlar. Normal modda varsayilanlar sabit kalir, admin modda panelden degisir. */
public final class ClientState {
    public static boolean letterbox = true;

    /** Kilitli gorus acisi (FOV). Koridorlari dar hissettirir. */
    public static boolean fovLock = true;
    public static int fov = 63;

    /** Sadece admin: fullbright. Vanilla gamma 0-1 (%0-%100); burada %100-%5000. */
    public static boolean fullbright = false;
    public static double brightnessPercent = 1000;

    /** Isik hassasiyeti modu: jumpscare'de siyah-beyaz strobe yerine yumusak tek parlama. */
    public static boolean safeMode = false;

    public static double gamma() {
        return brightnessPercent / 100.0;
    }

    private ClientState() {}
}
