package com.cerbon.bosses_of_mass_destruction.entity.custom.lich;

import net.minecraft.server.level.ServerLevel;

import com.cerbon.bosses_of_mass_destruction.config.BMDConfig;
import com.cerbon.bosses_of_mass_destruction.config.mob.LichConfig;
import com.cerbon.bosses_of_mass_destruction.entity.ai.action.IActionWithCooldown;
import com.cerbon.bosses_of_mass_destruction.entity.spawn.ISpawnPosition;
import com.cerbon.bosses_of_mass_destruction.entity.spawn.ISpawnPredicate;
import com.cerbon.bosses_of_mass_destruction.entity.spawn.MobEntitySpawnPredicate;
import com.cerbon.bosses_of_mass_destruction.entity.spawn.MobPlacementLogic;
import com.cerbon.bosses_of_mass_destruction.sound.BMDSounds;
import com.cerbon.bosses_of_mass_destruction.internal.cerbons_api.api.general.event.EventScheduler;
import com.cerbon.bosses_of_mass_destruction.internal.cerbons_api.api.general.event.TimedEvent;
import com.cerbon.bosses_of_mass_destruction.internal.cerbons_api.api.static_utilities.RandomUtils;
import com.cerbon.bosses_of_mass_destruction.internal.cerbons_api.api.static_utilities.SoundUtils;
import com.cerbon.bosses_of_mass_destruction.internal.cerbons_api.api.static_utilities.VecUtils;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.level.levelgen.Heightmap;
import net.minecraft.world.phys.Vec3;

import java.util.function.Supplier;

public class TeleportAction implements IActionWithCooldown {
    private final LichEntity entity;
    private final EventScheduler eventScheduler;
    private final Supplier<Boolean> shouldCancel;

    public static final double tooFarFromTargetDistance = 35.0;
    public static final double tooCloseToTargetDistance = 20.0;
    public static final int teleportCooldown = 80;
    public static final int teleportStartSoundDelay = 10;
    public static final int teleportDelay = 40;
    public static final int beginTeleportParticleDelay = 15;
    public static final int teleportParticleDuration = 10;

    public TeleportAction(LichEntity entity, EventScheduler eventScheduler, Supplier<Boolean> shouldCancel) {
        this.entity = entity;
        this.eventScheduler = eventScheduler;
        this.shouldCancel = shouldCancel;
    }

    @Override
    public int perform() {
        LivingEntity target = entity.getTarget();
        if (!(target instanceof ServerPlayer)) return teleportCooldown;
        performTeleport((ServerPlayer) target);
        return teleportCooldown;
    }

    public void performTeleport(ServerPlayer target) {
        MobEntitySpawnPredicate spawnPredicate = new MobEntitySpawnPredicate(target.level());
        double maxHeight = BMDConfig.INSTANCE.lichConfig.maxHeightAboveTarget;
        ISpawnPredicate heightAwarePredicate = (pos, e) ->
                pos.y() >= target.getY() - 2.0
                        && pos.y() <= target.getY() + maxHeight
                        && spawnPredicate.canSpawn(pos, e);
        ISpawnPredicate entitySpawnPredicate = (pos, e) -> heightAwarePredicate.canSpawn(pos, e) && entity.inLineOfSight(target);
        teleport(target, entitySpawnPredicate, heightAwarePredicate, spawnPredicate);
    }

    private void teleport(ServerPlayer target, ISpawnPredicate spawnPredicate, ISpawnPredicate heightBackupPredicate, ISpawnPredicate fallbackPredicate) {
        MobPlacementLogic mobPlacementLogic = buildTeleportLogic(target, target.position(), spawnPredicate);
        boolean success = mobPlacementLogic.tryPlacement(100);
        if (!success) {
            success = buildTeleportLogic(target, target.position(), heightBackupPredicate).tryPlacement(100);
        }
        if (!success) {
            Vec3 safePos = VecUtils.asVec3(entity.level().getHeightmapPos(Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, BlockPos.containing(target.position())));
            buildTeleportLogic(target, safePos, fallbackPredicate).tryPlacement(100);
        }
    }

    private MobPlacementLogic buildTeleportLogic(ServerPlayer target, Vec3 spawnPos, ISpawnPredicate spawnPredicate) {
        LichConfig cfg = BMDConfig.INSTANCE.lichConfig;
        double minDist = cfg.minTeleportDistance;
        double maxDist = Math.max(minDist + 1.0, cfg.maxTeleportDistance);
        double maxHeight = cfg.maxHeightAboveTarget;
        ISpawnPosition groundedRangePosition = () -> {
            double angle = RandomUtils.range(0.0, Math.PI * 2.0);
            double horizontalDist = RandomUtils.range(minDist, maxDist);
            double dy = RandomUtils.range(-1.0, maxHeight);
            return spawnPos.add(Math.cos(angle) * horizontalDist, dy, Math.sin(angle) * horizontalDist);
        };
        return new MobPlacementLogic(
                groundedRangePosition,
                () -> entity,
                spawnPredicate,
                (pos, e) -> eventScheduler.addEvent(
                        new TimedEvent(
                                () -> {
                                    SoundUtils.playSound((ServerLevel) target.level(), entity.position(), BMDSounds.TELEPORT_PREPARE.get(), SoundSource.HOSTILE, 3.0f, 64, null);
                                    entity.collides = false;
                                    eventScheduler.addEvent(
                                            new TimedEvent(
                                                    () -> {
                                                        e.teleportTo(pos.x(), pos.y, pos.z());
                                                        e.level().broadcastEntityEvent(e, LichActions.endTeleport);
                                                        SoundUtils.playSound((ServerLevel) target.level(), entity.position(), BMDSounds.LICH_TELEPORT.get(), SoundSource.HOSTILE, 2.0f, 64, null);
                                                        entity.collides = true;
                                                        },
                                                    teleportDelay - teleportStartSoundDelay
                                            )
                                    );
                                },
                                teleportStartSoundDelay,
                                1,
                                shouldCancel
                        )
                )
        );
    }
}
