package com.cosmichorror.mixin;

import com.cosmichorror.client.ClientState;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.option.SimpleOption;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

/** Oyun FOV ve gamma degerini okurken bizim degerlerimizi dondurur (options.txt degismez). */
@Mixin(SimpleOption.class)
public class SimpleOptionMixin<T> {
    @SuppressWarnings("unchecked")
    @Inject(method = "getValue", at = @At("HEAD"), cancellable = true)
    private void cosmichorror$override(CallbackInfoReturnable<T> cir) {
        MinecraftClient mc = MinecraftClient.getInstance();
        if (mc == null || mc.options == null) return;
        Object self = this;
        if (ClientState.fullbright && self == mc.options.getGamma()) {
            cir.setReturnValue((T) Double.valueOf(ClientState.gamma()));
        } else if (ClientState.fovLock && self == mc.options.getFov()) {
            cir.setReturnValue((T) Integer.valueOf(ClientState.fov));
        }
    }
}
