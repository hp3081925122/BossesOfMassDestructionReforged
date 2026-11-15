package com.cerbon.bosses_of_mass_destruction.internal.cerbons_api.api.general.particle;

import com.cerbon.bosses_of_mass_destruction.internal.cerbons_api.api.static_utilities.RandomUtils;
import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.world.phys.Vec3;
import org.jetbrains.annotations.Nullable;

import java.util.function.Function;
import java.util.function.Supplier;

public class ClientParticleBuilder {
    @FunctionalInterface
    public interface Spawner {
        void spawn(ClientParticleBuilder builder, Vec3 pos, Vec3 vel);
    }

    private static volatile Spawner spawner = (builder, pos, vel) -> {};

    public static void setSpawner(Spawner clientSpawner) {
        spawner = clientSpawner;
    }

    private final Supplier<? extends ParticleOptions> optionsSupplier;
    private Function<ISimpleParticle, Vec3> getVel;
    private Function<ISimpleParticle, Vec3> continuousPos;
    private Function<Float, Vec3> color;
    private Function<Float, Integer> brightness;
    private Function<Float, Float> scale;
    private Supplier<Integer> age;
    private Function<ISimpleParticle, Float> getRotation;
    private Double colorVariation;

    public ClientParticleBuilder(ParticleOptions options) {
        this(() -> options);
    }

    public ClientParticleBuilder(Supplier<? extends ParticleOptions> optionsSupplier) {
        this.optionsSupplier = optionsSupplier;
    }

    public ClientParticleBuilder continuousRotation(Function<ISimpleParticle, Float> rotation) {
        this.getRotation = rotation;
        return this;
    }

    public ClientParticleBuilder continuousVelocity(Function<ISimpleParticle, Vec3> velocity) {
        this.getVel = velocity;
        return this;
    }

    public ClientParticleBuilder continuousPosition(Function<ISimpleParticle, Vec3> positionProvider) {
        this.continuousPos = positionProvider;
        return this;
    }

    public ClientParticleBuilder color(Function<Float, Vec3> color) {
        this.color = color;
        return this;
    }

    public ClientParticleBuilder color(Vec3 color) {
        this.color = f -> color;
        return this;
    }

    public ClientParticleBuilder rotation(float rotation) {
        this.getRotation = p -> rotation;
        return this;
    }

    public ClientParticleBuilder brightness(int brightness) {
        this.brightness = f -> brightness;
        return this;
    }

    public ClientParticleBuilder scale(Function<Float, Float> scale) {
        this.scale = scale;
        return this;
    }

    public ClientParticleBuilder scale(float scale) {
        this.scale = f -> scale;
        return this;
    }

    public ClientParticleBuilder age(Supplier<Integer> age) {
        this.age = age;
        return this;
    }

    public ClientParticleBuilder age(int age) {
        this.age = () -> age;
        return this;
    }

    public ClientParticleBuilder age(int min, int max) {
        this.age = () -> RandomUtils.range(min, max);
        return this;
    }

    public ClientParticleBuilder colorVariation(double variation) {
        this.colorVariation = variation;
        return this;
    }

    public ParticleOptions getOptions() {
        return optionsSupplier.get();
    }

    public @Nullable Function<ISimpleParticle, Vec3> getVelocityOverride() {
        return getVel;
    }

    public @Nullable Function<ISimpleParticle, Vec3> getPositionOverride() {
        return continuousPos;
    }

    public @Nullable Function<Float, Vec3> getColorOverride() {
        return color;
    }

    public @Nullable Function<Float, Integer> getBrightnessOverride() {
        return brightness;
    }

    public @Nullable Function<Float, Float> getScaleOverride() {
        return scale;
    }

    public @Nullable Supplier<Integer> getAgeSupplier() {
        return age;
    }

    public @Nullable Function<ISimpleParticle, Float> getRotationOverride() {
        return getRotation;
    }

    public @Nullable Double getColorVariation() {
        return colorVariation;
    }

    public void build(Vec3 pos, Vec3 vel) {
        spawner.spawn(this, pos, vel);
    }
}
