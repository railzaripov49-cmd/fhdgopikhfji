package com.railzaripov.sandevistan.mixin;

import com.railzaripov.sandevistan.SandevistanMod;
import net.minecraft.entity.mob.MobEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(MobEntity.class)
public abstract class MobEntityMixin {
    /** Stop goal selectors/navigation, but let LivingEntity.tick() continue.
     * This is important: hurtTime and invulnerability frames must keep ticking,
     * otherwise a mob can only receive one hit during the whole Sandevistan.
     */
    @Inject(method = "mobTick", at = @At("HEAD"), cancellable = true)
    private void sandevistan$freezeMobAi(CallbackInfo ci) {
        if (SandevistanMod.shouldFreeze((MobEntity) (Object) this)) {
            ci.cancel();
        }
    }
}
