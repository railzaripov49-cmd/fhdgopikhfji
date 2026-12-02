package com.railzaripov.sandevistan.mixin;

import com.railzaripov.sandevistan.SandevistanMod;
import net.minecraft.entity.projectile.PersistentProjectileEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(PersistentProjectileEntity.class)
public abstract class PersistentProjectileEntityMixin {
    /** Cancel the entire projectile tick while inside the field. The arrow is
     * held at its exact position with its velocity preserved, then resumes
     * normally as soon as the field ends or it leaves the radius.
     */
    @Inject(method = "tick", at = @At("HEAD"), cancellable = true)
    private void sandevistan$holdProjectile(CallbackInfo ci) {
        PersistentProjectileEntity projectile = (PersistentProjectileEntity) (Object) this;
        if (SandevistanMod.shouldSlowProjectile(projectile)) {
            ci.cancel();
        }
    }
}
