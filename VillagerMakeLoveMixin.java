package com.example.instantbreed.mixin;

import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.ai.behavior.VillagerMakeLove;
import net.minecraft.world.entity.npc.villager.Villager;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/**
 * Vanilla waits 275-324 ticks (~14-16 s) between the hearts and the baby.
 * This shortens that to DELAY_TICKS.
 */
@Mixin(VillagerMakeLove.class)
public abstract class VillagerMakeLoveMixin {

    /** 20 ticks = 1 second. The behaviour needs at least a few ticks to finish, so don't use 0. */
    private static final int DELAY_TICKS = 20;

    @Shadow
    private long birthTimestamp;

    @Inject(
        method = "start(Lnet/minecraft/server/level/ServerLevel;Lnet/minecraft/world/entity/npc/villager/Villager;J)V",
        at = @At("TAIL"))
    private void instantbreed$fastBirth(ServerLevel level, Villager villager, long gameTime, CallbackInfo ci) {
        this.birthTimestamp = gameTime + DELAY_TICKS;
    }
}
