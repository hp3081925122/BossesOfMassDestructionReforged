package com.cerbon.bosses_of_mass_destruction.util;

import com.cerbon.bosses_of_mass_destruction.item.custom.BrimstoneNectarItemEffects;
import org.jetbrains.annotations.Nullable;

import java.util.function.Supplier;

public enum VecId {
    BrimstoneParticleEffect(BrimstoneNectarItemEffects::new);

    public final Supplier<Vec3Receiver> effectHandler;

    VecId(Supplier<Vec3Receiver> effectHandler) {
        this.effectHandler = effectHandler;
    }

    @Nullable
    public static VecId fromInt(int value) {
        VecId[] values = values();
        return value >= 0 && value < values.length ? values[value] : null;
    }
}
