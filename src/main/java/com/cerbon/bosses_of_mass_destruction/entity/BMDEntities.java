package com.cerbon.bosses_of_mass_destruction.entity;

import com.cerbon.bosses_of_mass_destruction.config.BMDConfig;
import com.cerbon.bosses_of_mass_destruction.entity.custom.gauntlet.GauntletEntity;
import com.cerbon.bosses_of_mass_destruction.entity.custom.lich.LichEntity;
import com.cerbon.bosses_of_mass_destruction.entity.custom.lich.LichKillCounter;
import com.cerbon.bosses_of_mass_destruction.entity.custom.obsidilith.ObsidilithEntity;
import com.cerbon.bosses_of_mass_destruction.entity.custom.void_blossom.VoidBlossomEntity;
import com.cerbon.bosses_of_mass_destruction.internal.cerbons_api.api.registry.RegistryEntry;
import com.cerbon.bosses_of_mass_destruction.internal.cerbons_api.api.registry.ResourcefulRegistries;
import com.cerbon.bosses_of_mass_destruction.internal.cerbons_api.api.registry.ResourcefulRegistry;
import com.cerbon.bosses_of_mass_destruction.item.custom.ChargedEnderPearlEntity;
import com.cerbon.bosses_of_mass_destruction.item.custom.SoulStarEntity;
import com.cerbon.bosses_of_mass_destruction.projectile.MagicMissileProjectile;
import com.cerbon.bosses_of_mass_destruction.projectile.PetalBladeProjectile;
import com.cerbon.bosses_of_mass_destruction.projectile.SporeBallProjectile;
import com.cerbon.bosses_of_mass_destruction.projectile.comet.CometProjectile;
import com.cerbon.bosses_of_mass_destruction.util.BMDConstants;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.neoforged.bus.api.IEventBus;

public class BMDEntities {
    public static final BMDConfig mobConfig = BMDConfig.INSTANCE;

    public static final ResourcefulRegistry<EntityType<?>> ENTITY_TYPES =
            ResourcefulRegistries.create(BuiltInRegistries.ENTITY_TYPE, BMDConstants.MOD_ID);

    public static final RegistryEntry<EntityType<LichEntity>> LICH = ENTITY_TYPES.registerWithKey("lich",
            key -> EntityType.Builder.of(
                            (EntityType<LichEntity> entityType, net.minecraft.world.level.Level level) ->
                                    new LichEntity(entityType, level, BMDConfig.INSTANCE.lichConfig),
                            MobCategory.MONSTER)
                    .sized(1.8f, 3.2f)
                    .clientTrackingRange(5)
                    .build(key));

    public static final RegistryEntry<EntityType<MagicMissileProjectile>> MAGIC_MISSILE = ENTITY_TYPES.registerWithKey("blue_fireball",
            key -> EntityType.Builder.<MagicMissileProjectile>of(MagicMissileProjectile::new, MobCategory.MISC)
                    .sized(0.25f, 0.25f)
                    .updateInterval(10)
                    .build(key));

    public static final RegistryEntry<EntityType<CometProjectile>> COMET = ENTITY_TYPES.registerWithKey("comet",
            key -> EntityType.Builder.<CometProjectile>of(CometProjectile::new, MobCategory.MISC)
                    .sized(0.25f, 0.25f)
                    .updateInterval(10)
                    .build(key));

    public static final RegistryEntry<EntityType<SoulStarEntity>> SOUL_STAR = ENTITY_TYPES.registerWithKey("soul_star",
            key -> EntityType.Builder.<SoulStarEntity>of(SoulStarEntity::new, MobCategory.MISC)
                    .sized(0.25f, 0.25f)
                    .clientTrackingRange(4)
                    .updateInterval(10)
                    .build(key));

    public static final RegistryEntry<EntityType<ChargedEnderPearlEntity>> CHARGED_ENDER_PEARL = ENTITY_TYPES.registerWithKey("charged_ender_pearl",
            key -> EntityType.Builder.<ChargedEnderPearlEntity>of(ChargedEnderPearlEntity::new, MobCategory.MISC)
                    .sized(0.25f, 0.25f)
                    .clientTrackingRange(4)
                    .updateInterval(10)
                    .build(key));

    public static final RegistryEntry<EntityType<ObsidilithEntity>> OBSIDILITH = ENTITY_TYPES.registerWithKey("obsidilith",
            key -> EntityType.Builder.of(
                            (EntityType<ObsidilithEntity> entityType, net.minecraft.world.level.Level level) ->
                                    new ObsidilithEntity(entityType, level, BMDConfig.INSTANCE.obsidilithConfig),
                            MobCategory.MONSTER)
                    .fireImmune()
                    .sized(2.0f, 4.4f)
                    .build(key));

    public static final RegistryEntry<EntityType<GauntletEntity>> GAUNTLET = ENTITY_TYPES.registerWithKey("gauntlet",
            key -> EntityType.Builder.of(
                            (EntityType<GauntletEntity> entityType, net.minecraft.world.level.Level level) ->
                                    new GauntletEntity(entityType, level, BMDConfig.INSTANCE.gauntletConfig),
                            MobCategory.MONSTER)
                    .fireImmune()
                    .sized(5.0f, 4.0f)
                    .build(key));

    public static final RegistryEntry<EntityType<VoidBlossomEntity>> VOID_BLOSSOM = ENTITY_TYPES.registerWithKey("void_blossom",
            key -> EntityType.Builder.of(
                            (EntityType<VoidBlossomEntity> entityType, net.minecraft.world.level.Level level) ->
                                    new VoidBlossomEntity(entityType, level, BMDConfig.INSTANCE.voidBlossomConfig),
                            MobCategory.MONSTER)
                    .fireImmune()
                    .sized(8.0f, 10.0f)
                    .clientTrackingRange(4)
                    .build(key));

    public static final RegistryEntry<EntityType<SporeBallProjectile>> SPORE_BALL = ENTITY_TYPES.registerWithKey("spore_ball",
            key -> EntityType.Builder.<SporeBallProjectile>of(SporeBallProjectile::new, MobCategory.MISC)
                    .sized(0.25f, 0.25f)
                    .updateInterval(10)
                    .build(key));

    public static final RegistryEntry<EntityType<PetalBladeProjectile>> PETAL_BLADE = ENTITY_TYPES.registerWithKey("petal_blade",
            key -> EntityType.Builder.<PetalBladeProjectile>of(PetalBladeProjectile::new, MobCategory.MISC)
                    .sized(0.25f, 0.25f)
                    .updateInterval(10)
                    .build(key));

    public static final LichKillCounter killCounter = new LichKillCounter(BMDConfig.INSTANCE.lichConfig.summonMechanic);

    public static void register(IEventBus eventBus) {
        ENTITY_TYPES.register(eventBus);
    }
}
