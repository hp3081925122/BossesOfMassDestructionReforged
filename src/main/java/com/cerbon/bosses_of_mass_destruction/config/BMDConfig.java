package com.cerbon.bosses_of_mass_destruction.config;

import com.cerbon.bosses_of_mass_destruction.config.mob.GauntletConfig;
import com.cerbon.bosses_of_mass_destruction.config.mob.LichConfig;
import com.cerbon.bosses_of_mass_destruction.config.mob.ObsidilithConfig;
import com.cerbon.bosses_of_mass_destruction.config.mob.VoidBlossomConfig;
import net.neoforged.fml.event.config.ModConfigEvent;
import net.neoforged.neoforge.common.ModConfigSpec;

import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;

public class BMDConfig {
    public static final BMDConfig INSTANCE = new BMDConfig();
    public static final ModConfigSpec SPEC;

    private static final ModConfigSpec.BooleanValue LICH_ETERNAL_NIGHTTIME;
    private static final ModConfigSpec.IntValue LICH_EXPERIENCE_DROP;
    private static final ModConfigSpec.DoubleValue LICH_IDLE_HEALING_PER_TICK;
    private static final ModConfigSpec.DoubleValue LICH_HEALTH;
    private static final ModConfigSpec.DoubleValue LICH_FLYING_SPEED;
    private static final ModConfigSpec.DoubleValue LICH_MIN_ATTACK_DISTANCE;
    private static final ModConfigSpec.DoubleValue LICH_MAX_ATTACK_DISTANCE;
    private static final ModConfigSpec.DoubleValue LICH_MAX_HEIGHT_ABOVE_TARGET;
    private static final ModConfigSpec.DoubleValue LICH_MIN_TELEPORT_DISTANCE;
    private static final ModConfigSpec.DoubleValue LICH_MAX_TELEPORT_DISTANCE;
    private static final ModConfigSpec.DoubleValue LICH_CLOSE_RANGE_TELEPORT_THRESHOLD;
    private static final ModConfigSpec.DoubleValue LICH_CLOSE_RANGE_TELEPORT_WEIGHT;
    private static final ModConfigSpec.ConfigValue<String> LICH_MISSILE_EFFECT_ID;
    private static final ModConfigSpec.IntValue LICH_MISSILE_EFFECT_DURATION;
    private static final ModConfigSpec.IntValue LICH_MISSILE_EFFECT_AMPLIFIER;
    private static final ModConfigSpec.DoubleValue LICH_MISSILE_DAMAGE;
    private static final ModConfigSpec.DoubleValue LICH_COMET_EXPLOSION_STRENGTH;
    private static final ModConfigSpec.BooleanValue LICH_COMET_DESTROYS_BLOCKS;
    private static final ModConfigSpec.BooleanValue LICH_SUMMON_ENABLED;
    private static final ModConfigSpec.ConfigValue<List<? extends String>> LICH_SUMMON_ENTITIES;
    private static final ModConfigSpec.IntValue LICH_SUMMON_NUM_KILLS;

    private static final ModConfigSpec.DoubleValue OBSIDILITH_HEALTH;
    private static final ModConfigSpec.DoubleValue OBSIDILITH_ARMOR;
    private static final ModConfigSpec.DoubleValue OBSIDILITH_ATTACK;
    private static final ModConfigSpec.DoubleValue OBSIDILITH_IDLE_HEALING_PER_TICK;
    private static final ModConfigSpec.IntValue OBSIDILITH_EXPERIENCE_DROP;
    private static final ModConfigSpec.BooleanValue OBSIDILITH_SPAWN_PILLAR_ON_DEATH;
    private static final ModConfigSpec.DoubleValue OBSIDILITH_ANVIL_EXPLOSION_STRENGTH;

