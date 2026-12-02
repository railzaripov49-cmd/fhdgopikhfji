package com.railzaripov.sandevistan.mixin;

import com.railzaripov.sandevistan.SandevistanMod;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.mob.MobEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(LivingEntity.class)
public abstract class LivingEntityMixin {
    /** Halt movement/physics for mobs in the field while allowing damage timers
     * and other LivingEntity bookkeeping to advance normally.
     */
    @Inject(method = "tickMovement", at = @At("HEAD"), cancellable = true)
    private void sandevistan$freezeMobMovement(CallbackInfo ci) {
        LivingEntity self = (LivingEntity) (Object) this;
        if (self instanceof MobEntity mob && SandevistanMod.shouldFreeze(mob)) {
            ci.cancel();
        }
    }
}
