package com.cerbon.bosses_of_mass_destruction.config;

import com.cerbon.bosses_of_mass_destruction.config.mob.GauntletConfig;
import com.cerbon.bosses_of_mass_destruction.config.mob.LichConfig;
import com.cerbon.bosses_of_mass_destruction.config.mob.ObsidilithConfig;
import com.cerbon.bosses_of_mass_destruction.config.mob.VoidBlossomConfig;
import com.cerbon.bosses_of_mass_destruction.util.BMDConstants;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import net.fabricmc.loader.api.FabricLoader;

import java.io.IOException;
import java.io.Reader;
import java.io.Writer;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;

/**
 * Fabric 原生 JSON 配置管理器（零额外前置，完整保留全部 43 项 Boss 与通用参数及范围校验）
 */
public class BMDConfig {
    public static final BMDConfig INSTANCE = new BMDConfig();
    private static final Gson GSON = new GsonBuilder().setPrettyPrinting().disableHtmlEscaping().create();
    private static final String FILE_NAME = BMDConstants.MOD_ID + ".json";

    public LichConfig lichConfig = new LichConfig();
    public ObsidilithConfig obsidilithConfig = new ObsidilithConfig();
    public GauntletConfig gauntletConfig = new GauntletConfig();
    public VoidBlossomConfig voidBlossomConfig = new VoidBlossomConfig();
    public GeneralConfig generalConfig = new GeneralConfig();

    static {
        INSTANCE.postInit();
    }

    public static Path getConfigPath() {
        return FabricLoader.getInstance().getConfigDir().resolve(FILE_NAME);
    }

    /**
     * 从配置文件读取并原地同步到 INSTANCE（不替换子配置对象引用，保证既有实体与计数器实时生效）
     */
    public static void load() {
        Path path = getConfigPath();
        if (Files.exists(path)) {
            try (Reader reader = Files.newBufferedReader(path, StandardCharsets.UTF_8)) {
                BMDConfig loaded = GSON.fromJson(reader, BMDConfig.class);
                if (loaded != null) {
                    applyFrom(loaded);
                }
            } catch (Exception e) {
                BMDConstants.LOGGER.error("Failed to load config file {}, falling back to defaults", path, e);
            }
        }
        INSTANCE.clampAndNormalize();
        save();
    }

    /**
     * 归一化并写回 JSON 配置文件，确保新增配置项自动补全到磁盘
     */
    public static void save() {
        INSTANCE.clampAndNormalize();
        Path path = getConfigPath();
        try {
            Files.createDirectories(path.getParent());
            try (Writer writer = Files.newBufferedWriter(path, StandardCharsets.UTF_8)) {
                GSON.toJson(INSTANCE, writer);
            }
        } catch (IOException e) {
            BMDConstants.LOGGER.error("Failed to save config file {}", path, e);
        }
    }

    /**
     * 将全部配置恢复为默认值并写回磁盘
     */
    public static void resetDefaults() {
        applyFrom(new BMDConfig());
        save();
    }

