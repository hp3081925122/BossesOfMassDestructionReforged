package com.cerbon.bosses_of_mass_destruction.internal.cerbons_api.api.registry;

import net.minecraft.resources.ResourceKey;
import net.neoforged.bus.api.IEventBus;

import java.util.Collection;
import java.util.function.Function;
import java.util.function.Supplier;
import java.util.stream.Stream;

public interface ResourcefulRegistry<T> {
    <I extends T> RegistryEntry<I> register(String id, Supplier<I> supplier);

    <I extends T> RegistryEntry<I> registerWithKey(String id, Function<ResourceKey<T>, I> factory);

    Collection<RegistryEntry<T>> getEntries();

    default Stream<RegistryEntry<T>> stream() {
        return getEntries().stream();
    }

    default Stream<T> boundStream() {
        return stream().map(RegistryEntry::get);
    }

    void register(IEventBus eventBus);
}
