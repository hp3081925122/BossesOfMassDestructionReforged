package com.cerbon.bosses_of_mass_destruction.entity.custom.gauntlet;

import com.cerbon.bosses_of_mass_destruction.entity.GeoModel;
import com.cerbon.bosses_of_mass_destruction.entity.util.animation.ICodeAnimations;
import com.geckolib.renderer.base.BoneSnapshots;
import net.minecraft.util.Mth;

public class GauntletCodeAnimations implements ICodeAnimations<GauntletEntity> {
    @Override
    public void animate(GauntletEntity animatable, float partialTick, BoneSnapshots snapshots, GeoModel<GauntletEntity> geoModel) {
        float headPitch = Mth.lerp(partialTick, animatable.xRotO, animatable.getXRot());
        snapshots.ifPresent("codeRoot", bone -> bone.setRotX((float) -Math.toRadians(headPitch) - bone.getBone().baseRotX()));
    }
}
