package com.cosmichorror.admin;

import com.cosmichorror.client.ClientState;
import com.cosmichorror.client.GlitchManager;
import com.cosmichorror.net.TriggerJumpscarePayload;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.client.gui.widget.SliderWidget;
import net.minecraft.client.network.PlayerListEntry;
import net.minecraft.text.Text;

import java.util.Comparator;
import java.util.List;

public class AdminScreen extends Screen {
    private static final double MIN = 100, MAX = 5000;

    public AdminScreen() {
        super(Text.literal("CosmicHorror Admin"));
    }

    private static Text onOff(String label, boolean v) {
        return Text.literal(label + ": " + (v ? "AÇIK" : "KAPALI"));
    }

    private static Text targetText() {
        return Text.literal("Hedef: " + (AdminState.targetName == null ? "(seçmek için tıkla)" : AdminState.targetName));
    }

    private static Text sliderText(double percent) {
        return Text.literal("Aydınlık: %" + Math.round(percent));
    }

    private List<PlayerListEntry> players() {
        var handler = this.client == null ? null : this.client.getNetworkHandler();
        if (handler == null) return List.of();
        return handler.getPlayerList().stream()
                .sorted(Comparator.comparing(e -> e.getProfile().getName(), String.CASE_INSENSITIVE_ORDER))
                .toList();
    }

    @Override
    protected void init() {
        int cx = this.width / 2;
        int y = this.height / 2 - 96;
        int step = 24;

        addDrawableChild(ButtonWidget.builder(onOff("Siyah Çizgiler", ClientState.letterbox), b -> {
            ClientState.letterbox = !ClientState.letterbox;
            b.setMessage(onOff("Siyah Çizgiler", ClientState.letterbox));
        }).dimensions(cx - 100, y, 200, 20).build());

        addDrawableChild(ButtonWidget.builder(onOff("FOV Kilidi (" + ClientState.fov + ")", ClientState.fovLock), b -> {
            ClientState.fovLock = !ClientState.fovLock;
            b.setMessage(onOff("FOV Kilidi (" + ClientState.fov + ")", ClientState.fovLock));
        }).dimensions(cx - 100, y + step, 200, 20).build());

        addDrawableChild(ButtonWidget.builder(onOff("Fullbright", ClientState.fullbright), b -> {
            ClientState.fullbright = !ClientState.fullbright;
            b.setMessage(onOff("Fullbright", ClientState.fullbright));
        }).dimensions(cx - 100, y + step * 2, 200, 20).build());

        double start = (ClientState.brightnessPercent - MIN) / (MAX - MIN);
        addDrawableChild(new SliderWidget(cx - 100, y + step * 3, 200, 20, sliderText(ClientState.brightnessPercent), start) {
            @Override protected void updateMessage() {
                setMessage(sliderText(MIN + this.value * (MAX - MIN)));
            }
            @Override protected void applyValue() {
                ClientState.brightnessPercent = Math.round(MIN + this.value * (MAX - MIN));
            }
        });

        addDrawableChild(ButtonWidget.builder(Text.literal("Glitch Testi (kendinde)"), b -> {
            GlitchManager.heartTicks = 100;
            GlitchManager.f3Ticks = 100;
            GlitchManager.escFlashTicks = 8;
        }).dimensions(cx - 100, y + step * 4, 200, 20).build());

        addDrawableChild(ButtonWidget.builder(targetText(), b -> {
            List<PlayerListEntry> list = players();
            if (list.isEmpty()) return;
            int idx = -1;
            for (int i = 0; i < list.size(); i++) {
                if (list.get(i).getProfile().getId().equals(AdminState.targetId)) idx = i;
            }
            PlayerListEntry next = list.get((idx + 1) % list.size());
            AdminState.targetId = next.getProfile().getId();
            AdminState.targetName = next.getProfile().getName();
            b.setMessage(targetText());
        }).dimensions(cx - 100, y + step * 5 + 6, 200, 20).build());

        addDrawableChild(ButtonWidget.builder(Text.literal("☠ Jumpscare Gönder"), b -> {
            if (AdminState.targetId == null) {
                b.setMessage(Text.literal("Önce hedef seç!"));
                return;
            }
            ClientPlayNetworking.send(new TriggerJumpscarePayload(AdminState.targetId));
            b.setMessage(Text.literal("☠ Gönderildi: " + AdminState.targetName));
        }).dimensions(cx - 100, y + step * 6 + 6, 200, 20).build());

        addDrawableChild(ButtonWidget.builder(Text.literal("Kapat"), b -> close())
                .dimensions(cx - 100, y + step * 7 + 12, 200, 20).build());
    }

    @Override
    public void render(DrawContext ctx, int mouseX, int mouseY, float delta) {
        super.render(ctx, mouseX, mouseY, delta);
        ctx.drawCenteredTextWithShadow(this.textRenderer, this.title, this.width / 2, this.height / 2 - 118, 0xFFFFFF);
    }

    @Override
    public boolean shouldPause() {
        return false;
    }
}
