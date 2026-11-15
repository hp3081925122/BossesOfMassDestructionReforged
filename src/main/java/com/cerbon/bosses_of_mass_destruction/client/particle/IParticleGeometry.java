package com.cerbon.bosses_of_mass_destruction.client.particle;

import net.minecraft.client.Camera;
import org.joml.Quaternionf;

@FunctionalInterface
public interface IParticleGeometry {
    Quaternionf getRotation(Camera camera, float rotationDegrees);
}
