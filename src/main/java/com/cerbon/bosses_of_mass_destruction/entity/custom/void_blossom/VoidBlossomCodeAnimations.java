package com.cerbon.bosses_of_mass_destruction.entity.custom.void_blossom;

import com.cerbon.bosses_of_mass_destruction.entity.GeoModel;
import com.cerbon.bosses_of_mass_destruction.entity.util.animation.ICodeAnimations;
import com.geckolib.renderer.base.BoneSnapshots;
import net.minecraft.util.Mth;

public class VoidBlossomCodeAnimations implements ICodeAnimations<VoidBlossomEntity> {
    @Override
    public void animate(VoidBlossomEntity animatable, float partialTick, BoneSnapshots snapshots, GeoModel<VoidBlossomEntity> geoModel) {
        float bodyYaw = Mth.rotLerp(partialTick, animatable.yBodyRotO, animatable.yBodyRot);
        float rotRad = (float) Math.toRadians(bodyYaw);

        snapshots.ifPresent("Leaves", geoBone -> geoBone.setRotY(rotRad - geoBone.getBone().baseRotY()));
        snapshots.ifPresent("Thorns", geoBone -> geoBone.setRotY(rotRad - geoBone.getBone().baseRotY()));
        snapshots.ifPresent("Roots", geoBone -> geoBone.setRotY(rotRad - geoBone.getBone().baseRotY()));
    }
}
