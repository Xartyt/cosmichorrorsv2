package com.cosmichorror;

import com.cosmichorror.net.JumpscarePayload;
import com.cosmichorror.net.TriggerJumpscarePayload;
import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.command.v2.CommandRegistrationCallback;
import net.fabricmc.fabric.api.networking.v1.PayloadTypeRegistry;
import net.fabricmc.fabric.api.networking.v1.ServerPlayNetworking;
import net.minecraft.command.argument.EntityArgumentType;
import net.minecraft.server.command.CommandManager;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.text.Text;

/** Ortak (sunucu + istemci) kisim: paketler, sunucu tarafi yetki kontrolu, /jumpscare komutu. */
public class CosmicHorror implements ModInitializer {
    /** Jumpscare suresi (tick). 20 tick = 1 sn. */
    public static final int JUMPSCARE_TICKS = 60;
    /** Admin panelinden jumpscare gonderebilmek icin gereken op seviyesi. */
    public static final int REQUIRED_PERMISSION = 2;

    @Override
    public void onInitialize() {
        PayloadTypeRegistry.playS2C().register(JumpscarePayload.ID, JumpscarePayload.CODEC);
        PayloadTypeRegistry.playC2S().register(TriggerJumpscarePayload.ID, TriggerJumpscarePayload.CODEC);

        // Admin panelinden gelen istek: yetkiyi SUNUCU kontrol eder (kimse sahte paketle tetikleyemez).
        ServerPlayNetworking.registerGlobalReceiver(TriggerJumpscarePayload.ID, (payload, context) -> {
            ServerPlayerEntity sender = context.player();
            if (!sender.hasPermissionLevel(REQUIRED_PERMISSION)) return;
            ServerPlayerEntity target = context.server().getPlayerManager().getPlayer(payload.target());
            if (target != null) sendJumpscare(target);
        });

        // Komut blogu / konsol icin: /jumpscare <oyuncu>
        CommandRegistrationCallback.EVENT.register((dispatcher, registry, env) ->
                dispatcher.register(CommandManager.literal("jumpscare")
                        .requires(src -> src.hasPermissionLevel(REQUIRED_PERMISSION))
                        .then(CommandManager.argument("targets", EntityArgumentType.players())
                                .executes(ctx -> {
                                    int n = 0;
                                    for (ServerPlayerEntity p : EntityArgumentType.getPlayers(ctx, "targets")) {
                                        if (sendJumpscare(p)) n++;
                                    }
                                    final int count = n;
                                    ctx.getSource().sendFeedback(() -> Text.literal("Jumpscare gönderildi: " + count + " oyuncu"), true);
                                    return count;
                                }))));
    }

    public static boolean sendJumpscare(ServerPlayerEntity target) {
        if (!ServerPlayNetworking.canSend(target, JumpscarePayload.ID)) return false; // modu yok
        ServerPlayNetworking.send(target, new JumpscarePayload(JUMPSCARE_TICKS));
        return true;
    }
}
