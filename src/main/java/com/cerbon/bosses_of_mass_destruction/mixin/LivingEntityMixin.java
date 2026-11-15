package com.cerbon.bosses_of_mass_destruction.mixin;

import com.cerbon.bosses_of_mass_destruction.util.BMDUtils;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.LivingEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(LivingEntity.class)
public class LivingEntityMixin {
    @Inject(method = "applyItemBlocking", at = @At("HEAD"), cancellable = true)
    private void bmd$makeShieldPiercingUnshieldable(
            ServerLevel level,
            DamageSource source,
            float damage,
            CallbackInfoReturnable<Float> cir
    ) {
        if (source.is(BMDUtils.SHIELD_PIERCING)) {
            cir.setReturnValue(0.0F);
        }
    }
}
