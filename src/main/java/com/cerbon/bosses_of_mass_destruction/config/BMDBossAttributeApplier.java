package com.cerbon.bosses_of_mass_destruction.config;

import com.cerbon.bosses_of_mass_destruction.entity.custom.gauntlet.GauntletEntity;
import com.cerbon.bosses_of_mass_destruction.entity.custom.lich.LichEntity;
import com.cerbon.bosses_of_mass_destruction.entity.custom.obsidilith.ObsidilithEntity;
import com.cerbon.bosses_of_mass_destruction.entity.custom.void_blossom.VoidBlossomEntity;
import com.cerbon.bosses_of_mass_destruction.entity.util.BaseEntity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.AttributeInstance;
import net.minecraft.world.entity.ai.attributes.Attributes;
import org.jetbrains.annotations.Nullable;

public final class BMDBossAttributeApplier {
    public static final String NBT_KEY = "bmd_config_attributes_applied";

    private BMDBossAttributeApplier() {
    }

    public static void applyOnce(BaseEntity entity) {
        BMDConfig cfg = BMDConfig.INSTANCE;
        if (entity instanceof LichEntity) {
            applyAttributes(entity, cfg.lichConfig.health, cfg.lichConfig.missile.damage, null);
            AttributeInstance flyingAttr = entity.getAttribute(Attributes.FLYING_SPEED);
            if (flyingAttr != null) {
                flyingAttr.setBaseValue(cfg.lichConfig.flyingSpeed);
            }
        } else if (entity instanceof ObsidilithEntity) {
            applyAttributes(entity, cfg.obsidilithConfig.health, cfg.obsidilithConfig.attack, cfg.obsidilithConfig.armor);
        } else if (entity instanceof GauntletEntity) {
            applyAttributes(entity, cfg.gauntletConfig.health, cfg.gauntletConfig.attack, cfg.gauntletConfig.armor);
        } else if (entity instanceof VoidBlossomEntity) {
            applyAttributes(entity, cfg.voidBlossomConfig.health, cfg.voidBlossomConfig.attack, cfg.voidBlossomConfig.armor);
        }
    }

    public static void applyAttributes(LivingEntity entity, double maxHealth, double attackDamage, @Nullable Double armor) {
        AttributeInstance healthAttr = entity.getAttribute(Attributes.MAX_HEALTH);
        if (healthAttr != null) {
            boolean wasAtFullHealth = entity.getHealth() >= entity.getMaxHealth() - 0.001f;
            healthAttr.setBaseValue(maxHealth);
            if (wasAtFullHealth || entity.getHealth() > entity.getMaxHealth()) {
                entity.setHealth(entity.getMaxHealth());
            }
        }

        AttributeInstance attackAttr = entity.getAttribute(Attributes.ATTACK_DAMAGE);
        if (attackAttr != null) {
            attackAttr.setBaseValue(attackDamage);
        }

        if (armor != null) {
            AttributeInstance armorAttr = entity.getAttribute(Attributes.ARMOR);
            if (armorAttr != null) {
                armorAttr.setBaseValue(armor);
            }
        }
    }
}
