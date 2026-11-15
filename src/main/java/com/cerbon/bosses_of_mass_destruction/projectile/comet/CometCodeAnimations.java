package com.cerbon.bosses_of_mass_destruction.projectile.comet;

import com.cerbon.bosses_of_mass_destruction.entity.GeoModel;
import com.cerbon.bosses_of_mass_destruction.entity.util.animation.ICodeAnimations;
import com.geckolib.renderer.base.BoneSnapshots;
import net.minecraft.util.Mth;

public class CometCodeAnimations implements ICodeAnimations<CometProjectile> {
    @Override
    public void animate(CometProjectile animatable, float partialTick, BoneSnapshots snapshots, GeoModel<CometProjectile> geoModel) {
        float pitch = Mth.rotLerp(partialTick, animatable.getXRot() - 5, animatable.getXRot());
        snapshots.ifPresent("root1", bone -> bone.setRotX((float) Math.toRadians(pitch) - bone.getBone().baseRotX()));
    }
}
