package com.cerbon.bosses_of_mass_destruction.internal.cerbons_api.api.registry;

import net.minecraft.core.Holder;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.function.Function;
import java.util.function.Supplier;

public final class ResourcefulRegistries {
    private ResourcefulRegistries() {
    }

    public static <T> ResourcefulRegistry<T> create(Registry<T> registry, String modId) {
        return new FabricResourcefulRegistry<>(registry, modId);
    }

    @SuppressWarnings("unchecked")
    public static <T> ResourcefulRegistry<T> create(ResourceKey<? extends Registry<T>> registryKey, String modId) {
        Registry<T> registry = (Registry<T>) BuiltInRegistries.REGISTRY.getValue(registryKey.identifier());
        if (registry == null) {
            throw new IllegalArgumentException("Unknown built-in registry: " + registryKey.identifier());
        }
        return new FabricResourcefulRegistry<>(registry, modId);
    }

    private static final class FabricRegistryEntry<R, T extends R> implements RegistryEntry<T> {
        private final Identifier id;
        private final Supplier<T> factory;
        private T value;
        private Holder<R> holder;

        private FabricRegistryEntry(Identifier id, Supplier<T> factory) {
            this.id = id;
            this.factory = factory;
        }

        private void bind(Registry<R> registry) {
            if (holder != null) {
                return;
            }
            T created = factory.get();
            this.holder = Registry.registerForHolder(registry, id, created);
            this.value = created;
        }

        @Override
        public T get() {
            if (value == null) {
                throw new IllegalStateException("Registry entry not yet registered: " + id);
            }
            return value;
        }

        @Override
        public Identifier getId() {
            return id;
        }

        @Override
        @SuppressWarnings("unchecked")
        public Holder<T> getHolder() {
            if (holder == null) {
                throw new IllegalStateException("Registry holder not yet registered: " + id);
            }
            return (Holder<T>) holder;
        }
    }

    private static final class FabricResourcefulRegistry<T> implements ResourcefulRegistry<T> {
        private final Registry<T> registry;
        private final String modId;
        private final RegistryEntries<T> entries = new RegistryEntries<>();
        private final List<FabricRegistryEntry<T, ? extends T>> pending = new ArrayList<>();
        private boolean registered = false;

        private FabricResourcefulRegistry(Registry<T> registry, String modId) {
            this.registry = registry;
            this.modId = modId;
        }

        @Override
        public <I extends T> RegistryEntry<I> register(String id, Supplier<I> supplier) {
            Identifier identifier = Identifier.fromNamespaceAndPath(modId, id);
            FabricRegistryEntry<T, I> entry = new FabricRegistryEntry<>(identifier, supplier);
            pending.add(entry);
            if (registered) {
                entry.bind(registry);
            }
            return entries.add(entry);
        }

        @Override
        public <I extends T> RegistryEntry<I> registerWithKey(String id, Function<ResourceKey<T>, I> factory) {
            Identifier identifier = Identifier.fromNamespaceAndPath(modId, id);
            ResourceKey<T> key = ResourceKey.create(registry.key(), identifier);
            FabricRegistryEntry<T, I> entry = new FabricRegistryEntry<>(identifier, () -> factory.apply(key));
            pending.add(entry);
            if (registered) {
                entry.bind(registry);
            }
            return entries.add(entry);
        }

        @Override
        public Collection<RegistryEntry<T>> getEntries() {
            return entries.getEntries();
        }

        @Override
        public void register() {
            if (registered) {
                return;
            }
            registered = true;
            for (FabricRegistryEntry<T, ? extends T> entry : pending) {
                entry.bind(registry);
            }
        }
    }
}