    private static final ModConfigSpec.DoubleValue GAUNTLET_HEALTH;
    private static final ModConfigSpec.DoubleValue GAUNTLET_ARMOR;
    private static final ModConfigSpec.DoubleValue GAUNTLET_ATTACK;
    private static final ModConfigSpec.DoubleValue GAUNTLET_IDLE_HEALING_PER_TICK;
    private static final ModConfigSpec.IntValue GAUNTLET_EXPERIENCE_DROP;
    private static final ModConfigSpec.BooleanValue GAUNTLET_SPAWN_ANCIENT_DEBRIS_ON_DEATH;
    private static final ModConfigSpec.DoubleValue GAUNTLET_ENERGIZED_PUNCH_EXPLOSION_SIZE;
    private static final ModConfigSpec.DoubleValue GAUNTLET_NORMAL_PUNCH_EXPLOSION_MULTIPLIER;
    private static final ModConfigSpec.DoubleValue GAUNTLET_EYE_DAMAGE_MULTIPLIER;
    private static final ModConfigSpec.DoubleValue GAUNTLET_NON_EYE_DAMAGE_MULTIPLIER;

    private static final ModConfigSpec.DoubleValue VOID_BLOSSOM_HEALTH;
    private static final ModConfigSpec.DoubleValue VOID_BLOSSOM_ARMOR;
    private static final ModConfigSpec.DoubleValue VOID_BLOSSOM_ATTACK;
    private static final ModConfigSpec.DoubleValue VOID_BLOSSOM_IDLE_HEALING_PER_TICK;
    private static final ModConfigSpec.IntValue VOID_BLOSSOM_EXPERIENCE_DROP;

    private static final ModConfigSpec.IntValue GENERAL_TABLE_OF_ELEVATION_RADIUS;

