package com.cerbon.bosses_of_mass_destruction.entity.util;

import com.cerbon.bosses_of_mass_destruction.config.BMDBossAttributeApplier;
import com.cerbon.bosses_of_mass_destruction.entity.damage.IDamageHandler;
import com.cerbon.bosses_of_mass_destruction.internal.cerbons_api.api.general.event.EventScheduler;
import com.geckolib.animatable.GeoEntity;
import com.geckolib.animatable.instance.AnimatableInstanceCache;
import com.geckolib.util.GeckoLibUtil;
import net.minecraft.network.chat.Component;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.server.level.ServerBossEvent;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.MoverType;
import net.minecraft.world.entity.PathfinderMob;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.storage.ValueInput;
import net.minecraft.world.level.storage.ValueOutput;
import net.minecraft.world.phys.Vec3;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public abstract class BaseEntity extends PathfinderMob implements GeoEntity {
    private AnimatableInstanceCache animationFactory;
    public Vec3 idlePosition = Vec3.ZERO;
    protected ServerBossEvent bossBar;
    protected IDamageHandler damageHandler;
    protected IEntityEventHandler entityEventHandler;
    protected IEntityTick<Level> clientTick;
    protected IEntityTick<ServerLevel> serverTick;
    protected IDataAccessorHandler dataAccessorHandler;
    protected IMobEffectFilter mobEffectHandler;
    protected IMoveHandler moveHandler;
    protected INbtHandler nbtHandler;
    protected IEntityTick<Level> deathClientTick;
    protected IEntityTick<ServerLevel> deathServerTick;
    protected final EventScheduler preTickEvents = new EventScheduler();
    protected final EventScheduler postTickEvents = new EventScheduler();
    private boolean configAttributesApplied = false;

    public BaseEntity(EntityType<? extends PathfinderMob> entityType, Level level) {
        super(entityType, level);
    }

    public void ensureConfigAttributesApplied() {
        if (!level().isClientSide()) {
            if (!configAttributesApplied && !getPersistentData().getBooleanOr(BMDBossAttributeApplier.NBT_KEY, false)) {
                configAttributesApplied = true;
                getPersistentData().putBoolean(BMDBossAttributeApplier.NBT_KEY, true);
                BMDBossAttributeApplier.applyOnce(this);
            } else {
                markConfigAttributesApplied();
            }
        }
    }

    public void markConfigAttributesApplied() {
        configAttributesApplied = true;
        getPersistentData().putBoolean(BMDBossAttributeApplier.NBT_KEY, true);
    }

    @Override
    public void tick() {
        preTickEvents.updateEvents();

        if (!level().isClientSide() && !configAttributesApplied) {
            ensureConfigAttributesApplied();
        }

        if (idlePosition == Vec3.ZERO) {
            idlePosition = position();
        }

        if (level().isClientSide()) {
            clientTick();
            if (clientTick != null) {
                clientTick.tick(level());
            }
        } else if (level() instanceof ServerLevel serverLevel) {
            serverTick(serverLevel);
            if (serverTick != null) {
                serverTick.tick(serverLevel);
            }
        }

        super.tick();
        postTickEvents.updateEvents();
    }

    @Override
    protected void tickDeath() {
        if (level().isClientSide() && deathClientTick != null) {
            deathClientTick.tick(level());
        } else if (level() instanceof ServerLevel serverLevel && deathServerTick != null) {
            deathServerTick.tick(serverLevel);
        } else {
            super.tickDeath();
        }
    }

    public void clientTick() {
    }

    public void serverTick(ServerLevel serverLevel) {
    }

    @Override
    public void aiStep() {
        super.aiStep();
        getSensing().tick();
    }

    @Override
    protected void customServerAiStep(@NotNull ServerLevel level) {
        super.customServerAiStep(level);
        if (bossBar != null) {
            bossBar.setProgress(this.getHealth() / this.getMaxHealth());
        }
    }

    @Override
    public void setCustomName(@Nullable Component name) {
        super.setCustomName(name);
        if (bossBar != null) {
            bossBar.setName(this.getDisplayName());
        }
    }

    @Override
    public void startSeenByPlayer(@NotNull ServerPlayer serverPlayer) {
        super.startSeenByPlayer(serverPlayer);
        if (bossBar != null) {
            bossBar.addPlayer(serverPlayer);
        }
    }

    @Override
    public void stopSeenByPlayer(@NotNull ServerPlayer serverPlayer) {
        super.stopSeenByPlayer(serverPlayer);
        if (bossBar != null) {
            bossBar.removePlayer(serverPlayer);
        }
    }

    @Override
    public void readAdditionalSaveData(@NotNull ValueInput input) {
        super.readAdditionalSaveData(input);
        if (input.getBooleanOr(BMDBossAttributeApplier.NBT_KEY, false)
                || getPersistentData().getBooleanOr(BMDBossAttributeApplier.NBT_KEY, false)
                || input.childrenList("attributes").isPresent()) {
            markConfigAttributesApplied();
        }
        if (hasCustomName() && bossBar != null) {
            bossBar.setName(this.getDisplayName());
        }
        if (nbtHandler != null) {
            nbtHandler.fromValueInput(input);
        }
    }

    @Override
    public void addAdditionalSaveData(@NotNull ValueOutput output) {
        super.addAdditionalSaveData(output);
        output.putBoolean(BMDBossAttributeApplier.NBT_KEY, this.configAttributesApplied);
        if (nbtHandler != null) {
            nbtHandler.toValueOutput(output);
        }
    }

    @Override
    public void handleEntityEvent(byte id) {
        if (entityEventHandler != null) {
            entityEventHandler.handleEntityEvent(id);
        }
        super.handleEntityEvent(id);
    }

    @Override
    public void onSyncedDataUpdated(@NotNull EntityDataAccessor<?> data) {
        super.onSyncedDataUpdated(data);
        if (dataAccessorHandler != null) {
            dataAccessorHandler.onSyncedDataUpdated(data);
        }
    }

    @Override
    public boolean canBeAffected(@NotNull MobEffectInstance effectInstance) {
        return mobEffectHandler != null ? mobEffectHandler.canBeAffected(effectInstance) : super.canBeAffected(effectInstance);
    }

    @Override
    public boolean hurtServer(@NotNull ServerLevel level, @NotNull DamageSource source, float amount) {
        EntityStats stats = new EntityStats(this);
        IDamageHandler handler = damageHandler;
        float adjustedAmount = handler != null ? handler.modifyDamage(this, source, amount) : amount;

        if (handler != null) {
            handler.beforeDamage(stats, source, adjustedAmount);
        }

        boolean result = handler != null
                ? handler.shouldDamage(this, source, adjustedAmount) && super.hurtServer(level, source, adjustedAmount)
                : super.hurtServer(level, source, adjustedAmount);

        if (handler != null) {
            handler.afterDamage(stats, source, adjustedAmount, result);
        }

        return result;
    }

    @Override
    public void setTarget(@Nullable LivingEntity target) {
        if (target == null) {
            idlePosition = position();
        }
        super.setTarget(target);
    }

    @Override
    public void move(@NotNull MoverType type, @NotNull Vec3 movement) {
        boolean shouldDoDefault = moveHandler != null && moveHandler.canMove(type, movement);
        if (moveHandler == null || shouldDoDefault) {
            super.move(type, movement);
        }
    }

    public Vec3 safeGetTargetPos() {
        LivingEntity target = getTarget();
        return target == null ? Vec3.ZERO : target.position();
    }

    @Override
    public AnimatableInstanceCache getAnimatableInstanceCache() {
        if (animationFactory == null) {
            animationFactory = GeckoLibUtil.createInstanceCache(this);
        }
        return animationFactory;
    }
}
