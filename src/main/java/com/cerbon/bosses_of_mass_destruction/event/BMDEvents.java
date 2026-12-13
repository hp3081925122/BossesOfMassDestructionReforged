package com.cerbon.bosses_of_mass_destruction.event;

import com.cerbon.bosses_of_mass_destruction.attachment.BMDAttachments;
import com.cerbon.bosses_of_mass_destruction.block.custom.LevitationBlockEntity;
import com.cerbon.bosses_of_mass_destruction.config.BMDConfig;
import com.cerbon.bosses_of_mass_destruction.entity.BMDEntities;
import com.cerbon.bosses_of_mass_destruction.entity.util.BaseEntity;
import com.cerbon.bosses_of_mass_destruction.internal.cerbons_api.api.general.data.HistoricalData;
import com.cerbon.bosses_of_mass_destruction.util.BMDConstants;
import net.fabricmc.fabric.api.entity.event.v1.ServerLivingEntityEvents;
import net.fabricmc.fabric.api.event.Event;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerEntityEvents;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerLifecycleEvents;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerTickEvents;
import net.minecraft.resources.Identifier;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.phys.Vec3;

public final class BMDEvents {
    private static final Identifier EARLY_PHASE = Identifier.fromNamespaceAndPath(BMDConstants.MOD_ID, "early");

    private BMDEvents() {
    }

    public static void register() {
        ServerEntityEvents.ALLOW_LOAD.addPhaseOrdering(EARLY_PHASE, Event.DEFAULT_PHASE);
        ServerEntityEvents.ALLOW_LOAD.register(EARLY_PHASE, (entity, level, spawnReason, loadedFromDisk) -> {
            if (entity instanceof BaseEntity baseEntity) {
                if (loadedFromDisk) {
                    baseEntity.markConfigAttributesApplied();
                } else {
                    baseEntity.ensureConfigAttributesApplied();
                }
            }
            return true;
        });

        ServerTickEvents.END_LEVEL_TICK.register(BMDEvents::onServerLevelTick);

        ServerLivingEntityEvents.AFTER_DEATH.addPhaseOrdering(EARLY_PHASE, Event.DEFAULT_PHASE);
        ServerLivingEntityEvents.AFTER_DEATH.register(EARLY_PHASE, BMDEvents::onLivingDeath);

        ServerLifecycleEvents.START_DATA_PACK_RELOAD.register((server, resourceManager) -> BMDConfig.load());
    }

    private static void onServerLevelTick(ServerLevel serverLevel) {
        for (ServerPlayer serverPlayer : serverLevel.players()) {
            HistoricalData<Vec3> data = BMDAttachments.getHistoricalData(serverPlayer);
            Vec3 previousPosition = data.get(0);
            Vec3 newPosition = serverPlayer.position();
            if (previousPosition.distanceToSqr(newPosition) > 5.0) {
                data.clear();
            }
            data.add(newPosition);
            LevitationBlockEntity.tickFlight(serverPlayer);
        }
    }

    private static void onLivingDeath(LivingEntity entity, DamageSource damageSource) {
        if (BMDConfig.INSTANCE.lichConfig.summonMechanic.isEnabled) {
            Entity attacker = damageSource.getEntity();
            if (attacker != null) {
                BMDEntities.killCounter.afterKilledOtherEntity(attacker, entity);
            }
        }
    }
}