    static {
        ModConfigSpec.Builder builder = new ModConfigSpec.Builder();

        builder.translation("text.autoconfig.bosses_of_mass_destruction.category.Lich").push("Lich");
        LICH_ETERNAL_NIGHTTIME = builder
                .translation("text.autoconfig.bosses_of_mass_destruction.option.lichConfig.eternalNighttime")
                .define("eternalNighttime", true);
        LICH_EXPERIENCE_DROP = builder
                .translation("text.autoconfig.bosses_of_mass_destruction.option.lichConfig.experienceDrop")
                .defineInRange("experienceDrop", 1500, 0, 10000);
        LICH_IDLE_HEALING_PER_TICK = builder
                .translation("text.autoconfig.bosses_of_mass_destruction.option.lichConfig.idleHealingPerTick")
                .defineInRange("idleHealingPerTick", 0.2, 0.0, 10000.0);
        LICH_HEALTH = builder
                .translation("text.autoconfig.bosses_of_mass_destruction.option.lichConfig.health")
                .defineInRange("health", 300.0, 1.0, 1000000.0);
        LICH_FLYING_SPEED = builder
                .translation("text.autoconfig.bosses_of_mass_destruction.option.lichConfig.flyingSpeed")
                .defineInRange("flyingSpeed", 2.4, 0.1, 20.0);
        LICH_MIN_ATTACK_DISTANCE = builder
                .translation("text.autoconfig.bosses_of_mass_destruction.option.lichConfig.minAttackDistance")
                .defineInRange("minAttackDistance", 3.0, 0.0, 64.0);
        LICH_MAX_ATTACK_DISTANCE = builder
                .translation("text.autoconfig.bosses_of_mass_destruction.option.lichConfig.maxAttackDistance")
                .defineInRange("maxAttackDistance", 12.0, 1.0, 128.0);
        LICH_MAX_HEIGHT_ABOVE_TARGET = builder
                .translation("text.autoconfig.bosses_of_mass_destruction.option.lichConfig.maxHeightAboveTarget")
                .defineInRange("maxHeightAboveTarget", 3.5, 0.5, 64.0);
        LICH_MIN_TELEPORT_DISTANCE = builder
                .translation("text.autoconfig.bosses_of_mass_destruction.option.lichConfig.minTeleportDistance")
                .defineInRange("minTeleportDistance", 8.0, 1.0, 64.0);
        LICH_MAX_TELEPORT_DISTANCE = builder
                .translation("text.autoconfig.bosses_of_mass_destruction.option.lichConfig.maxTeleportDistance")
                .defineInRange("maxTeleportDistance", 14.0, 2.0, 128.0);
        LICH_CLOSE_RANGE_TELEPORT_THRESHOLD = builder
                .translation("text.autoconfig.bosses_of_mass_destruction.option.lichConfig.closeRangeTeleportThreshold")
                .defineInRange("closeRangeTeleportThreshold", 2.0, 0.0, 32.0);
        LICH_CLOSE_RANGE_TELEPORT_WEIGHT = builder
                .translation("text.autoconfig.bosses_of_mass_destruction.option.lichConfig.closeRangeTeleportWeight")
                .defineInRange("closeRangeTeleportWeight", 1.5, 0.0, 64.0);

        builder.translation("text.autoconfig.bosses_of_mass_destruction.option.lichConfig.missile").push("missile");
        LICH_MISSILE_EFFECT_ID = builder
                .translation("text.autoconfig.bosses_of_mass_destruction.option.lichConfig.missile.mobEffectId")
                .define("mobEffectId", "minecraft:slowness", o -> o instanceof String s && !s.isBlank());
        LICH_MISSILE_EFFECT_DURATION = builder
                .translation("text.autoconfig.bosses_of_mass_destruction.option.lichConfig.missile.mobEffectDuration")
                .defineInRange("mobEffectDuration", 100, 0, 1000);
        LICH_MISSILE_EFFECT_AMPLIFIER = builder
                .translation("text.autoconfig.bosses_of_mass_destruction.option.lichConfig.missile.mobEffectAmplifier")
                .defineInRange("mobEffectAmplifier", 2, 0, 4);
        LICH_MISSILE_DAMAGE = builder
                .translation("text.autoconfig.bosses_of_mass_destruction.option.lichConfig.missile.damage")
                .defineInRange("damage", 9.0, 0.0, 100000.0);
        builder.pop();

        builder.translation("text.autoconfig.bosses_of_mass_destruction.option.lichConfig.comet").push("comet");
        LICH_COMET_EXPLOSION_STRENGTH = builder
                .translation("text.autoconfig.bosses_of_mass_destruction.option.lichConfig.comet.explosionStrength")
                .defineInRange("explosionStrength", 4.0, 0.0, 100.0);
        LICH_COMET_DESTROYS_BLOCKS = builder
                .translation("text.autoconfig.bosses_of_mass_destruction.option.lichConfig.comet.destroysBlocks")
                .define("destroysBlocks", false);
        builder.pop();

        builder.translation("text.autoconfig.bosses_of_mass_destruction.option.lichConfig.summonMechanic").push("summonMechanic");
        LICH_SUMMON_ENABLED = builder
                .translation("text.autoconfig.bosses_of_mass_destruction.option.lichConfig.summonMechanic.isEnabled")
                .define("isEnabled", true);
        LICH_SUMMON_ENTITIES = builder
                .translation("text.autoconfig.bosses_of_mass_destruction.option.lichConfig.summonMechanic.entitiesThatCountToSummonCounter")
                .defineListAllowEmpty("entitiesThatCountToSummonCounter", LichConfig.DEFAULT_SUMMON_ENTITIES, () -> "minecraft:zombie", o -> o instanceof String s && !s.isBlank());
        LICH_SUMMON_NUM_KILLS = builder
                .translation("text.autoconfig.bosses_of_mass_destruction.option.lichConfig.summonMechanic.numEntitiesKilledToDropSoulStar")
                .defineInRange("numEntitiesKilledToDropSoulStar", 50, 1, 1000);
        builder.pop();
        builder.pop();

        builder.translation("text.autoconfig.bosses_of_mass_destruction.category.Obsidilith").push("Obsidilith");
        OBSIDILITH_HEALTH = builder
                .translation("text.autoconfig.bosses_of_mass_destruction.option.obsidilithConfig.health")
                .defineInRange("health", 300.0, 1.0, 1000000.0);
        OBSIDILITH_ARMOR = builder
                .translation("text.autoconfig.bosses_of_mass_destruction.option.obsidilithConfig.armor")
                .defineInRange("armor", 14.0, 0.0, 1000.0);
        OBSIDILITH_ATTACK = builder
                .translation("text.autoconfig.bosses_of_mass_destruction.option.obsidilithConfig.attack")
                .defineInRange("attack", 16.0, 0.0, 100000.0);
        OBSIDILITH_IDLE_HEALING_PER_TICK = builder
                .translation("text.autoconfig.bosses_of_mass_destruction.option.obsidilithConfig.idleHealingPerTick")
                .defineInRange("idleHealingPerTick", 0.5, 0.0, 10000.0);
        OBSIDILITH_EXPERIENCE_DROP = builder
                .translation("text.autoconfig.bosses_of_mass_destruction.option.obsidilithConfig.experienceDrop")
                .defineInRange("experienceDrop", 1000, 0, 10000);
        OBSIDILITH_SPAWN_PILLAR_ON_DEATH = builder
                .translation("text.autoconfig.bosses_of_mass_destruction.option.obsidilithConfig.spawnPillarOnDeath")
                .define("spawnPillarOnDeath", true);
        OBSIDILITH_ANVIL_EXPLOSION_STRENGTH = builder
                .translation("text.autoconfig.bosses_of_mass_destruction.option.obsidilithConfig.anvilAttackExplosionStrength")
                .defineInRange("anvilAttackExplosionStrength", 4.0, 0.0, 100.0);
        builder.pop();

        builder.translation("text.autoconfig.bosses_of_mass_destruction.category.Gauntlet").push("Gauntlet");
        GAUNTLET_HEALTH = builder
                .translation("text.autoconfig.bosses_of_mass_destruction.option.gauntletConfig.health")
                .defineInRange("health", 250.0, 1.0, 1000000.0);
        GAUNTLET_ARMOR = builder
                .translation("text.autoconfig.bosses_of_mass_destruction.option.gauntletConfig.armor")
                .defineInRange("armor", 8.0, 0.0, 1000.0);
        GAUNTLET_ATTACK = builder
                .translation("text.autoconfig.bosses_of_mass_destruction.option.gauntletConfig.attack")
                .defineInRange("attack", 16.0, 0.0, 100000.0);
        GAUNTLET_IDLE_HEALING_PER_TICK = builder
                .translation("text.autoconfig.bosses_of_mass_destruction.option.gauntletConfig.idleHealingPerTick")
                .defineInRange("idleHealingPerTick", 0.5, 0.0, 10000.0);
        GAUNTLET_EXPERIENCE_DROP = builder
                .translation("text.autoconfig.bosses_of_mass_destruction.option.gauntletConfig.experienceDrop")
                .defineInRange("experienceDrop", 1000, 0, 10000);
        GAUNTLET_SPAWN_ANCIENT_DEBRIS_ON_DEATH = builder
                .translation("text.autoconfig.bosses_of_mass_destruction.option.gauntletConfig.spawnAncientDebrisOnDeath")
                .define("spawnAncientDebrisOnDeath", true);
        GAUNTLET_ENERGIZED_PUNCH_EXPLOSION_SIZE = builder
                .translation("text.autoconfig.bosses_of_mass_destruction.option.gauntletConfig.energizedPunchExplosionSize")
                .defineInRange("energizedPunchExplosionSize", 4.5, 0.0, 100.0);
        GAUNTLET_NORMAL_PUNCH_EXPLOSION_MULTIPLIER = builder
                .translation("text.autoconfig.bosses_of_mass_destruction.option.gauntletConfig.normalPunchExplosionMultiplier")
                .defineInRange("normalPunchExplosionMultiplier", 1.5, 0.0, 100.0);
        GAUNTLET_EYE_DAMAGE_MULTIPLIER = builder
                .translation("text.autoconfig.bosses_of_mass_destruction.option.gauntletConfig.eyeDamageMultiplier")
                .defineInRange("eyeDamageMultiplier", 2.0, 0.0, 100.0);
        GAUNTLET_NON_EYE_DAMAGE_MULTIPLIER = builder
                .translation("text.autoconfig.bosses_of_mass_destruction.option.gauntletConfig.nonEyeDamageMultiplier")
                .defineInRange("nonEyeDamageMultiplier", 0.5, 0.0, 100.0);
        builder.pop();

        builder.translation("text.autoconfig.bosses_of_mass_destruction.category.VoidBlossom").push("VoidBlossom");
        VOID_BLOSSOM_HEALTH = builder
                .translation("text.autoconfig.bosses_of_mass_destruction.option.voidBlossomConfig.health")
                .defineInRange("health", 350.0, 1.0, 1000000.0);
        VOID_BLOSSOM_ARMOR = builder
                .translation("text.autoconfig.bosses_of_mass_destruction.option.voidBlossomConfig.armor")
                .defineInRange("armor", 4.0, 0.0, 1000.0);
        VOID_BLOSSOM_ATTACK = builder
                .translation("text.autoconfig.bosses_of_mass_destruction.option.voidBlossomConfig.attack")
                .defineInRange("attack", 12.0, 0.0, 100000.0);
        VOID_BLOSSOM_IDLE_HEALING_PER_TICK = builder
                .translation("text.autoconfig.bosses_of_mass_destruction.option.voidBlossomConfig.idleHealingPerTick")
                .defineInRange("idleHealingPerTick", 0.5, 0.0, 10000.0);
        VOID_BLOSSOM_EXPERIENCE_DROP = builder
                .translation("text.autoconfig.bosses_of_mass_destruction.option.voidBlossomConfig.experienceDrop")
                .defineInRange("experienceDrop", 1000, 0, 10000);
        builder.pop();

        builder.translation("text.autoconfig.bosses_of_mass_destruction.category.General").push("General");
        GENERAL_TABLE_OF_ELEVATION_RADIUS = builder
                .translation("text.autoconfig.bosses_of_mass_destruction.option.generalConfig.tableOfElevationRadius")
                .defineInRange("tableOfElevationRadius", 3, 1, 32);
        builder.pop();

        SPEC = builder.build();
        INSTANCE.postInit();
    }

