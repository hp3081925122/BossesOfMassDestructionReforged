package com.cerbon.bosses_of_mass_destruction.internal.cerbons_api.api.registry;

import net.minecraft.core.Holder;
import net.minecraft.resources.Identifier;

import java.util.function.Supplier;

public interface RegistryEntry<T> extends Supplier<T> {
    @Override
    T get();

    Identifier getId();

    Holder<T> getHolder();
}
