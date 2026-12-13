package com.cerbon.bosses_of_mass_destruction.client.particle;

import com.cerbon.bosses_of_mass_destruction.entity.custom.obsidilith.BurstAction;
import com.cerbon.bosses_of_mass_destruction.entity.custom.obsidilith.PillarAction;
import com.cerbon.bosses_of_mass_destruction.entity.custom.obsidilith.WaveAction;
import com.cerbon.bosses_of_mass_destruction.entity.custom.void_blossom.SpikeAction;
import com.cerbon.bosses_of_mass_destruction.entity.custom.void_blossom.SpikeWaveAction;
import com.cerbon.bosses_of_mass_destruction.internal.cerbons_api.api.static_utilities.MathUtils;
import com.cerbon.bosses_of_mass_destruction.internal.cerbons_api.api.static_utilities.RandomUtils;
import com.cerbon.bosses_of_mass_destruction.internal.cerbons_api.api.static_utilities.Vec3Colors;
import com.cerbon.bosses_of_mass_destruction.particle.BMDParticles;
import com.cerbon.bosses_of_mass_destruction.projectile.SporeBallProjectile;
import net.fabricmc.fabric.api.client.particle.v1.ParticleProviderRegistry;
import net.minecraft.world.phys.Vec3;

public final class BMDParticleProviders {
    private BMDParticleProviders() {
    }

