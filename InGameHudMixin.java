package com.cosmichorror.mixin;

import com.cosmichorror.client.GlitchManager;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.hud.InGameHud;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/** Durum cubugunu (kalpler, aclik, zirh) sahte olarak titretir. */
@Mixin(InGameHud.class)
public class InGameHudMixin {
    @Unique private boolean cosmichorror$pushed;

    @Inject(method = "renderStatusBars", at = @At("HEAD"))
    private void cosmichorror$shakeStart(DrawContext ctx, CallbackInfo ci) {
        cosmichorror$pushed = GlitchManager.heartShaking();
        if (cosmichorror$pushed) {
            ctx.getMatrices().push();
            ctx.getMatrices().translate(GlitchManager.R.nextInt(5) - 2, GlitchManager.R.nextInt(5) - 2, 0);
        }
    }

    @Inject(method = "renderStatusBars", at = @At("RETURN"))
    private void cosmichorror$shakeEnd(DrawContext ctx, CallbackInfo ci) {
        if (cosmichorror$pushed) {
            ctx.getMatrices().pop();
            cosmichorror$pushed = false;
        }
    }
}