    private static void applyFrom(BMDConfig src) {
        BMDConfig dst = INSTANCE;

        if (src.lichConfig != null) {
            dst.lichConfig.eternalNighttime = src.lichConfig.eternalNighttime;
            dst.lichConfig.experienceDrop = src.lichConfig.experienceDrop;
            dst.lichConfig.idleHealingPerTick = src.lichConfig.idleHealingPerTick;
            dst.lichConfig.health = src.lichConfig.health;
            dst.lichConfig.flyingSpeed = src.lichConfig.flyingSpeed;
            dst.lichConfig.minAttackDistance = src.lichConfig.minAttackDistance;
            dst.lichConfig.maxAttackDistance = src.lichConfig.maxAttackDistance;
            dst.lichConfig.maxHeightAboveTarget = src.lichConfig.maxHeightAboveTarget;
            dst.lichConfig.minTeleportDistance = src.lichConfig.minTeleportDistance;
            dst.lichConfig.maxTeleportDistance = src.lichConfig.maxTeleportDistance;
            dst.lichConfig.closeRangeTeleportThreshold = src.lichConfig.closeRangeTeleportThreshold;
            dst.lichConfig.closeRangeTeleportWeight = src.lichConfig.closeRangeTeleportWeight;
            if (src.lichConfig.missile != null) {
                dst.lichConfig.missile.mobEffectId = src.lichConfig.missile.mobEffectId;
                dst.lichConfig.missile.mobEffectDuration = src.lichConfig.missile.mobEffectDuration;
                dst.lichConfig.missile.mobEffectAmplifier = src.lichConfig.missile.mobEffectAmplifier;
                dst.lichConfig.missile.damage = src.lichConfig.missile.damage;
            }
            if (src.lichConfig.comet != null) {
                dst.lichConfig.comet.explosionStrength = src.lichConfig.comet.explosionStrength;
                dst.lichConfig.comet.destroysBlocks = src.lichConfig.comet.destroysBlocks;
            }
            if (src.lichConfig.summonMechanic != null) {
                dst.lichConfig.summonMechanic.isEnabled = src.lichConfig.summonMechanic.isEnabled;
                dst.lichConfig.summonMechanic.entitiesThatCountToSummonCounter = src.lichConfig.summonMechanic.entitiesThatCountToSummonCounter;
                dst.lichConfig.summonMechanic.numEntitiesKilledToDropSoulStar = src.lichConfig.summonMechanic.numEntitiesKilledToDropSoulStar;
            }
        }

        if (src.obsidilithConfig != null) {
            dst.obsidilithConfig.health = src.obsidilithConfig.health;
            dst.obsidilithConfig.armor = src.obsidilithConfig.armor;
            dst.obsidilithConfig.attack = src.obsidilithConfig.attack;
            dst.obsidilithConfig.idleHealingPerTick = src.obsidilithConfig.idleHealingPerTick;
            dst.obsidilithConfig.experienceDrop = src.obsidilithConfig.experienceDrop;
            dst.obsidilithConfig.spawnPillarOnDeath = src.obsidilithConfig.spawnPillarOnDeath;
            dst.obsidilithConfig.anvilAttackExplosionStrength = src.obsidilithConfig.anvilAttackExplosionStrength;
        }

        if (src.gauntletConfig != null) {
            dst.gauntletConfig.health = src.gauntletConfig.health;
            dst.gauntletConfig.armor = src.gauntletConfig.armor;
            dst.gauntletConfig.attack = src.gauntletConfig.attack;
            dst.gauntletConfig.idleHealingPerTick = src.gauntletConfig.idleHealingPerTick;
            dst.gauntletConfig.experienceDrop = src.gauntletConfig.experienceDrop;
            dst.gauntletConfig.spawnAncientDebrisOnDeath = src.gauntletConfig.spawnAncientDebrisOnDeath;
            dst.gauntletConfig.energizedPunchExplosionSize = src.gauntletConfig.energizedPunchExplosionSize;
            dst.gauntletConfig.normalPunchExplosionMultiplier = src.gauntletConfig.normalPunchExplosionMultiplier;
            dst.gauntletConfig.eyeDamageMultiplier = src.gauntletConfig.eyeDamageMultiplier;
            dst.gauntletConfig.nonEyeDamageMultiplier = src.gauntletConfig.nonEyeDamageMultiplier;
        }

        if (src.voidBlossomConfig != null) {
            dst.voidBlossomConfig.health = src.voidBlossomConfig.health;
            dst.voidBlossomConfig.armor = src.voidBlossomConfig.armor;
            dst.voidBlossomConfig.attack = src.voidBlossomConfig.attack;
            dst.voidBlossomConfig.idleHealingPerTick = src.voidBlossomConfig.idleHealingPerTick;
            dst.voidBlossomConfig.experienceDrop = src.voidBlossomConfig.experienceDrop;
        }

        if (src.generalConfig != null) {
            dst.generalConfig.tableOfElevationRadius = src.generalConfig.tableOfElevationRadius;
        }
    }

