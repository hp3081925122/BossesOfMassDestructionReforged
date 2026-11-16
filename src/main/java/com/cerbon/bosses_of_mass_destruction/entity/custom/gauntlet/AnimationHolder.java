package com.cerbon.bosses_of_mass_destruction.entity.custom.gauntlet;

import com.cerbon.bosses_of_mass_destruction.entity.util.BaseEntity;
import com.cerbon.bosses_of_mass_destruction.entity.util.IEntityEventHandler;
import com.geckolib.animatable.manager.AnimatableManager;
import com.geckolib.animation.AnimationController;
import com.geckolib.animation.object.PlayState;
import com.geckolib.animation.RawAnimation;

import java.util.Map;

public class AnimationHolder implements IEntityEventHandler {
    private static final RawAnimation IDLE_ANIMATION = RawAnimation.begin().thenLoop("idle");

    private final BaseEntity entity;
    private final Map<Byte, Animation> animationStatusFlags;
    private final Byte stopAttackByte;
    private final int transition;
    private Animation nextAnimation;
    private boolean doIdleAnimation = true;
    private String activeIdleLoop;

    public AnimationHolder(BaseEntity entity, Map<Byte, Animation> animationStatusFlags, Byte stopAttackByte, int transition) {
        this.entity = entity;
        this.animationStatusFlags = animationStatusFlags;
        this.stopAttackByte = stopAttackByte;
        this.transition = transition;
    }

    public void registerControllers(AnimatableManager.ControllerRegistrar data) {
        data.add(new AnimationController<>("attack", transition, attack));
    }

    @Override
    public void handleEntityEvent(byte status) {
        if (animationStatusFlags.containsKey(status)){
            doIdleAnimation = false;
            nextAnimation = animationStatusFlags.get(status);
        }
        if (status == stopAttackByte) {
            nextAnimation = null;
            activeIdleLoop = null;
            doIdleAnimation = true;
        }
    }

    private final AnimationController.AnimationStateHandler<BaseEntity> attack = animationState -> {
        Animation animationData = nextAnimation;
        nextAnimation = null;

        if (animationData != null){
            animationState.controller().reset();
            if ("death".equals(animationData.animationName) || animationData.idleAnimationName == null) {
                activeIdleLoop = null;
                animationState.setAnimation(RawAnimation.begin().thenPlayAndHold(animationData.animationName));
            } else {
                activeIdleLoop = animationData.idleAnimationName;
                animationState.setAnimation(RawAnimation.begin().thenPlay(animationData.animationName).thenLoop(animationData.idleAnimationName));
            }
            return PlayState.CONTINUE;
        }

        if (doIdleAnimation) {
            activeIdleLoop = null;
            animationState.setAnimation(IDLE_ANIMATION);
        } else if (activeIdleLoop != null && !animationState.controller().isAnimatingBones()) {
            animationState.setAnimation(RawAnimation.begin().thenLoop(activeIdleLoop));
        }

        return PlayState.CONTINUE;
    };

    public record Animation(String animationName, String idleAnimationName) {}
}
