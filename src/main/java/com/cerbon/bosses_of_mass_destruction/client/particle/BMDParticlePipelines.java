package com.cerbon.bosses_of_mass_destruction.client.particle;

import com.cerbon.bosses_of_mass_destruction.util.BMDConstants;
import com.mojang.renderpearl.api.pipeline.ColorTargetState;
import com.mojang.renderpearl.api.pipeline.RenderPipeline;
import net.minecraft.client.particle.SingleQuadParticle;
import net.minecraft.client.renderer.RenderPipelines;
import net.minecraft.client.renderer.texture.TextureAtlas;
import net.minecraft.resources.Identifier;
import net.neoforged.neoforge.client.event.RegisterRenderPipelinesEvent;

public final class BMDParticlePipelines {
    public static final RenderPipeline DOUBLE_SIDED_OPAQUE_PARTICLE = RenderPipeline.builder(RenderPipelines.PARTICLE_SNIPPET)
            .withLocation(Identifier.fromNamespaceAndPath(BMDConstants.MOD_ID, "pipeline/double_sided_opaque_particle"))
            .withColorTargetState(ColorTargetState.DEFAULT)
            .withCull(false)
            .build();

    public static final SingleQuadParticle.Layer DOUBLE_SIDED_OPAQUE_LAYER = new SingleQuadParticle.Layer(
            false,
            TextureAtlas.LOCATION_PARTICLES,
            DOUBLE_SIDED_OPAQUE_PARTICLE
    );

    private BMDParticlePipelines() {
    }

    public static void onRegisterPipelines(RegisterRenderPipelinesEvent event) {
        event.registerPipeline(DOUBLE_SIDED_OPAQUE_PARTICLE);
    }
}
