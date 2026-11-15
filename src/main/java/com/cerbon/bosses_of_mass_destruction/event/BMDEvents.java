package com.cerbon.bosses_of_mass_destruction.event;

import com.cerbon.bosses_of_mass_destruction.attachment.BMDAttachments;
import com.cerbon.bosses_of_mass_destruction.block.custom.LevitationBlockEntity;
import com.cerbon.bosses_of_mass_destruction.config.BMDConfig;
import com.cerbon.bosses_of_mass_destruction.entity.BMDEntities;
import com.cerbon.bosses_of_mass_destruction.entity.util.BaseEntity;
import com.cerbon.bosses_of_mass_destruction.internal.cerbons_api.api.general.data.HistoricalData;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.phys.Vec3;
import net.neoforged.bus.api.EventPriority;
import net.neoforged.neoforge.common.NeoForge;
import net.neoforged.neoforge.event.entity.EntityJoinLevelEvent;
import net.neoforged.neoforge.event.entity.living.LivingDeathEvent;
import net.neoforged.neoforge.event.tick.PlayerTickEvent;

public final class BMDEvents {
    private BMDEvents() {
    }

    public static void register() {
        NeoForge.EVENT_BUS.addListener(EventPriority.HIGHEST, BMDEvents::onEntityJoinLevel);
        NeoForge.EVENT_BUS.addListener(BMDEvents::onPlayerTick);
        NeoForge.EVENT_BUS.addListener(EventPriority.HIGH, BMDEvents::onLivingDeath);
    }

    public static void onEntityJoinLevel(EntityJoinLevelEvent event) {
        if (!event.getLevel().isClientSide() && event.getEntity() instanceof BaseEntity baseEntity) {
            if (event.loadedFromDisk()) {
                baseEntity.markConfigAttributesApplied();
            } else {
                baseEntity.ensureConfigAttributesApplied();
            }
        }
    }

    public static void onPlayerTick(PlayerTickEvent.Post event) {
        if (event.getEntity().level().isClientSide()) {
            return;
        }
        HistoricalData<Vec3> data = event.getEntity().getData(BMDAttachments.HISTORICAL_DATA);
        Vec3 previousPosition = data.get(0);
        Vec3 newPosition = event.getEntity().position();
        if (previousPosition.distanceToSqr(newPosition) > 5.0) {
            data.clear();
        }
        data.add(newPosition);
        if (event.getEntity() instanceof ServerPlayer serverPlayer) {
            LevitationBlockEntity.tickFlight(serverPlayer);
        }
    }

    public static void onLivingDeath(LivingDeathEvent event) {
        if (BMDConfig.INSTANCE.lichConfig.summonMechanic.isEnabled) {
            Entity attacker = event.getSource().getEntity();
            if (attacker != null) {
                BMDEntities.killCounter.afterKilledOtherEntity(attacker, event.getEntity());
            }
        }
    }
}
