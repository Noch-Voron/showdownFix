package com.example.examplemod.mixin;

import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import org.spongepowered.asm.mixin.Mixin;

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
}
