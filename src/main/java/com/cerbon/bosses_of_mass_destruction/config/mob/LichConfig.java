package com.cerbon.bosses_of_mass_destruction.config.mob;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class LichConfig {
    public static final List<String> DEFAULT_SUMMON_ENTITIES = Arrays.asList(
            "minecraft:zombie",
            "minecraft:skeleton",
            "minecraft:drowned",
            "minecraft:giant",
            "minecraft:husk",
            "minecraft:phantom",
            "minecraft:skeleton_horse",
            "minecraft:stray",
            "minecraft:wither",
            "minecraft:wither_skeleton",
            "minecraft:zoglin",
            "minecraft:zombie_horse",
            "minecraft:zombie_villager",
            "minecraft:zombified_piglin"
    );

    public boolean eternalNighttime = true;
    public int experienceDrop = 1500;
    public float idleHealingPerTick = 0.2f;
    public double health = 300.0;
    public double flyingSpeed = 2.4;
    public double minAttackDistance = 3.0;
    public double maxAttackDistance = 12.0;
    public double maxHeightAboveTarget = 3.5;
    public double minTeleportDistance = 8.0;
    public double maxTeleportDistance = 14.0;
    public double closeRangeTeleportThreshold = 2.0;
    public double closeRangeTeleportWeight = 1.5;
    public Missile missile = new Missile();
    public Comet comet = new Comet();
    public SummonMechanic summonMechanic = new SummonMechanic();

    public static class Missile {
        public String mobEffectId = "minecraft:slowness";
        public int mobEffectDuration = 100;
        public int mobEffectAmplifier = 2;
        public double damage = 9.0;
    }

    public static class Comet {
        public float explosionStrength = 4.0f;
        public boolean destroysBlocks = false;
    }

    public static class SummonMechanic {
        public boolean isEnabled = true;
        public List<String> entitiesThatCountToSummonCounter = new ArrayList<>(DEFAULT_SUMMON_ENTITIES);
        public int numEntitiesKilledToDropSoulStar = 50;
    }
}