    public void clampAndNormalize() {
        if (lichConfig == null) lichConfig = new LichConfig();
        if (lichConfig.missile == null) lichConfig.missile = new LichConfig.Missile();
        if (lichConfig.comet == null) lichConfig.comet = new LichConfig.Comet();
        if (lichConfig.summonMechanic == null) lichConfig.summonMechanic = new LichConfig.SummonMechanic();
        if (obsidilithConfig == null) obsidilithConfig = new ObsidilithConfig();
        if (gauntletConfig == null) gauntletConfig = new GauntletConfig();
        if (voidBlossomConfig == null) voidBlossomConfig = new VoidBlossomConfig();
        if (generalConfig == null) generalConfig = new GeneralConfig();

        lichConfig.experienceDrop = clampInt(lichConfig.experienceDrop, 0, 10000);
        lichConfig.idleHealingPerTick = clampFloat(lichConfig.idleHealingPerTick, 0.0f, 10000.0f);
        lichConfig.health = clampDouble(lichConfig.health, 1.0, 1000000.0);
        lichConfig.flyingSpeed = clampDouble(lichConfig.flyingSpeed, 0.1, 20.0);
        lichConfig.minAttackDistance = clampDouble(lichConfig.minAttackDistance, 0.0, 64.0);
        lichConfig.maxAttackDistance = Math.max(lichConfig.minAttackDistance + 1.0, clampDouble(lichConfig.maxAttackDistance, 1.0, 128.0));
        lichConfig.maxHeightAboveTarget = clampDouble(lichConfig.maxHeightAboveTarget, 0.5, 64.0);
        lichConfig.minTeleportDistance = clampDouble(lichConfig.minTeleportDistance, 1.0, 64.0);
        lichConfig.maxTeleportDistance = Math.max(lichConfig.minTeleportDistance + 1.0, clampDouble(lichConfig.maxTeleportDistance, 2.0, 128.0));
        lichConfig.closeRangeTeleportThreshold = clampDouble(lichConfig.closeRangeTeleportThreshold, 0.0, 32.0);
        lichConfig.closeRangeTeleportWeight = clampDouble(lichConfig.closeRangeTeleportWeight, 0.0, 64.0);

        if (lichConfig.missile.mobEffectId == null || lichConfig.missile.mobEffectId.isBlank()) {
            lichConfig.missile.mobEffectId = "minecraft:slowness";
        }
        lichConfig.missile.mobEffectDuration = clampInt(lichConfig.missile.mobEffectDuration, 0, 1000);
        lichConfig.missile.mobEffectAmplifier = clampInt(lichConfig.missile.mobEffectAmplifier, 0, 4);
        lichConfig.missile.damage = clampDouble(lichConfig.missile.damage, 0.0, 100000.0);

        lichConfig.comet.explosionStrength = clampFloat(lichConfig.comet.explosionStrength, 0.0f, 100.0f);
        lichConfig.summonMechanic.numEntitiesKilledToDropSoulStar = clampInt(lichConfig.summonMechanic.numEntitiesKilledToDropSoulStar, 1, 1000);

        obsidilithConfig.health = clampDouble(obsidilithConfig.health, 1.0, 1000000.0);
        obsidilithConfig.armor = clampDouble(obsidilithConfig.armor, 0.0, 1000.0);
        obsidilithConfig.attack = clampDouble(obsidilithConfig.attack, 0.0, 100000.0);
        obsidilithConfig.idleHealingPerTick = clampFloat(obsidilithConfig.idleHealingPerTick, 0.0f, 10000.0f);
        obsidilithConfig.experienceDrop = clampInt(obsidilithConfig.experienceDrop, 0, 10000);
        obsidilithConfig.anvilAttackExplosionStrength = clampFloat(obsidilithConfig.anvilAttackExplosionStrength, 0.0f, 100.0f);

        gauntletConfig.health = clampDouble(gauntletConfig.health, 1.0, 1000000.0);
        gauntletConfig.armor = clampDouble(gauntletConfig.armor, 0.0, 1000.0);
        gauntletConfig.attack = clampDouble(gauntletConfig.attack, 0.0, 100000.0);
        gauntletConfig.idleHealingPerTick = clampFloat(gauntletConfig.idleHealingPerTick, 0.0f, 10000.0f);
        gauntletConfig.experienceDrop = clampInt(gauntletConfig.experienceDrop, 0, 10000);
        gauntletConfig.energizedPunchExplosionSize = clampDouble(gauntletConfig.energizedPunchExplosionSize, 0.0, 100.0);
        gauntletConfig.normalPunchExplosionMultiplier = clampDouble(gauntletConfig.normalPunchExplosionMultiplier, 0.0, 100.0);
        gauntletConfig.eyeDamageMultiplier = clampDouble(gauntletConfig.eyeDamageMultiplier, 0.0, 100.0);
        gauntletConfig.nonEyeDamageMultiplier = clampDouble(gauntletConfig.nonEyeDamageMultiplier, 0.0, 100.0);

        voidBlossomConfig.health = clampDouble(voidBlossomConfig.health, 1.0, 1000000.0);
        voidBlossomConfig.armor = clampDouble(voidBlossomConfig.armor, 0.0, 1000.0);
        voidBlossomConfig.attack = clampDouble(voidBlossomConfig.attack, 0.0, 100000.0);
        voidBlossomConfig.idleHealingPerTick = clampFloat(voidBlossomConfig.idleHealingPerTick, 0.0f, 10000.0f);
        voidBlossomConfig.experienceDrop = clampInt(voidBlossomConfig.experienceDrop, 0, 10000);

        generalConfig.tableOfElevationRadius = clampInt(generalConfig.tableOfElevationRadius, 1, 32);

        postInit();
    }

    public void postInit() {
        List<String> entities = lichConfig.summonMechanic.entitiesThatCountToSummonCounter;
        if (entities == null) {
            lichConfig.summonMechanic.entitiesThatCountToSummonCounter = new ArrayList<>(LichConfig.DEFAULT_SUMMON_ENTITIES);
        } else {
            LinkedHashSet<String> cleaned = new LinkedHashSet<>();
            for (String entry : entities) {
                if (entry != null && !entry.isBlank()) {
                    cleaned.add(entry.trim());
                }
            }
            lichConfig.summonMechanic.entitiesThatCountToSummonCounter = new ArrayList<>(cleaned);
        }
    }

    private static int clampInt(int value, int min, int max) {
        return Math.max(min, Math.min(max, value));
    }

    private static double clampDouble(double value, double min, double max) {
        if (Double.isNaN(value) || Double.isInfinite(value)) {
            return min;
        }
        return Math.max(min, Math.min(max, value));
    }

    private static float clampFloat(float value, float min, float max) {
        if (Float.isNaN(value) || Float.isInfinite(value)) {
            return min;
        }
        return Math.max(min, Math.min(max, value));
    }
}
