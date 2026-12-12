package dev.kavemis.lavaelytra.mixin;

import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.registry.tag.FluidTags;
import net.minecraft.util.math.Vec3d;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(LivingEntity.class)
public abstract class LivingEntityLavaGlideMixin {

    @Shadow
    public abstract boolean isGliding();

    @Unique
    private Vec3d lavaelytra$previousVelocity;

    @Inject(method = "tickMovement", at = @At("HEAD"))
    private void lavaelytra$beforeTickMovement(CallbackInfo ci) {
        LivingEntity entity = (LivingEntity) (Object) this;
        if (this.isGliding() && entity.hasStatusEffect(StatusEffects.FIRE_RESISTANCE)) {
            this.lavaelytra$previousVelocity = entity.getVelocity();
        } else {
            this.lavaelytra$previousVelocity = null;
        }
    }

    @Inject(method = "tickMovement", at = @At("TAIL"))
    private void lavaelytra$afterTickMovement(CallbackInfo ci) {
        LivingEntity entity = (LivingEntity) (Object) this;
        if (this.lavaelytra$previousVelocity == null) {
            return;
        }

        boolean inLava = entity.isInLava() || entity.isSubmergedIn(FluidTags.LAVA);
        if (!inLava || !entity.hasStatusEffect(StatusEffects.FIRE_RESISTANCE)) {
            return;
        }

        Vec3d currentVelocity = entity.getVelocity();

        double nextX = Math.abs(currentVelocity.x) < Math.abs(this.lavaelytra$previousVelocity.x)
                ? this.lavaelytra$previousVelocity.x * 0.97
                : currentVelocity.x;

        double nextZ = Math.abs(currentVelocity.z) < Math.abs(this.lavaelytra$previousVelocity.z)
                ? this.lavaelytra$previousVelocity.z * 0.97
                : currentVelocity.z;

        double nextY = currentVelocity.y < -0.15
                ? Math.max(currentVelocity.y, this.lavaelytra$previousVelocity.y * 0.85)
                : currentVelocity.y;

        entity.setVelocity(nextX, nextY, nextZ);
    }
}
