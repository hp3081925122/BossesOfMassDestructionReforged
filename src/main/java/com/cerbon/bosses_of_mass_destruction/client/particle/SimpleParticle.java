package com.cerbon.bosses_of_mass_destruction.client.particle;

import com.cerbon.bosses_of_mass_destruction.internal.cerbons_api.api.general.particle.ISimpleParticle;
import com.cerbon.bosses_of_mass_destruction.internal.cerbons_api.api.static_utilities.RandomUtils;
import com.cerbon.bosses_of_mass_destruction.internal.cerbons_api.api.static_utilities.VecUtils;
import net.minecraft.client.Camera;
import net.minecraft.client.particle.SingleQuadParticle;
import net.minecraft.client.renderer.state.level.QuadParticleRenderState;
import net.minecraft.util.Mth;
import net.minecraft.world.phys.Vec3;
import org.jetbrains.annotations.NotNull;
import org.joml.Quaternionf;

import java.util.function.Function;

public class SimpleParticle extends SingleQuadParticle implements ISimpleParticle {
    private final ParticleContext particleContext;
    private final IParticleGeometry particleGeometry;
    private final boolean cycleSprites;

    private Function<ISimpleParticle, Float> rotationOverride;
    private Function<ISimpleParticle, Vec3> velocityOverride;
    private Function<ISimpleParticle, Vec3> positionOverride;
    private Function<Float, Float> scaleOverride;
    private Function<Float, Vec3> colorOverride;
    private Function<Float, Integer> brightnessOverride;
    private Vec3 colorVariation = Vec3.ZERO;

    private float prevRotation = 0f;
    private float rotation = 0f;
    public float ageRatio = 1f;

    public SimpleParticle(ParticleContext particleContext, int particleAge, IParticleGeometry particleGeometry, boolean cycleSprites, boolean doCollision) {
        super(
                particleContext.level(),
                particleContext.pos().x(),
                particleContext.pos().y(),
                particleContext.pos().z(),
                cycleSprites ? particleContext.spriteSet().get(0, Math.max(particleAge, 1)) : particleContext.spriteSet().get(particleContext.random())
        );
        this.particleContext = particleContext;
        this.lifetime = particleAge;
        this.particleGeometry = particleGeometry;
        this.cycleSprites = cycleSprites;
        this.hasPhysics = doCollision;
        this.xd = particleContext.vel().x();
        this.yd = particleContext.vel().y();
        this.zd = particleContext.vel().z();

        if (cycleSprites) {
            setSpriteFromAge(particleContext.spriteSet());
        } else {
            setSprite(particleContext.spriteSet().get(this.random));
        }
    }

    @Override
    protected SingleQuadParticle.Layer getLayer() {
        return BMDParticlePipelines.DOUBLE_SIDED_OPAQUE_LAYER;
    }

    @Override
    public @NotNull Vec3 getPos() {
        return new Vec3(x, y, z);
    }

    @Override
    public int getAge() {
        return age;
    }

    @Override
    public float getAgeRatio() {
        return ageRatio;
    }

    @Override
    public void tick() {
        super.tick();
        if (!isAlive()) {
            return;
        }
        if (cycleSprites) {
            setSpriteFromAge(particleContext.spriteSet());
        }
        ageRatio = (float) age / lifetime;
        setColorFromOverride(colorOverride, ageRatio);
        setScaleFromOverride(scaleOverride, ageRatio);
        setVelocityFromOverride(velocityOverride);
        setPositionFromOverride(positionOverride);
        setRotationFromOverride(rotationOverride);
    }

    private void setRotationFromOverride(Function<ISimpleParticle, Float> rotationOverride) {
        if (rotationOverride == null) {
            return;
        }
        float rot = rotationOverride.apply(this);
        prevRotation = rotation;
        rotation = rot;
    }

    private void setVelocityFromOverride(Function<ISimpleParticle, Vec3> velocityOverride) {
        if (velocityOverride == null) {
            return;
        }
        Vec3 velocity = velocityOverride.apply(this);
        xd = velocity.x();
        yd = velocity.y();
        zd = velocity.z();
    }

    private void setPositionFromOverride(Function<ISimpleParticle, Vec3> positionOverride) {
        if (positionOverride == null) {
            return;
        }
        Vec3 pos = positionOverride.apply(this);
        setPos(pos.x(), pos.y(), pos.z());
    }

    private void setScaleFromOverride(Function<Float, Float> scaleOverride, float ageRatio) {
        if (scaleOverride == null) {
            return;
        }
        quadSize = scaleOverride.apply(ageRatio);
        setSize(0.2f * quadSize, 0.2f * quadSize);
    }

    private void setColorFromOverride(Function<Float, Vec3> colorOverride, float ageRatio) {
        if (colorOverride == null) {
            return;
        }
        Vec3 color = colorOverride.apply(ageRatio);
        Vec3 variedColor = VecUtils.coerceAtMost(VecUtils.coerceAtLeast(color.add(colorVariation), Vec3.ZERO), VecUtils.unit);
        setColor((float) variedColor.x(), (float) variedColor.y(), (float) variedColor.z());
    }

    public void setBrightnessOverride(Function<Float, Integer> override) {
        brightnessOverride = override;
    }

    public void setColorOverride(Function<Float, Vec3> override) {
        colorOverride = override;
        setColorFromOverride(override, 0f);
    }

    public void setScaleOverride(Function<Float, Float> override) {
        scaleOverride = override;
        setScaleFromOverride(override, 0f);
    }

    public void setColorVariation(double variation) {
        colorVariation = RandomUtils.randVec().scale(variation);
        setColorFromOverride(colorOverride, 0f);
    }

    public void setVelocityOverride(Function<ISimpleParticle, Vec3> override) {
        velocityOverride = override;
    }

    public void setPositionOverride(Function<ISimpleParticle, Vec3> override) {
        positionOverride = override;
    }

    public void setRotationOverride(Function<ISimpleParticle, Float> override) {
        rotationOverride = override;
        if (rotationOverride != null) {
            rotation = rotationOverride.apply(this);
            prevRotation = rotation;
        }
    }

    @Override
    protected int getLightCoords(float partialTick) {
        return brightnessOverride != null ? brightnessOverride.apply(ageRatio) : super.getLightCoords(partialTick);
    }

    @Override
    public void extract(QuadParticleRenderState renderState, Camera camera, float partialTicks) {
        float lerpedRotation = Mth.lerp(partialTicks, prevRotation, rotation);
        Quaternionf rotQuat = particleGeometry.getRotation(camera, lerpedRotation);
        extractRotatedQuad(renderState, camera, rotQuat, partialTicks);
    }
}
