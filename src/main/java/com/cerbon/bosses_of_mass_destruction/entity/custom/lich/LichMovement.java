package com.cerbon.bosses_of_mass_destruction.entity.custom.lich;

import com.cerbon.bosses_of_mass_destruction.config.BMDConfig;
import com.cerbon.bosses_of_mass_destruction.entity.ai.ISteering;
import com.cerbon.bosses_of_mass_destruction.entity.ai.ValidatedTargetSelector;
import com.cerbon.bosses_of_mass_destruction.entity.ai.VelocitySteering;
import com.cerbon.bosses_of_mass_destruction.entity.ai.goals.VelocityGoal;
import com.cerbon.bosses_of_mass_destruction.entity.ai.valid_direction.CanMoveThrough;
import com.cerbon.bosses_of_mass_destruction.entity.ai.valid_direction.InDesiredRange;
import com.cerbon.bosses_of_mass_destruction.entity.ai.valid_direction.ValidDirectionAnd;
import com.cerbon.bosses_of_mass_destruction.entity.util.EntityAdapter;
import com.cerbon.bosses_of_mass_destruction.entity.util.IEntity;
import com.cerbon.bosses_of_mass_destruction.util.VanillaCopiesServer;
import com.cerbon.bosses_of_mass_destruction.internal.cerbons_api.api.static_utilities.MathUtils;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.phys.Vec3;
import org.jetbrains.annotations.NotNull;

import java.util.Arrays;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.Supplier;

public class LichMovement {
    private final LichEntity entity;
    private final IEntity iEntity;

    private final double reactionDistance = 4.0;
    private final double idleWanderDistance = 50.0;

    public LichMovement(LichEntity entity) {
        this.entity = entity;
        this.iEntity = new EntityAdapter(entity);
    }

    public VelocityGoal buildAttackMovement() {
        Function<Vec3, Boolean> tooCloseToTarget = v -> MathUtils.withinDistance(
                entity.position().add(v.scale(0.5)),
                entity.safeGetTargetPos(),
                BMDConfig.INSTANCE.lichConfig.minAttackDistance
        );
        ValidDirectionAnd canMoveTowardsPositionValidator = getValidDirectionAnd(tooCloseToTarget);
        ValidatedTargetSelector targetSelector = new ValidatedTargetSelector(
                iEntity,
                canMoveTowardsPositionValidator
        );
        return new VelocityGoal(
                this::moveWhileAttacking,
                createSteering(),
                targetSelector
        );
    }

    @NotNull
    private ValidDirectionAnd getValidDirectionAnd(Function<Vec3, Boolean> tooCloseToTarget) {
        Function<Vec3, Boolean> tooFarFromTarget = v -> !getWithinDistancePredicate(BMDConfig.INSTANCE.lichConfig.maxAttackDistance, entity::safeGetTargetPos).test(v);
        Function<Vec3, Boolean> movingToTarget = v -> MathUtils.movingTowards(entity.safeGetTargetPos(), entity.position(), v);

        return new ValidDirectionAnd(
                Arrays.asList(
                        new CanMoveThrough(entity, reactionDistance),
                        new InDesiredRange(tooCloseToTarget, tooFarFromTarget, movingToTarget),
                        normedDir -> {
                            LivingEntity target = entity.getTarget();
                            if (target == null) return true;
                            double maxHeight = BMDConfig.INSTANCE.lichConfig.maxHeightAboveTarget;
                            double currentHeightDiff = entity.getY() - target.getY();
                            double nextHeightDiff = currentHeightDiff + normedDir.y * reactionDistance;
                            if (currentHeightDiff > maxHeight) {
                                return normedDir.y <= 0.05;
                            }
                            return nextHeightDiff <= maxHeight + 0.5;
                        }
                )
        );
    }

    private void moveWhileAttacking(Vec3 velocity) {
        LivingEntity target = entity.getTarget();
        Vec3 adjustedVelocity = velocity;
        if (target != null) {
            double maxHeight = BMDConfig.INSTANCE.lichConfig.maxHeightAboveTarget;
            double heightExcess = (entity.getY() - target.getY()) - maxHeight;
            if (heightExcess > 0.0) {
                double downwardPull = Math.min(0.08, heightExcess * 0.025);
                adjustedVelocity = new Vec3(velocity.x, Math.min(velocity.y, 0.0) - downwardPull, velocity.z);
            }
        }
        entity.addDeltaMovement(adjustedVelocity);

        if (target != null) {
            entity.getLookControl().setLookAt(target.position());
            VanillaCopiesServer.lookAtTarget(entity, target.position(), (float)entity.getHeadRotSpeed(), (float)entity.getMaxHeadXRot());
        }
    }

    public VelocityGoal buildWanderGoal() {
        Function<Vec3, Boolean> tooFarFromTarget = v -> getWithinDistancePredicate(idleWanderDistance, () -> entity.idlePosition).test(v);
        Function<Vec3, Boolean> movingTowardsIdleCenter = v -> MathUtils.movingTowards(entity.idlePosition, entity.position(), v);

        ValidDirectionAnd canMoveTowardsPositionValidator = new ValidDirectionAnd(
                Arrays.asList(
                        new CanMoveThrough(entity, reactionDistance),
                        new InDesiredRange(v -> false, tooFarFromTarget, movingTowardsIdleCenter)
                )
        );

        ValidatedTargetSelector targetSelector = new ValidatedTargetSelector(
                iEntity,
                canMoveTowardsPositionValidator
        );

        return new VelocityGoal(
                this::moveTowards,
                createSteering(),
                targetSelector
        );
    }

    private ISteering createSteering() {
        return target -> new VelocitySteering(iEntity, entity.getAttributeValue(Attributes.FLYING_SPEED), 120.0).accelerateTo(target);
    }

    private Predicate<Vec3> getWithinDistancePredicate(double distance, Supplier<Vec3> targetPos) {
        return v -> {
            Vec3 target = entity.position().add(v.scale(reactionDistance));
            return MathUtils.withinDistance(target, targetPos.get(), distance);
        };
    }

    private void moveTowards(Vec3 velocity) {
        entity.addDeltaMovement(velocity);

        Vec3 lookTarget = entity.position().add(new Vec3(0.0, entity.getEyeHeight(), 0.0)).add(velocity);
        entity.getLookControl().setLookAt(lookTarget);
        VanillaCopiesServer.lookAtTarget(entity, lookTarget, (float)entity.getHeadRotSpeed(), (float)entity.getMaxHeadXRot());
    }
}
