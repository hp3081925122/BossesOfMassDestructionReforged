package com.cerbon.bosses_of_mass_destruction.internal.cerbons_api.api.general.particle;

import net.minecraft.world.phys.Vec3;

public interface ISimpleParticle {
    Vec3 getPos();

    int getAge();

    float getAgeRatio();
}
