package com.cerbon.bosses_of_mass_destruction.client.render;

import com.cerbon.bosses_of_mass_destruction.animation.PauseAnimationTimer;
import com.cerbon.bosses_of_mass_destruction.block.BMDBlockEntities;
import com.cerbon.bosses_of_mass_destruction.entity.BMDEntities;
import com.cerbon.bosses_of_mass_destruction.entity.GeoModel;
import com.cerbon.bosses_of_mass_destruction.entity.custom.gauntlet.*;
import com.cerbon.bosses_of_mass_destruction.entity.custom.lich.*;
import com.cerbon.bosses_of_mass_destruction.entity.custom.obsidilith.ObsidilithArmorRenderer;
import com.cerbon.bosses_of_mass_destruction.entity.custom.obsidilith.ObsidilithBoneLight;
import com.cerbon.bosses_of_mass_destruction.entity.custom.obsidilith.ObsidilithEntity;
import com.cerbon.bosses_of_mass_destruction.entity.custom.void_blossom.*;
import com.cerbon.bosses_of_mass_destruction.entity.util.SimpleLivingGeoRenderer;
import com.cerbon.bosses_of_mass_destruction.internal.cerbons_api.api.general.data.WeakHashPredicate;
import com.cerbon.bosses_of_mass_destruction.internal.cerbons_api.api.general.particle.ClientParticleBuilder;
import com.cerbon.bosses_of_mass_destruction.internal.cerbons_api.api.static_utilities.RandomUtils;
import com.cerbon.bosses_of_mass_destruction.internal.cerbons_api.api.static_utilities.Vec3Colors;
import com.cerbon.bosses_of_mass_destruction.internal.cerbons_api.api.static_utilities.VecUtils;
import com.cerbon.bosses_of_mass_destruction.particle.BMDParticles;
import com.cerbon.bosses_of_mass_destruction.particle.ParticleFactories;
import com.cerbon.bosses_of_mass_destruction.projectile.comet.CometCodeAnimations;
import com.cerbon.bosses_of_mass_destruction.util.BMDConstants;
import com.mojang.blaze3d.Blaze3D;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.entity.ThrownItemRenderer;
import net.minecraft.client.renderer.rendertype.RenderType;
import net.minecraft.client.renderer.rendertype.RenderTypes;
import net.minecraft.resources.Identifier;
import net.fabricmc.fabric.api.client.rendering.v1.BlockEntityRendererRegistry;
import net.fabricmc.fabric.api.client.rendering.v1.EntityRendererRegistry;
import net.minecraft.world.phys.Vec3;

public final class BMDRenderers {
    private BMDRenderers() {
    }