    public static void register() {
        ParticleProviderRegistry registry = ParticleProviderRegistry.getInstance();
        registry.register(BMDParticles.DISAPPEARING_SWIRL.get(),
                spriteSet -> new SimpleParticleProvider(spriteSet,
                        particleContext -> new SimpleParticle(particleContext, RandomUtils.range(15, 20), Geometries::buildBillBoardGeometry, true, true)));

        registry.register(BMDParticles.SOUL_FLAME.get(),
                spriteSet -> new SimpleParticleProvider(spriteSet,
                        particleContext -> {
                            SimpleParticle particle = new SimpleParticle(particleContext, RandomUtils.range(15, 20), Geometries::buildBillBoardGeometry, true, true);
                            particle.setColorOverride(f -> Vec3Colors.COMET_BLUE);
                            particle.setBrightnessOverride(f -> BMDParticles.FULL_BRIGHT);
                            return particle;
                        }));

        registry.register(BMDParticles.MAGIC_CIRCLE.get(),
                spriteSet -> new SimpleParticleProvider(spriteSet,
                        particleContext -> {
                            SimpleParticle particle = new SimpleParticle(particleContext, 40, Geometries::buildBillBoardGeometry, true, true);
                            particle.setBrightnessOverride(f -> BMDParticles.FULL_BRIGHT);
                            particle.scale(4f);
                            return particle;
                        }));

        registry.register(BMDParticles.OBSIDILITH_BURST.get(),
                spriteSet -> new SimpleParticleProvider(spriteSet,
                        particleContext -> {
                            SimpleParticle particle = new SimpleParticle(particleContext, RandomUtils.range(7, 15), Geometries::buildBillBoardGeometry, true, true);
                            particle.setBrightnessOverride(f -> BMDParticles.FULL_BRIGHT);
                            particle.scale(4f);
                            particle.setColorOverride(age -> MathUtils.lerpVec(age, Vec3Colors.ORANGE, Vec3Colors.RUNIC_BROWN));
                            return particle;
                        }));

        registry.register(BMDParticles.ENCHANT.get(),
                spriteSet -> new SimpleParticleProvider(spriteSet,
                        particleContext -> {
                            SimpleParticle particle = new SimpleParticle(particleContext, RandomUtils.range(30, 50), Geometries::buildBillBoardGeometry, false, true);
                            particle.setBrightnessOverride(f -> BMDParticles.FULL_BRIGHT);
                            particle.setScaleOverride(f -> (float) ((Math.sin((double) f * Math.PI) + 1f) * 0.1f));
                            return particle;
                        }));

        registry.register(BMDParticles.OBSIDILITH_BURST_INDICATOR.get(),
                spriteSet -> new SimpleParticleProvider(spriteSet,
                        particleContext -> {
                            SimpleParticle particle = new SimpleParticle(particleContext, BurstAction.burstDelay + RandomUtils.range(-1, 2), Geometries::buildFlatGeometry, true, true);
                            particle.setColorOverride(f -> Vec3Colors.ORANGE);
                            particle.setColorVariation(0.3);
                            particle.setBrightnessOverride(f -> BMDParticles.FULL_BRIGHT);
                            particle.setScaleOverride(f -> (1 + f) * 0.25f);
                            return particle;
                        }));

        registry.register(BMDParticles.OBSIDILITH_WAVE.get(),
                spriteSet -> new SimpleParticleProvider(spriteSet,
                        particleContext -> {
                            SimpleParticle particle = new SimpleParticle(particleContext, RandomUtils.range(7, 15), Geometries::buildBillBoardGeometry, true, true);
                            particle.setBrightnessOverride(f -> BMDParticles.FULL_BRIGHT);
                            particle.scale(4f);
                            particle.setColorVariation(0.25);
                            particle.setColorOverride(age -> MathUtils.lerpVec(age, Vec3Colors.RED, Vec3Colors.DARK_RED));
                            return particle;
                        }));

        registry.register(BMDParticles.OBSIDILITH_WAVE_INDICATOR.get(),
                spriteSet -> new SimpleParticleProvider(spriteSet,
                        particleContext -> {
                            SimpleParticle particle = new SimpleParticle(particleContext, WaveAction.waveDelay + RandomUtils.range(-1, 2), Geometries::buildFlatGeometry, true, true);
                            particle.setColorOverride(f -> Vec3Colors.RED);
                            particle.setColorVariation(0.3);
                            particle.setBrightnessOverride(f -> BMDParticles.FULL_BRIGHT);
                            particle.setScaleOverride(f -> (1 + f) * 0.25f);
                            return particle;
                        }));

        registry.register(BMDParticles.DOWNSPARKLE.get(),
                spriteSet -> new SimpleParticleProvider(spriteSet,
                        particleContext -> new SimpleParticle(particleContext, RandomUtils.range(15, 20), Geometries::buildBillBoardGeometry, true, true)));

        registry.register(BMDParticles.OBSIDILITH_SPIKE_INDICATOR.get(),
                spriteSet -> new SimpleParticleProvider(spriteSet,
                        particleContext -> {
                            SimpleParticle particle = new SimpleParticle(particleContext, WaveAction.waveDelay + RandomUtils.range(-1, 2), Geometries::buildFlatGeometry, true, true);
                            particle.setColorOverride(f -> Vec3Colors.COMET_BLUE);
                            particle.setColorVariation(0.3);
                            particle.setBrightnessOverride(f -> BMDParticles.FULL_BRIGHT);
                            particle.setScaleOverride(f -> (1 + f) * 0.25f);
                            return particle;
                        }));

        registry.register(BMDParticles.OBSIDILITH_SPIKE.get(),
                spriteSet -> new SimpleParticleProvider(spriteSet,
                        particleContext -> {
                            SimpleParticle particle = new SimpleParticle(particleContext, RandomUtils.range(15, 20), Geometries::buildBillBoardGeometry, true, true);
                            particle.setColorOverride(age -> MathUtils.lerpVec(age, Vec3Colors.WHITE, Vec3Colors.COMET_BLUE));
                            particle.setBrightnessOverride(f -> BMDParticles.FULL_BRIGHT);
                            particle.setColorVariation(0.25);
                            return particle;
                        }));

        registry.register(BMDParticles.PILLAR_RUNE.get(),
                spriteSet -> new SimpleParticleProvider(spriteSet,
                        particleContext -> {
                            SimpleParticle particle = new SimpleParticle(particleContext, 10, Geometries::buildBillBoardGeometry, false, true);
                            particle.setBrightnessOverride(f -> BMDParticles.FULL_BRIGHT);
                            particle.setScaleOverride(f -> (float) ((Math.sin((double) f * Math.PI) + 1f) * 0.1f));
                            particle.setColorOverride(age -> MathUtils.lerpVec(age, Vec3Colors.WHITE, Vec3Colors.ENDER_PURPLE));
                            particle.setColorVariation(0.2);
                            return particle;
                        }));

        registry.register(BMDParticles.PILLAR_SPAWN_INDICATOR.get(),
                spriteSet -> new SimpleParticleProvider(spriteSet,
                        particleContext -> {
                            SimpleParticle particle = new SimpleParticle(particleContext, PillarAction.pillarDelay, Geometries::buildBillBoardGeometry, true, true);
                            particle.setColorOverride(f -> Vec3Colors.ENDER_PURPLE);
                            particle.scale(2.0f);
                            particle.setColorVariation(0.25);
                            particle.setBrightnessOverride(f -> BMDParticles.FULL_BRIGHT);
                            return particle;
                        }));

        registry.register(BMDParticles.PILLAR_SPAWN_INDICATOR_2.get(),
                spriteSet -> new SimpleParticleProvider(spriteSet,
                        particleContext -> {
                            SimpleParticle particle = new SimpleParticle(particleContext, PillarAction.pillarDelay, Geometries::buildBillBoardGeometry, false, true);
                            particle.setBrightnessOverride(f -> BMDParticles.FULL_BRIGHT);
                            particle.setScaleOverride(f -> (float) ((Math.sin((double) f * Math.PI) + 1f) * 0.1f));
                            particle.setColorOverride(age -> MathUtils.lerpVec(age, Vec3Colors.WHITE, Vec3Colors.ENDER_PURPLE));
                            particle.setColorVariation(0.2);
                            return particle;
                        }));

        registry.register(BMDParticles.OBSIDILITH_ANVIL_INDICATOR.get(),
                spriteSet -> new SimpleParticleProvider(spriteSet,
                        particleContext -> {
                            SimpleParticle particle = new SimpleParticle(particleContext, RandomUtils.range(25, 27), Geometries::buildFlatGeometry, true, true);
                            particle.setColorOverride(f -> Vec3Colors.ENDER_PURPLE);
                            particle.setColorVariation(0.3);
                            particle.setBrightnessOverride(f -> BMDParticles.FULL_BRIGHT);
                            particle.setScaleOverride(f -> (1 + f) * 0.25f);
                            return particle;
                        }));

        registry.register(BMDParticles.SPARKLES.get(),
                spriteSet -> new SimpleParticleProvider(spriteSet,
                        particleContext -> new SimpleParticle(particleContext, RandomUtils.range(15, 20), Geometries::buildBillBoardGeometry, true, true)));

        registry.register(BMDParticles.GAUNTLET_REVIVE_SPARKLES.get(),
                spriteSet -> new SimpleParticleProvider(spriteSet,
                        particleContext -> {
                            SimpleParticle particle = new SimpleParticle(particleContext, RandomUtils.range(15, 20), Geometries::buildBillBoardGeometry, true, true);
                            particle.setColorOverride(f -> Vec3Colors.LASER_RED);
                            particle.setColorVariation(0.25);
                            particle.setBrightnessOverride(f -> BMDParticles.FULL_BRIGHT);
                            return particle;
                        }));

        registry.register(BMDParticles.EYE_OPEN.get(),
                spriteSet -> new SimpleParticleProvider(spriteSet,
                        particleContext -> new SimpleParticle(particleContext, RandomUtils.range(60, 70), Geometries::buildBillBoardGeometry, true, true)));

        registry.register(BMDParticles.LINE.get(),
                spriteSet -> new SimpleParticleProvider(spriteSet,
                        particleContext -> new SimpleParticle(particleContext, RandomUtils.range(20, 30), Geometries::buildBillBoardGeometry, true, true)));

        registry.register(BMDParticles.ROD.get(),
                spriteSet -> new SimpleParticleProvider(spriteSet,
                        particleContext -> new SimpleParticle(particleContext, RandomUtils.range(8, 10), Geometries::buildBillBoardGeometry, true, true)));

        registry.register(BMDParticles.GROUND_ROD.get(),
                spriteSet -> new SimpleParticleProvider(spriteSet,
                        particleContext -> new SimpleParticle(particleContext, RandomUtils.range(8, 10), Geometries::buildFlatGeometry, true, true)));

        registry.register(BMDParticles.VOID_BLOSSOM_SPIKE_INDICATOR.get(),
                spriteSet -> new SimpleParticleProvider(spriteSet,
                        particleContext -> {
                            SimpleParticle particle = new SimpleParticle(particleContext, SpikeAction.indicatorDelay + RandomUtils.range(-1, 2), Geometries::buildFlatGeometry, true, true);
                            particle.setColorOverride(f -> Vec3Colors.ENDER_PURPLE);
                            particle.setColorVariation(0.2);
                            particle.setBrightnessOverride(f -> BMDParticles.FULL_BRIGHT);
                            particle.setScaleOverride(f -> (1 + f) * 0.25f);
                            return particle;
                        }));

        registry.register(BMDParticles.VOID_BLOSSOM_SPIKE_WAVE_INDICATOR.get(),
                spriteSet -> new SimpleParticleProvider(spriteSet,
                        particleContext -> {
                            SimpleParticle particle = new SimpleParticle(particleContext, SpikeWaveAction.indicatorDelay + RandomUtils.range(-1, 2), Geometries::buildFlatGeometry, true, true);
                            particle.setColorOverride(f -> Vec3Colors.ENDER_PURPLE);
                            particle.setColorVariation(0.2);
                            particle.setBrightnessOverride(f -> BMDParticles.FULL_BRIGHT);
                            particle.setScaleOverride(f -> (1 + f) * 0.25f);
                            return particle;
                        }));

        registry.register(BMDParticles.PETAL.get(),
                spriteSet -> new SimpleParticleProvider(spriteSet,
                        particleContext -> new SimpleParticle(particleContext, RandomUtils.range(15, 20), Geometries::buildBillBoardGeometry, false, true)));

        registry.register(BMDParticles.POLLEN.get(),
                spriteSet -> new SimpleParticleProvider(spriteSet,
                        particleContext -> {
                            SimpleParticle particle = new SimpleParticle(particleContext, RandomUtils.range(15, 20), Geometries::buildBillBoardGeometry, false, true);
                            particle.setColorOverride(f -> new Vec3(1.0, 0.9, 0.4));
                            particle.setColorVariation(0.15);
                            particle.setBrightnessOverride(f -> BMDParticles.FULL_BRIGHT);
                            particle.setScaleOverride(f -> 0.05f * (1 - f * 0.25f));
                            int randomRot = RandomUtils.range(0, 360);
                            float angularMomentum = RandomUtils.randSign() * 4f;
                            particle.setRotationOverride(particle1 -> randomRot + particle1.getAge() * angularMomentum);
                            return particle;
                        }));

        registry.register(BMDParticles.SPORE.get(),
                spriteSet -> new SimpleParticleProvider(spriteSet,
                        particleContext -> {
                            SimpleParticle particle = new SimpleParticle(particleContext, RandomUtils.range(7, 15), Geometries::buildBillBoardGeometry, true, true);
                            particle.setBrightnessOverride(f -> BMDParticles.FULL_BRIGHT);
                            particle.scale(4f);
                            particle.setColorOverride(age -> MathUtils.lerpVec(age, Vec3Colors.GREEN, Vec3Colors.DARK_GREEN));
                            particle.setColorVariation(0.25);
                            return particle;
                        }));

        registry.register(BMDParticles.SPORE_INDICATOR.get(),
                spriteSet -> new SimpleParticleProvider(spriteSet,
                        particleContext -> {
                            SimpleParticle particle = new SimpleParticle(particleContext, SporeBallProjectile.explosionDelay + RandomUtils.range(-1, 2), Geometries::buildFlatGeometry, true, true);
                            particle.setColorOverride(f -> Vec3Colors.GREEN);
                            particle.setColorVariation(0.35);
                            particle.setBrightnessOverride(f -> BMDParticles.FULL_BRIGHT);
                            particle.setScaleOverride(f -> (1 + f) * 0.25f);
                            return particle;
                        }));

        registry.register(BMDParticles.FLUFF.get(),
                spriteSet -> new SimpleParticleProvider(spriteSet,
                        particleContext -> new SimpleParticle(particleContext, RandomUtils.range(15, 20), Geometries::buildBillBoardGeometry, true, true)));

        registry.register(BMDParticles.EARTHDIVE_INDICATOR.get(),
                spriteSet -> new SimpleParticleProvider(spriteSet,
                        particleContext -> {
                            SimpleParticle particle = new SimpleParticle(particleContext, RandomUtils.range(15, 20), Geometries::buildBillBoardGeometry, true, false);
                            particle.setColorOverride(f -> Vec3Colors.RUNIC_BROWN);
                            particle.setColorVariation(0.25);
                            particle.setBrightnessOverride(f -> BMDParticles.FULL_BRIGHT);
                            particle.setScaleOverride(f -> (1 - (f * 0.25f)) * 0.35f);
                            return particle;
                        }));
    }
}
