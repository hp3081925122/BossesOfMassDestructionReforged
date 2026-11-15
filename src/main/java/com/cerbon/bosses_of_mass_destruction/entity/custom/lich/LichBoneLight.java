package com.cerbon.bosses_of_mass_destruction.entity.custom.lich;

import com.cerbon.bosses_of_mass_destruction.client.render.IBoneLight;
import com.geckolib.cache.model.GeoBone;
import org.jetbrains.annotations.Nullable;

import java.util.List;

public class LichBoneLight implements IBoneLight<LichEntity> {
    private static final List<String> FULLBRIGHT_BONES = List.of("crown_crystals", "crystal", "leftEye", "rightEye");

    @Override
    public int getLightForBone(GeoBone bone, int packedLight, @Nullable LichEntity animatable, float partialTicks) {
        return FULLBRIGHT_BONES.contains(bone.name()) ? IBoneLight.fullbright : packedLight;
    }
}
