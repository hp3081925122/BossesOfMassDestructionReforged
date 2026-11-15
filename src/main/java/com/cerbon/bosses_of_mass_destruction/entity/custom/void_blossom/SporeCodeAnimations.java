package com.cerbon.bosses_of_mass_destruction.entity.custom.void_blossom;

import com.cerbon.bosses_of_mass_destruction.entity.GeoModel;
import com.cerbon.bosses_of_mass_destruction.entity.util.animation.ICodeAnimations;
import com.cerbon.bosses_of_mass_destruction.projectile.SporeBallProjectile;
import com.geckolib.renderer.base.BoneSnapshots;
import net.minecraft.util.Mth;

public class SporeCodeAnimations implements ICodeAnimations<SporeBallProjectile> {
    @Override
    public void animate(SporeBallProjectile animatable, float partialTick, BoneSnapshots snapshots, GeoModel<SporeBallProjectile> geoModel) {
        float pitch = animatable.impacted ? animatable.getXRot() : Mth.rotLerp(partialTick, animatable.getXRot() - 5, animatable.getXRot());
        snapshots.ifPresent("root1", it -> it.setRotX((float) Math.toRadians(pitch) - it.getBone().baseRotX()));
    }
}
