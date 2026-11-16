package com.cerbon.bosses_of_mass_destruction.event;

import com.cerbon.bosses_of_mass_destruction.block.BMDBlocks;
import com.cerbon.bosses_of_mass_destruction.config.BMDConfig;
import com.cerbon.bosses_of_mass_destruction.entity.BMDEntities;
import com.cerbon.bosses_of_mass_destruction.item.BMDCreativeModeTabs;
import com.cerbon.bosses_of_mass_destruction.item.BMDItems;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.event.BuildCreativeModeTabContentsEvent;
import net.neoforged.neoforge.event.entity.EntityAttributeCreationEvent;

public final class BMDModEvents {
    private BMDModEvents() {
    }

    public static void register(IEventBus modEventBus) {
        modEventBus.addListener(BMDModEvents::addCreativeTab);
        modEventBus.addListener(BMDModEvents::createAttributes);
    }

    public static void addCreativeTab(BuildCreativeModeTabContentsEvent event) {
        if (event.getTab() == BMDCreativeModeTabs.BOSSES_OF_MASS_DESTRUCTION.get()) {
            event.accept(BMDItems.MOB_WARD.get());
            event.accept(BMDBlocks.MONOLITH_BLOCK.get());
            event.accept(BMDBlocks.LEVITATION_BLOCK.get());
            event.accept(BMDBlocks.VOID_LILY_BLOCK.get());
            event.accept(BMDItems.SOUL_STAR.get());
            event.accept(BMDItems.ANCIENT_ANIMA.get());
            event.accept(BMDItems.BLAZING_EYE.get());
            event.accept(BMDItems.OBSIDIAN_HEART.get());
            event.accept(BMDItems.EARTHDIVE_SPEAR.get());
            event.accept(BMDItems.VOID_THORN.get());
            event.accept(BMDItems.CRYSTAL_FRUIT.get());
            event.accept(BMDItems.CHARGED_ENDER_PEARL.get());
            event.accept(BMDItems.BRIMSTONE_NECTAR.get());
        }
    }

    public static void createAttributes(EntityAttributeCreationEvent event) {
        BMDConfig cfg = BMDConfig.INSTANCE;
        event.put(BMDEntities.LICH.get(), Mob.createMobAttributes()
                .add(Attributes.FLYING_SPEED, cfg.lichConfig.flyingSpeed)
                .add(Attributes.MAX_HEALTH, cfg.lichConfig.health)
                .add(Attributes.FOLLOW_RANGE, 64.0)
                .add(Attributes.ATTACK_DAMAGE, cfg.lichConfig.missile.damage)
                .build());

        event.put(BMDEntities.OBSIDILITH.get(), Mob.createMobAttributes()
                .add(Attributes.MAX_HEALTH, cfg.obsidilithConfig.health)
                .add(Attributes.FOLLOW_RANGE, 32.0)
                .add(Attributes.ATTACK_DAMAGE, cfg.obsidilithConfig.attack)
                .add(Attributes.KNOCKBACK_RESISTANCE, 10.0)
                .add(Attributes.ARMOR, cfg.obsidilithConfig.armor)
                .build());

        event.put(BMDEntities.GAUNTLET.get(), Mob.createMobAttributes()
                .add(Attributes.FLYING_SPEED, 4.0)
                .add(Attributes.FOLLOW_RANGE, 48.0)
                .add(Attributes.MAX_HEALTH, cfg.gauntletConfig.health)
                .add(Attributes.KNOCKBACK_RESISTANCE, 10.0)
                .add(Attributes.ATTACK_DAMAGE, cfg.gauntletConfig.attack)
                .add(Attributes.ARMOR, cfg.gauntletConfig.armor)
                .build());

        event.put(BMDEntities.VOID_BLOSSOM.get(), Mob.createMobAttributes()
                .add(Attributes.MAX_HEALTH, cfg.voidBlossomConfig.health)
                .add(Attributes.FOLLOW_RANGE, 32.0)
                .add(Attributes.ATTACK_DAMAGE, cfg.voidBlossomConfig.attack)
                .add(Attributes.KNOCKBACK_RESISTANCE, 10.0)
                .add(Attributes.ARMOR, cfg.voidBlossomConfig.armor)
                .build());
    }
}
