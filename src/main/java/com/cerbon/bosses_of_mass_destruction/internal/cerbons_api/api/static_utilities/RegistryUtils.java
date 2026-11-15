package com.cerbon.bosses_of_mass_destruction.internal.cerbons_api.api.static_utilities;

import net.minecraft.core.Holder;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.levelgen.structure.Structure;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public class RegistryUtils {
    public static @Nullable Block getBlockByKey(String key) {
        return BuiltInRegistries.BLOCK.getValue(Identifier.tryParse(key));
    }

    public static @Nullable Item getItemByKey(String key) {
        return BuiltInRegistries.ITEM.getValue(Identifier.tryParse(key));
    }

    public static @NotNull String getItemKeyAsString(Item item) {
        return BuiltInRegistries.ITEM.getKey(item).toString();
    }

    public static @Nullable MobEffect getMobEffectByKey(String key) {
        return BuiltInRegistries.MOB_EFFECT.getValue(Identifier.tryParse(key));
    }

    public static @Nullable Holder<MobEffect> getMobEffectHolderByKey(String key) {
        Identifier id = Identifier.tryParse(key);
        return id == null ? null : BuiltInRegistries.MOB_EFFECT.get(id).orElse(null);
    }

    public static @Nullable EntityType<?> getEntityTypeByKey(String key) {
        return BuiltInRegistries.ENTITY_TYPE.getValue(Identifier.tryParse(key));
    }

    public static @Nullable Structure getStructureByKey(String key, ServerLevel serverLevel) {
        Identifier id = Identifier.tryParse(key);
        return id == null ? null : serverLevel.registryAccess().lookupOrThrow(Registries.STRUCTURE).getValue(id);
    }
}