    public static void register() {
        PauseAnimationTimer pauseSecondTimer = new PauseAnimationTimer(Blaze3D::getTime, () -> Minecraft.getInstance().isPaused());

        BlockEntityRendererRegistry.register(BMDBlockEntities.LEVITATION_BLOCK_ENTITY.get(), context ->
                new BMDBlockEntityRenderer<>(
                        context,
                        new GeoModel<>(
                                entity -> Identifier.fromNamespaceAndPath(BMDConstants.MOD_ID, "levitation_block"),
                                entity -> Identifier.fromNamespaceAndPath(BMDConstants.MOD_ID, "textures/block/levitation_block.png"),
                                Identifier.fromNamespaceAndPath(BMDConstants.MOD_ID, "levitation_block"),
                                (animatable, partialTick, snapshots, geoModel) -> {},
                                RenderTypes::entityCutout
                        ),
                        (bone, packedLight, animatable, partialTicks) -> IBoneLight.fullbright
                )
        );

        EntityRendererRegistry.register(BMDEntities.LICH.get(), context -> {
            Identifier texture = Identifier.fromNamespaceAndPath(BMDConstants.MOD_ID, "textures/entity/lich.png");
            return new SimpleLivingGeoRenderer<>(
                    context,
                    new GeoModel<>(
                            lichEntity -> Identifier.fromNamespaceAndPath(BMDConstants.MOD_ID, "lich"),
                            entity -> texture,
                            Identifier.fromNamespaceAndPath(BMDConstants.MOD_ID, "lich"),
                            new LichCodeAnimations(),
                            RenderTypes::entityCutout
                    ),
                    new BoundedLighting<>(5),
                    new LichBoneLight(),
                    new EternalNightRenderer(),
                    null,
                    null,
                    true,
                    true
            );
        });

        EntityRendererRegistry.register(BMDEntities.OBSIDILITH.get(), context -> {
            ObsidilithBoneLight runeColorHandler = new ObsidilithBoneLight();
            GeoModel<ObsidilithEntity> modelProvider = new GeoModel<>(
                    entity -> Identifier.fromNamespaceAndPath(BMDConstants.MOD_ID, "obsidilith"),
                    entity -> Identifier.fromNamespaceAndPath(BMDConstants.MOD_ID, "textures/entity/obsidilith.png"),
                    Identifier.fromNamespaceAndPath(BMDConstants.MOD_ID, "obsidilith"),
                    (animatable, partialTick, snapshots, geoModel) -> {},
                    RenderTypes::entityCutoutCull
            );
            ObsidilithArmorRenderer armorRenderer = new ObsidilithArmorRenderer();
            return new SimpleLivingGeoRenderer<>(
                    context,
                    modelProvider,
                    null,
                    runeColorHandler,
                    null,
                    armorRenderer,
                    null,
                    false,
                    true
            );
        });

        EntityRendererRegistry.register(BMDEntities.COMET.get(), context ->
                new SimpleLivingGeoRenderer<>(
                        context,
                        new GeoModel<>(
                                geoAnimatable -> Identifier.fromNamespaceAndPath(BMDConstants.MOD_ID, "comet"),
                                entity -> Identifier.fromNamespaceAndPath(BMDConstants.MOD_ID, "textures/entity/comet.png"),
                                Identifier.fromNamespaceAndPath(BMDConstants.MOD_ID, "comet"),
                                new CometCodeAnimations(),
                                RenderTypes::entityCutoutCull
                        ),
                        new FullRenderLight<>(),
                        null,
                        new ConditionalRenderer<>(
                                new WeakHashPredicate<>(() -> new FrameLimiter(60f, pauseSecondTimer)::canDoFrame),
                                new LerpedPosRenderer<>(vec3 -> ParticleFactories.cometTrail().build(vec3.add(RandomUtils.randVec().scale(0.5)), Vec3.ZERO))
                        ),
                        null,
                        null,
                        true,
                        false
                )
        );

        EntityRendererRegistry.register(BMDEntities.SOUL_STAR.get(), context ->
                new ThrownItemRenderer<>(context, 1.0f, true));

        EntityRendererRegistry.register(BMDEntities.CHARGED_ENDER_PEARL.get(), ThrownItemRenderer::new);

        Identifier missileTexture = Identifier.fromNamespaceAndPath(BMDConstants.MOD_ID, "textures/entity/blue_magic_missile.png");
        RenderType magicMissileRenderType = RenderTypes.entityCutout(missileTexture);
        EntityRendererRegistry.register(BMDEntities.MAGIC_MISSILE.get(), context ->
                new SimpleEntityRenderer<>(
                        context,
                        new CompositeRenderer<>(
                                new BillboardRenderer<>(magicMissileRenderType, f -> 0.5f),
                                new ConditionalRenderer<>(
                                        new WeakHashPredicate<>(() -> new FrameLimiter(20f, pauseSecondTimer)::canDoFrame),
                                        new LerpedPosRenderer<>(vec3 -> ParticleFactories.soulFlame().build(vec3.add(RandomUtils.randVec().scale(0.25)), Vec3.ZERO))
                                )
                        ),
                        entity -> missileTexture,
                        new FullRenderLight<>()
                )
        );

        EntityRendererRegistry.register(BMDEntities.GAUNTLET.get(), context -> {
            GeoModel<GauntletEntity> modelProvider = new GeoModel<>(
                    entity -> Identifier.fromNamespaceAndPath(BMDConstants.MOD_ID, "gauntlet"),
                    new GauntletTextureProvider(),
                    Identifier.fromNamespaceAndPath(BMDConstants.MOD_ID, "gauntlet"),
                    new GauntletCodeAnimations(),
                    RenderTypes::entityCutoutCull
            );
            GauntletEnergyRenderer energyRenderer = new GauntletEnergyRenderer();
            GauntletOverlay overlayOverride = new GauntletOverlay();
            return new SimpleLivingGeoRenderer<>(
                    context,
                    modelProvider,
                    null,
                    null,
                    new CompositeRenderer<>(
                            new GauntletLaserRenderer(),
                            new ConditionalRenderer<>(
                                    new WeakHashPredicate<>(() -> new FrameLimiter(20f, pauseSecondTimer)::canDoFrame),
                                    new LaserParticleRenderer()
                            )
                    ),
                    energyRenderer,
                    overlayOverride,
                    false,
                    true
            );
        });

        EntityRendererRegistry.register(BMDEntities.VOID_BLOSSOM.get(), context -> {
            Identifier texture = Identifier.fromNamespaceAndPath(BMDConstants.MOD_ID, "textures/entity/void_blossom.png");
            GeoModel<VoidBlossomEntity> modelProvider = new GeoModel<>(
                    entity -> Identifier.fromNamespaceAndPath(BMDConstants.MOD_ID, "void_blossom"),
                    entity -> texture,
                    Identifier.fromNamespaceAndPath(BMDConstants.MOD_ID, "void_blossom"),
                    new VoidBlossomCodeAnimations(),
                    RenderTypes::entityCutoutCull
            );
            VoidBlossomBoneLight boneLight = new VoidBlossomBoneLight();
            NoRedOnDeathOverlay overlay = new NoRedOnDeathOverlay();
            return new SimpleLivingGeoRenderer<>(
                    context,
                    modelProvider,
                    null,
                    boneLight,
                    new VoidBlossomSpikeRenderer(),
                    null,
                    overlay,
                    false,
                    true
            );
        });

        EntityRendererRegistry.register(BMDEntities.SPORE_BALL.get(), context -> {
            SporeBallOverlay explosionFlasher = new SporeBallOverlay();
            return new SimpleLivingGeoRenderer<>(
                    context,
                    new GeoModel<>(
                            geoAnimatable -> Identifier.fromNamespaceAndPath(BMDConstants.MOD_ID, "comet"),
                            entity -> Identifier.fromNamespaceAndPath(BMDConstants.MOD_ID, "textures/entity/spore.png"),
                            Identifier.fromNamespaceAndPath(BMDConstants.MOD_ID, "comet"),
                            new SporeCodeAnimations(),
                            RenderTypes::entityCutoutCull
                    ),
                    new FullRenderLight<>(),
                    null,
                    new CompositeRenderer<>(
                            new ConditionalRenderer<>(
                                    new WeakHashPredicate<>(() -> new FrameLimiter(60f, pauseSecondTimer)::canDoFrame),
                                    new LerpedPosRenderer<>(vec3 -> {
                                        ClientParticleBuilder projectileParticles = new ClientParticleBuilder(BMDParticles.OBSIDILITH_BURST)
                                                .color(Vec3Colors.GREEN)
                                                .colorVariation(0.4)
                                                .scale(0.5f)
                                                .brightness(BMDParticles.FULL_BRIGHT);
                                        projectileParticles.build(vec3.add(RandomUtils.randVec().scale(0.25)), VecUtils.yAxis.scale(0.1));
                                    })
                            ),
                            new SporeBallSizeRenderer()
                    ),
                    null,
                    explosionFlasher,
                    true,
                    false
            );
        });

        Identifier petalTexture = Identifier.fromNamespaceAndPath(BMDConstants.MOD_ID, "textures/entity/petal_blade.png");
        RenderType petalBladeRenderType = RenderTypes.entityCutout(petalTexture);
        EntityRendererRegistry.register(BMDEntities.PETAL_BLADE.get(), context ->
                new SimpleEntityRenderer<>(
                        context,
                        new CompositeRenderer<>(
                                new PetalBladeRenderer(petalBladeRenderType),
                                new ConditionalRenderer<>(
                                        new WeakHashPredicate<>(() -> new FrameLimiter(30f, pauseSecondTimer)::canDoFrame),
                                        new PetalBladeParticleRenderer<>()
                                )
                        ),
                        entity -> petalTexture,
                        new FullRenderLight<>()
                )
        );
    }
}
