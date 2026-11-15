package com.cerbon.bosses_of_mass_destruction.client.particle;

import com.cerbon.bosses_of_mass_destruction.internal.cerbons_api.api.general.particle.ClientParticleBuilder;
import com.cerbon.bosses_of_mass_destruction.internal.cerbons_api.api.general.particle.ISimpleParticle;
import net.minecraft.client.Camera;
import net.minecraft.client.Minecraft;
import net.minecraft.client.particle.Particle;
import net.minecraft.client.particle.SingleQuadParticle;
import net.minecraft.world.phys.Vec3;

import java.util.function.Function;
import java.util.function.Supplier;

public final class ClientParticleSpawner {
    private ClientParticleSpawner() {
    }

    public static void spawn(ClientParticleBuilder builder, Vec3 pos, Vec3 vel) {
        Minecraft client = Minecraft.getInstance();
        Camera camera = client.gameRenderer.mainCamera();
        if (!camera.isInitialized()) {
            return;
        }
        Particle particle = client.particleEngine.createParticle(builder.getOptions(), pos.x, pos.y, pos.z, vel.x, vel.y, vel.z);
        if (particle == null) {
            return;
        }

        Function<Float, Float> scale = builder.getScaleOverride();
        if (scale != null) {
            particle.scale(scale.apply(0f));
        }

        Function<Float, Vec3> color = builder.getColorOverride();
        if (color != null && particle instanceof SingleQuadParticle quadParticle) {
            Vec3 clr = color.apply(0f);
            quadParticle.setColor((float) clr.x, (float) clr.y, (float) clr.z);
        }

        Supplier<Integer> age = builder.getAgeSupplier();
        if (age != null) {
            particle.setLifetime(age.get());
        }

        if (particle instanceof SimpleParticle simpleParticle) {
            Function<Float, Integer> brightness = builder.getBrightnessOverride();
            if (brightness != null) {
                simpleParticle.setBrightnessOverride(brightness);
            }
            if (color != null) {
                simpleParticle.setColorOverride(color);
            }
            if (scale != null) {
                simpleParticle.setScaleOverride(scale);
            }
            Function<ISimpleParticle, Vec3> velocity = builder.getVelocityOverride();
            if (velocity != null) {
                simpleParticle.setVelocityOverride(velocity);
            }
            Function<ISimpleParticle, Vec3> continuousPos = builder.getPositionOverride();
            if (continuousPos != null) {
                simpleParticle.setPositionOverride(continuousPos);
            }
            Double colorVariation = builder.getColorVariation();
            if (colorVariation != null) {
                simpleParticle.setColorVariation(colorVariation);
            }
            Function<ISimpleParticle, Float> rotation = builder.getRotationOverride();
            if (rotation != null) {
                simpleParticle.setRotationOverride(rotation);
            }
        }
    }
}
