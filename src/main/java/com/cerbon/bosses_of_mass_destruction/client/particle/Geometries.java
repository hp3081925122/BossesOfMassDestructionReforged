package com.cerbon.bosses_of_mass_destruction.client.particle;

import net.minecraft.client.Camera;
import net.minecraft.util.Mth;
import org.joml.Quaternionf;

public final class Geometries {
    private Geometries() {
    }

    public static Quaternionf buildBillBoardGeometry(Camera camera, float rotation) {
        return new Quaternionf(camera.rotation()).rotateZ(Mth.DEG_TO_RAD * rotation);
    }

    public static Quaternionf buildFlatGeometry(Camera camera, float rotation) {
        return new Quaternionf().rotateY(Mth.DEG_TO_RAD * (180.0F + rotation)).rotateX(-Mth.HALF_PI);
    }
}
