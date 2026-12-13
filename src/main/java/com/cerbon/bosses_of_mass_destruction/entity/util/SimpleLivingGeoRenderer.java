package com.cerbon.bosses_of_mass_destruction.entity.util;

import com.cerbon.bosses_of_mass_destruction.client.render.*;
import com.geckolib.animatable.GeoAnimatable;
import com.geckolib.cache.model.BakedGeoModel;
import com.geckolib.model.GeoModel;
import com.geckolib.renderer.GeoEntityRenderer;
import com.geckolib.renderer.base.BoneSnapshots;
import com.geckolib.renderer.base.GeoRenderState;
import com.geckolib.renderer.base.GeoRenderer;
import com.geckolib.renderer.base.RenderPassInfo;
import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.renderer.OrderedSubmitNodeCollector;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.state.EntityRenderState;
import net.minecraft.client.renderer.rendertype.RenderType;
import net.minecraft.client.renderer.state.level.CameraRenderState;
import net.minecraft.core.BlockPos;
import net.minecraft.resources.Identifier;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public class SimpleLivingGeoRenderer<T extends Entity & GeoAnimatable> extends GeoEntityRenderer<T, EntityRenderState> {
    private final @Nullable IRenderLight<T> brightness;
    private final @Nullable IBoneLight<T> iBoneLight;
    private final @Nullable IRenderer<T> renderer;
    private final @Nullable IRendererWithModel<T> renderWithModel;
    private final @Nullable IOverlayOverride<T> overlayOverride;
    private final boolean deathRotation;
    private final boolean ignoreCulling;

    public SimpleLivingGeoRenderer(
            EntityRendererProvider.Context renderManager,
            GeoModel<T> model,
            @Nullable IRenderLight<T> brightness,
            @Nullable IBoneLight<T> iBoneLight,
            @Nullable IRenderer<T> renderer,
            @Nullable IRendererWithModel<T> renderWithModel,
            @Nullable IOverlayOverride<T> overlayOverride,
            boolean deathRotation,
            boolean ignoreCulling
    ) {
        super(renderManager, model);
        this.brightness = brightness;
        this.iBoneLight = iBoneLight;
        this.renderer = renderer;
        this.renderWithModel = renderWithModel;
        this.overlayOverride = overlayOverride;
        this.deathRotation = deathRotation;
        this.ignoreCulling = ignoreCulling;
    }

    @Override
    protected boolean affectedByCulling(@NotNull T entity) {
        return !ignoreCulling && super.affectedByCulling(entity);
    }

    @Override
    protected int getBlockLightLevel(@NotNull T entity, @NotNull BlockPos pos) {
        return brightness != null ? brightness.getBlockLight(entity, pos) : super.getBlockLightLevel(entity, pos);
    }

    @Override
    protected float calculateYRot(T animatable, float yHeadRot, float partialTick) {
        if (!(animatable instanceof LivingEntity) && animatable.getVehicle() == null) {
            return Mth.rotLerp(partialTick, animatable.yRotO, animatable.getYRot());
        }
        return super.calculateYRot(animatable, yHeadRot, partialTick);
    }

    @Override
    public @Nullable RenderType getRenderType(EntityRenderState renderState, Identifier texture) {
        if (!renderState.isInvisible && this.model instanceof com.cerbon.bosses_of_mass_destruction.entity.GeoModel<T> bmdModel) {
            return bmdModel.getRenderType(texture);
        }
        return super.getRenderType(renderState, texture);
    }

    @Override
    public void extractRenderState(T entity, EntityRenderState entityRenderState, float partialTick) {
        entityRenderState.addGeckolibData(BMDDataTickets.ENTITY, entity);
        entityRenderState.addGeckolibData(BMDDataTickets.ANIMATABLE, entity);
        entityRenderState.addGeckolibData(BMDDataTickets.ENTITY_YAW, Mth.lerp(partialTick, entity.yRotO, entity.getYRot()));
        super.extractRenderState(entity, entityRenderState, partialTick);
    }

    @Override
    public void applyAnimationControllers(RenderPassInfo<EntityRenderState> renderPassInfo, BoneSnapshots boneSnapshots) {
        GeoModelRenderHelper.applyAnimationControllers(renderPassInfo, boneSnapshots);
    }

    @Override
    @SuppressWarnings("unchecked")
    public void adjustModelBonesForRender(RenderPassInfo<EntityRenderState> renderPassInfo, BoneSnapshots snapshots) {
        if (this.model instanceof com.cerbon.bosses_of_mass_destruction.entity.GeoModel<T> bmdModel) {
            T entity = (T) renderPassInfo.getGeckolibData(BMDDataTickets.ENTITY);
            bmdModel.applyCodeAnimations(entity, renderPassInfo.renderState().getPartialTick(), snapshots);
        }
    }

    @Override
    @SuppressWarnings("unchecked")
    public void submit(
            EntityRenderState renderState,
            PoseStack poseStack,
            SubmitNodeCollector renderTasks,
            CameraRenderState cameraState
    ) {
        T entity = (T) renderState.getGeckolibData(BMDDataTickets.ENTITY);
        float yaw = renderState.getOrDefaultGeckolibData(BMDDataTickets.ENTITY_YAW, 0.0f);
        poseStack.pushPose();
        if (renderer != null && entity != null) {
            renderer.render(entity, yaw, renderState.getPartialTick(), poseStack, renderTasks, renderState.lightCoords, cameraState);
        }
        super.submit(renderState, poseStack, renderTasks, cameraState);
        poseStack.popPose();
    }

    @Override
    @SuppressWarnings("unchecked")
    public void submitRenderTasks(RenderPassInfo<EntityRenderState> renderPassInfo, OrderedSubmitNodeCollector renderTasks, @Nullable RenderType renderType) {
        BakedGeoModel bakedModel = renderPassInfo.model();
        if (renderType != null) {
            if (bakedModel.isMissingno()) {
                this.submitMissingModelRender(renderPassInfo, renderTasks);
                return;
            }
            int packedLight = renderPassInfo.packedLight();
            int packedOverlay = renderPassInfo.packedOverlay();
            int renderColor = renderPassInfo.renderColor();
            T entity = (T) renderPassInfo.getGeckolibData(BMDDataTickets.ENTITY);
            float partialTick = renderPassInfo.renderState().getPartialTick();

            renderTasks.submitCustomGeometry(renderPassInfo.poseStack(), renderType, (pose, vertexConsumer) -> {
                PoseStack poseStack = renderPassInfo.poseStack();
                poseStack.pushPose();
                poseStack.last().set(pose);
                renderPassInfo.renderPosed(() -> GeoModelRenderHelper.renderModelWithBoneLight(
                        renderPassInfo,
                        poseStack,
                        vertexConsumer,
                        packedLight,
                        packedOverlay,
                        renderColor,
                        iBoneLight,
                        entity,
                        partialTick
                ));
                poseStack.popPose();
            });
        }

        if (renderWithModel != null) {
            T entity = (T) renderPassInfo.getGeckolibData(BMDDataTickets.ENTITY);
            if (entity != null) {
                float partialTick = renderPassInfo.renderState().getPartialTick();
                int packedLight = renderPassInfo.packedLight();
                int packedOverlay = overlayOverride != null ? overlayOverride.getOverlay(entity, partialTick) : renderPassInfo.packedOverlay();
                int renderColor = renderPassInfo.renderColor();
                renderWithModel.submitWithModel(entity, renderPassInfo, renderTasks, partialTick, packedLight, packedOverlay, renderColor);
            }
        }
    }

    @Override
    public int getPackedOverlay(T animatable, @Nullable Void relatedObject, float u, float partialTick) {
        return overlayOverride != null ? overlayOverride.getOverlay(animatable, partialTick) : super.getPackedOverlay(animatable, relatedObject, u, partialTick);
    }

    @Override
    protected float getDeathMaxRotation(GeoRenderState renderState) {
        return deathRotation ? 90f : 0f;
    }
}
