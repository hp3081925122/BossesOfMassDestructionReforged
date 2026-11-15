package com.cerbon.bosses_of_mass_destruction.entity.custom.lich;

import com.cerbon.bosses_of_mass_destruction.entity.GeoModel;
import com.cerbon.bosses_of_mass_destruction.entity.util.animation.ICodeAnimations;
import com.cerbon.bosses_of_mass_destruction.internal.cerbons_api.api.static_utilities.MathUtils;
import com.geckolib.renderer.base.BoneSnapshots;
import net.minecraft.util.Mth;
import net.minecraft.world.phys.Vec3;

public class LichCodeAnimations implements ICodeAnimations<LichEntity> {
    @Override
    public void animate(LichEntity animatable, float partialTick, BoneSnapshots snapshots, GeoModel<LichEntity> geoModel) {
        float bodyYaw = Mth.rotLerp(partialTick, animatable.yBodyRotO, animatable.yBodyRot);
        float headYaw = Mth.rotLerp(partialTick, animatable.yHeadRotO, animatable.yHeadRot);
        float headPitch = Mth.lerp(partialTick, animatable.xRotO, animatable.getXRot());

        Vec3 velocity = MathUtils.lerpVec(partialTick, animatable.velocityHistory.get(1), animatable.velocityHistory.get(0));

        int neutralPoseDegree = 30;
        int maxDegreeVariation = 15;
        double bodyPitch = (MathUtils.directionToPitch(velocity) * (maxDegreeVariation / 90.0)) + neutralPoseDegree;

        float yaw = headYaw - bodyYaw;
        double adjustedHeadPitch = headPitch - bodyPitch;

        snapshots.ifPresent("code_root", bone -> bone.setRotX((float) -Math.toRadians(bodyPitch) - bone.getBone().baseRotX()));
        snapshots.ifPresent("headBase", bone -> {
            bone.setRotX((float) -Math.toRadians(adjustedHeadPitch) - bone.getBone().baseRotX());
            bone.setRotY((float) Math.toRadians(yaw) - bone.getBone().baseRotY());
        });
    }
}
