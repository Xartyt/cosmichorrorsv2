package com.cosmichorror.admin;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.minecraft.client.util.InputUtil;
import org.lwjgl.glfw.GLFW;

/** Sadece admin surumu: Sol Alt + Sol Shift ile paneli acar/kapatir. */
public class CosmicHorrorAdminClient implements ClientModInitializer {
    private boolean wasDown = false;

    @Override
    public void onInitializeClient() {
        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            long win = client.getWindow().getHandle();
            boolean combo = InputUtil.isKeyPressed(win, GLFW.GLFW_KEY_LEFT_ALT)
                    && InputUtil.isKeyPressed(win, GLFW.GLFW_KEY_LEFT_SHIFT);
            if (combo && !wasDown && client.world != null) {
                if (client.currentScreen == null) client.setScreen(new AdminScreen());
                else if (client.currentScreen instanceof AdminScreen) client.setScreen(null);
            }
            wasDown = combo;
        });
    }
}
