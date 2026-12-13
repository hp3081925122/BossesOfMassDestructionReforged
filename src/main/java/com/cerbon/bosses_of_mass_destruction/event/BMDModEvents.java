package com.cerbon.bosses_of_mass_destruction.event;

import com.cerbon.bosses_of_mass_destruction.block.BMDBlocks;
import com.cerbon.bosses_of_mass_destruction.config.BMDConfig;
import com.cerbon.bosses_of_mass_destruction.entity.BMDEntities;
import com.cerbon.bosses_of_mass_destruction.item.BMDCreativeModeTabs;
import com.cerbon.bosses_of_mass_destruction.item.BMDItems;
import net.fabricmc.fabric.api.creativetab.v1.CreativeModeTabEvents;
import net.fabricmc.fabric.api.object.builder.v1.entity.FabricDefaultAttributeRegistry;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.item.CreativeModeTab;

public final class BMDModEvents {
    private BMDModEvents() {
    }

    public static void register() {
        registerCreativeTabContents();
        registerAttributes();
    }

    private static void registerCreativeTabContents() {
        ResourceKey<CreativeModeTab> tabKey = ResourceKey.create(
                Registries.CREATIVE_MODE_TAB,
                BMDCreativeModeTabs.BOSSES_OF_MASS_DESTRUCTION.getId()
        );
        CreativeModeTabEvents.modifyOutputEvent(tabKey).register(output -> {
            output.accept(BMDItems.MOB_WARD.get());
            output.accept(BMDBlocks.MONOLITH_BLOCK.get());
            output.accept(BMDBlocks.LEVITATION_BLOCK.get());
            output.accept(BMDBlocks.VOID_LILY_BLOCK.get());
            output.accept(BMDItems.SOUL_STAR.get());
            output.accept(BMDItems.ANCIENT_ANIMA.get());
            output.accept(BMDItems.BLAZING_EYE.get());
            output.accept(BMDItems.OBSIDIAN_HEART.get());
            output.accept(BMDItems.EARTHDIVE_SPEAR.get());
            output.accept(BMDItems.VOID_THORN.get());
            output.accept(BMDItems.CRYSTAL_FRUIT.get());
            output.accept(BMDItems.CHARGED_ENDER_PEARL.get());
            output.accept(BMDItems.BRIMSTONE_NECTAR.get());
        });
    }

    private static void registerAttributes() {
        BMDConfig cfg = BMDConfig.INSTANCE;
        FabricDefaultAttributeRegistry.register(BMDEntities.LICH.get(), Mob.createMobAttributes()
                .add(Attributes.FLYING_SPEED, cfg.lichConfig.flyingSpeed)
                .add(Attributes.MAX_HEALTH, cfg.lichConfig.health)
                .add(Attributes.FOLLOW_RANGE, 64.0)
                .add(Attributes.ATTACK_DAMAGE, cfg.lichConfig.missile.damage));

        FabricDefaultAttributeRegistry.register(BMDEntities.OBSIDILITH.get(), Mob.createMobAttributes()
                .add(Attributes.MAX_HEALTH, cfg.obsidilithConfig.health)
                .add(Attributes.FOLLOW_RANGE, 32.0)
                .add(Attributes.ATTACK_DAMAGE, cfg.obsidilithConfig.attack)
                .add(Attributes.KNOCKBACK_RESISTANCE, 10.0)
                .add(Attributes.ARMOR, cfg.obsidilithConfig.armor));

        FabricDefaultAttributeRegistry.register(BMDEntities.GAUNTLET.get(), Mob.createMobAttributes()
                .add(Attributes.FLYING_SPEED, 4.0)
                .add(Attributes.FOLLOW_RANGE, 48.0)
                .add(Attributes.MAX_HEALTH, cfg.gauntletConfig.health)
                .add(Attributes.KNOCKBACK_RESISTANCE, 10.0)
                .add(Attributes.ATTACK_DAMAGE, cfg.gauntletConfig.attack)
                .add(Attributes.ARMOR, cfg.gauntletConfig.armor));

        FabricDefaultAttributeRegistry.register(BMDEntities.VOID_BLOSSOM.get(), Mob.createMobAttributes()
                .add(Attributes.MAX_HEALTH, cfg.voidBlossomConfig.health)
                .add(Attributes.FOLLOW_RANGE, 32.0)
                .add(Attributes.ATTACK_DAMAGE, cfg.voidBlossomConfig.attack)
                .add(Attributes.KNOCKBACK_RESISTANCE, 10.0)
                .add(Attributes.ARMOR, cfg.voidBlossomConfig.armor));
    }
}
