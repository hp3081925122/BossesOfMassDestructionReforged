package com.cerbon.bosses_of_mass_destruction.internal.cerbons_api.api.registry;

import net.minecraft.core.Holder;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.Collection;
import java.util.function.Function;
import java.util.function.Supplier;

public final class ResourcefulRegistries {
    private ResourcefulRegistries() {
    }

    public static <T> ResourcefulRegistry<T> create(Registry<T> registry, String modId) {
        return create(registry.key(), modId);
    }

    public static <T> ResourcefulRegistry<T> create(ResourceKey<? extends Registry<T>> registryKey, String modId) {
        return new NeoForgeResourcefulRegistry<>(registryKey, modId);
    }

    private static final class NeoForgeRegistryEntry<R, T extends R> implements RegistryEntry<T> {
        private final DeferredHolder<R, T> holder;

        private NeoForgeRegistryEntry(DeferredHolder<R, T> holder) {
            this.holder = holder;
        }

        @Override
        public T get() {
            return holder.get();
        }

        @Override
        public Identifier getId() {
            return holder.getId();
        }

        @Override
        @SuppressWarnings("unchecked")
        public Holder<T> getHolder() {
            return (Holder<T>) holder;
        }
    }

    private static final class NeoForgeResourcefulRegistry<T> implements ResourcefulRegistry<T> {
        private final ResourceKey<? extends Registry<T>> registryKey;
        private final DeferredRegister<T> register;
        private final RegistryEntries<T> entries = new RegistryEntries<>();

        @SuppressWarnings("unchecked")
        private NeoForgeResourcefulRegistry(ResourceKey<? extends Registry<T>> registryKey, String modId) {
            this.registryKey = registryKey;
            if (registryKey.equals(Registries.ITEM)) {
                this.register = (DeferredRegister<T>) DeferredRegister.createItems(modId);
            } else if (registryKey.equals(Registries.BLOCK)) {
                this.register = (DeferredRegister<T>) DeferredRegister.createBlocks(modId);
            } else {
                this.register = DeferredRegister.create(registryKey, modId);
            }
        }

        @Override
        public <I extends T> RegistryEntry<I> register(String id, Supplier<I> supplier) {
            return entries.add(new NeoForgeRegistryEntry<>(register.register(id, supplier)));
        }

        @Override
        @SuppressWarnings("unchecked")
        public <I extends T> RegistryEntry<I> registerWithKey(String id, Function<ResourceKey<T>, I> factory) {
            ResourceKey<Registry<T>> castKey = (ResourceKey<Registry<T>>) registryKey;
            return entries.add(new NeoForgeRegistryEntry<>(register.register(id, name -> factory.apply(ResourceKey.create(castKey, name)))));
        }

        @Override
        public Collection<RegistryEntry<T>> getEntries() {
            return entries.getEntries();
        }

        @Override
        public void register(IEventBus eventBus) {
            register.register(eventBus);
        }
    }
}
