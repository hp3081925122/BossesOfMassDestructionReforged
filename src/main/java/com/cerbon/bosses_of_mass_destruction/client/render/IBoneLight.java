package com.cerbon.bosses_of_mass_destruction.client.render;

import com.geckolib.cache.model.GeoBone;
import org.jetbrains.annotations.Nullable;
import org.joml.Vector4f;

@FunctionalInterface
public interface IBoneLight<T> {
    int fullbright = 15728880;

    int getLightForBone(GeoBone bone, int packedLight, @Nullable T animatable, float partialTicks);

    default Vector4f getColorForBone(GeoBone bone, Vector4f rgbaColor, @Nullable T animatable, float partialTicks) {
        return rgbaColor;
    }
}
