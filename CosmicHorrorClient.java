package com.cosmichorror;

import com.cosmichorror.client.*;
import com.cosmichorror.net.JumpscarePayload;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.command.v2.ClientCommandManager;
import net.fabricmc.fabric.api.client.command.v2.ClientCommandRegistrationCallback;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.minecraft.text.Text;

public class CosmicHorrorClient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        Settings.load();
        LetterboxRenderer.register();
        GlitchManager.register();
        UiGlitches.register();

        ClientPlayNetworking.registerGlobalReceiver(JumpscarePayload.ID,
                (payload, context) -> JumpscareEffect.start(payload.duration()));

        // Ishik hassasiyeti: /cosmichorror safe
        ClientCommandRegistrationCallback.EVENT.register((dispatcher, registry) ->
                dispatcher.register(ClientCommandManager.literal("cosmichorror")
                        .then(ClientCommandManager.literal("safe").executes(ctx -> {
                            ClientState.safeMode = !ClientState.safeMode;
                            Settings.save();
                            ctx.getSource().sendFeedback(Text.literal(
                                    "CosmicHorror güvenli mod: " + (ClientState.safeMode ? "AÇIK (strobe yok)" : "KAPALI")));
                            return 1;
                        }))));
    }
}
