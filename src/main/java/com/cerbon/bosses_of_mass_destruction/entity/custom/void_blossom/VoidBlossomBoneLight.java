package com.cerbon.bosses_of_mass_destruction.entity.custom.void_blossom;

import com.cerbon.bosses_of_mass_destruction.client.render.IBoneLight;
import com.cerbon.bosses_of_mass_destruction.internal.cerbons_api.api.static_utilities.MathUtils;
import com.geckolib.cache.model.GeoBone;
import org.jetbrains.annotations.Nullable;
import org.joml.Vector4f;

public class VoidBlossomBoneLight implements IBoneLight<VoidBlossomEntity> {
    @Override
    public int getLightForBone(GeoBone bone, int packedLight, @Nullable VoidBlossomEntity entity, float partialTicks) {
        String name = bone.name();
        if (name.contains("Spike") || name.contains("Thorn") || name.contains("FlowerCenter")) {
            return IBoneLight.fullbright;
        }
        return packedLight;
    }

    @Override
    public Vector4f getColorForBone(GeoBone bone, Vector4f rgbaColor, @Nullable VoidBlossomEntity entity, float partialTicks) {
        if (entity == null) {
            return rgbaColor;
        }
        Vector4f newColor = new Vector4f(rgbaColor.x, rgbaColor.y, rgbaColor.z, rgbaColor.w);
        if (entity.isDeadOrDying()) {
            float interceptedTime = MathUtils.ratioLerp(entity.deathTime, 0.5f, LightBlockRemover.deathMaxAge, partialTicks);
            float factor = 1f - interceptedTime * 0.5f;
            newColor.x *= factor;
            newColor.y *= factor;
            newColor.z *= factor;
        }
        return newColor;
    }
}
