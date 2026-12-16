package com.cosmichorror.mixin;

import com.cosmichorror.client.GlitchManager;
import net.minecraft.client.gui.hud.DebugHud;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import java.util.List;

/** F3 ekraninda koordinat satirlarini okunmaz karakterlere cevirir. */
@Mixin(DebugHud.class)
public class DebugHudMixin {
    @Inject(method = "getLeftText", at = @At("RETURN"))
    private void cosmichorror$garble(CallbackInfoReturnable<List<String>> cir) {
        if (!GlitchManager.f3Garbled()) return;
        List<String> list = cir.getReturnValue();
        for (int i = 0; i < list.size(); i++) {
            String s = list.get(i);
            if (s.startsWith("XYZ:") || s.startsWith("Block:") || s.startsWith("Chunk:")) {
                list.set(i, s.substring(0, s.indexOf(':') + 1) + " §k" + GlitchManager.junk(24));
            }
        }
    }
}
