package com.cerbon.bosses_of_mass_destruction.entity.util;

import net.minecraft.core.Holder;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectInstance;

import java.util.Arrays;
import java.util.List;

public class EffectsImmunity implements IMobEffectFilter {
    private final List<Holder<MobEffect>> mobEffectList;

    @SafeVarargs
    public EffectsImmunity(Holder<MobEffect>... statusEffects) {
        this.mobEffectList = Arrays.asList(statusEffects);
    }

    @Override
    public boolean canBeAffected(MobEffectInstance effect) {
        return !mobEffectList.contains(effect.getEffect());
    }
}
