package com.example.examplemod.mixin;

import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import net.minecraft.network.chat.Component;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(targets = "com.cobblemon.mod.common.api.battles.model.PokemonBattle", remap = false)
public class ShowdownFixMixin {
    @WrapMethod(method = "writeShowdownAction")
    private void catchClosedStream(String[] messages, Operation<Void> original) {
        try {
            original.call((Object) messages);
        } catch (Exception e) {
            if (e.getMessage() != null && e.getMessage().contains("Cannot read property 'write' of undefined")) {
                return;
            }
            throw e;
        }
    }

    @Inject(method = "broadcastChatMessage", at = @At("HEAD"), cancellable = true, require = 0)
    private void hideBattleError(Component component, CallbackInfo ci) {
        if (component != null && (component.toString().contains("cobblemon.battle.error")
                || component.getString().contains("A battle error has occurred"))) {
            ci.cancel();
        }
    }
}
