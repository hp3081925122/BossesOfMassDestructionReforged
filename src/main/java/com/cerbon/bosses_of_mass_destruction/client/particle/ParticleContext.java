package com.cerbon.bosses_of_mass_destruction.client.particle;

import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.particle.SpriteSet;
import net.minecraft.util.RandomSource;
import net.minecraft.world.phys.Vec3;

public record ParticleContext(
        SpriteSet spriteSet,
        ClientLevel level,
        Vec3 pos,
        Vec3 vel,
        boolean cycleSprites,
        RandomSource random
) {
}