    public LichConfig lichConfig = new LichConfig();
    public ObsidilithConfig obsidilithConfig = new ObsidilithConfig();
    public GauntletConfig gauntletConfig = new GauntletConfig();
    public VoidBlossomConfig voidBlossomConfig = new VoidBlossomConfig();
    public GeneralConfig generalConfig = new GeneralConfig();

    public void postInit() {
        List<String> entities = lichConfig.summonMechanic.entitiesThatCountToSummonCounter;
        if (entities == null) {
            lichConfig.summonMechanic.entitiesThatCountToSummonCounter = new ArrayList<>(LichConfig.DEFAULT_SUMMON_ENTITIES);
        } else {
            lichConfig.summonMechanic.entitiesThatCountToSummonCounter = new ArrayList<>(new LinkedHashSet<>(entities));
        }
    }

    public static void sync() {
        if (!SPEC.isLoaded()) {
            return;
        }
        BMDConfig cfg = INSTANCE;

        cfg.lichConfig.eternalNighttime = LICH_ETERNAL_NIGHTTIME.get();
        cfg.lichConfig.experienceDrop = LICH_EXPERIENCE_DROP.get();
        cfg.lichConfig.idleHealingPerTick = LICH_IDLE_HEALING_PER_TICK.get().floatValue();
        cfg.lichConfig.health = LICH_HEALTH.get();
        cfg.lichConfig.flyingSpeed = LICH_FLYING_SPEED.get();
        cfg.lichConfig.minAttackDistance = LICH_MIN_ATTACK_DISTANCE.get();
        cfg.lichConfig.maxAttackDistance = Math.max(cfg.lichConfig.minAttackDistance + 1.0, LICH_MAX_ATTACK_DISTANCE.get());
        cfg.lichConfig.maxHeightAboveTarget = LICH_MAX_HEIGHT_ABOVE_TARGET.get();
        cfg.lichConfig.minTeleportDistance = LICH_MIN_TELEPORT_DISTANCE.get();
        cfg.lichConfig.maxTeleportDistance = Math.max(cfg.lichConfig.minTeleportDistance + 1.0, LICH_MAX_TELEPORT_DISTANCE.get());
        cfg.lichConfig.closeRangeTeleportThreshold = LICH_CLOSE_RANGE_TELEPORT_THRESHOLD.get();
        cfg.lichConfig.closeRangeTeleportWeight = LICH_CLOSE_RANGE_TELEPORT_WEIGHT.get();
        cfg.lichConfig.missile.mobEffectId = LICH_MISSILE_EFFECT_ID.get();
        cfg.lichConfig.missile.mobEffectDuration = LICH_MISSILE_EFFECT_DURATION.get();
        cfg.lichConfig.missile.mobEffectAmplifier = LICH_MISSILE_EFFECT_AMPLIFIER.get();
        cfg.lichConfig.missile.damage = LICH_MISSILE_DAMAGE.get();
        cfg.lichConfig.comet.explosionStrength = LICH_COMET_EXPLOSION_STRENGTH.get().floatValue();
        cfg.lichConfig.comet.destroysBlocks = LICH_COMET_DESTROYS_BLOCKS.get();
        cfg.lichConfig.summonMechanic.isEnabled = LICH_SUMMON_ENABLED.get();
        cfg.lichConfig.summonMechanic.entitiesThatCountToSummonCounter = new ArrayList<>(new LinkedHashSet<>(LICH_SUMMON_ENTITIES.get()));
        cfg.lichConfig.summonMechanic.numEntitiesKilledToDropSoulStar = LICH_SUMMON_NUM_KILLS.get();

        cfg.obsidilithConfig.health = OBSIDILITH_HEALTH.get();
        cfg.obsidilithConfig.armor = OBSIDILITH_ARMOR.get();
        cfg.obsidilithConfig.attack = OBSIDILITH_ATTACK.get();
        cfg.obsidilithConfig.idleHealingPerTick = OBSIDILITH_IDLE_HEALING_PER_TICK.get().floatValue();
        cfg.obsidilithConfig.experienceDrop = OBSIDILITH_EXPERIENCE_DROP.get();
        cfg.obsidilithConfig.spawnPillarOnDeath = OBSIDILITH_SPAWN_PILLAR_ON_DEATH.get();
        cfg.obsidilithConfig.anvilAttackExplosionStrength = OBSIDILITH_ANVIL_EXPLOSION_STRENGTH.get().floatValue();

        cfg.gauntletConfig.health = GAUNTLET_HEALTH.get();
        cfg.gauntletConfig.armor = GAUNTLET_ARMOR.get();
        cfg.gauntletConfig.attack = GAUNTLET_ATTACK.get();
        cfg.gauntletConfig.idleHealingPerTick = GAUNTLET_IDLE_HEALING_PER_TICK.get().floatValue();
        cfg.gauntletConfig.experienceDrop = GAUNTLET_EXPERIENCE_DROP.get();
        cfg.gauntletConfig.spawnAncientDebrisOnDeath = GAUNTLET_SPAWN_ANCIENT_DEBRIS_ON_DEATH.get();
        cfg.gauntletConfig.energizedPunchExplosionSize = GAUNTLET_ENERGIZED_PUNCH_EXPLOSION_SIZE.get();
        cfg.gauntletConfig.normalPunchExplosionMultiplier = GAUNTLET_NORMAL_PUNCH_EXPLOSION_MULTIPLIER.get();
        cfg.gauntletConfig.eyeDamageMultiplier = GAUNTLET_EYE_DAMAGE_MULTIPLIER.get();
        cfg.gauntletConfig.nonEyeDamageMultiplier = GAUNTLET_NON_EYE_DAMAGE_MULTIPLIER.get();

        cfg.voidBlossomConfig.health = VOID_BLOSSOM_HEALTH.get();
        cfg.voidBlossomConfig.armor = VOID_BLOSSOM_ARMOR.get();
        cfg.voidBlossomConfig.attack = VOID_BLOSSOM_ATTACK.get();
        cfg.voidBlossomConfig.idleHealingPerTick = VOID_BLOSSOM_IDLE_HEALING_PER_TICK.get().floatValue();
        cfg.voidBlossomConfig.experienceDrop = VOID_BLOSSOM_EXPERIENCE_DROP.get();

        cfg.generalConfig.tableOfElevationRadius = GENERAL_TABLE_OF_ELEVATION_RADIUS.get();
        cfg.postInit();
    }

    public static void onConfigLoading(ModConfigEvent.Loading event) {
        if (event.getConfig().getSpec() == SPEC) {
            sync();
        }
    }

    public static void onConfigReloading(ModConfigEvent.Reloading event) {
        if (event.getConfig().getSpec() == SPEC) {
            sync();
        }
    }
}
