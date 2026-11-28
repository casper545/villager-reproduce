package com.example.instantbreed.mixin;

import net.minecraft.world.entity.AgeableMob;
import net.minecraft.world.entity.npc.villager.Villager;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;

/**
 * After breeding, villagers get a positive "age" that acts as a breeding cooldown (6000 ticks).
 * This stops adult villagers from ever receiving a positive age, so there is no cooldown.
 * Babies (negative age) are not affected.
 */
@Mixin(AgeableMob.class)
public abstract class AgeableMobMixin {

    @ModifyVariable(method = "setAge", at = @At("HEAD"), argsOnly = true)
    private int instantbreed$noCooldown(int age) {
        if (age > 0 && (Object) this instanceof Villager) {
            return 0;
        }
        return age;
    }
}
