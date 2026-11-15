package com.cerbon.bosses_of_mass_destruction.client.render;

import com.geckolib.animatable.GeoAnimatable;
import com.geckolib.cache.model.BakedGeoModel;
import com.geckolib.model.GeoModel;
import com.geckolib.renderer.GeoBlockRenderer;
import com.geckolib.renderer.base.BoneSnapshots;
import com.geckolib.renderer.base.RenderPassInfo;
import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.renderer.OrderedSubmitNodeCollector;
import net.minecraft.client.renderer.blockentity.BlockEntityRendererProvider;
import net.minecraft.client.renderer.blockentity.state.BlockEntityRenderState;
import net.minecraft.client.renderer.feature.ModelFeatureRenderer;
import net.minecraft.client.renderer.rendertype.RenderType;
import net.minecraft.client.renderer.rendertype.RenderTypes;
import net.minecraft.resources.Identifier;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.phys.Vec3;
import org.jetbrains.annotations.Nullable;

public class BMDBlockEntityRenderer<T extends BlockEntity & GeoAnimatable> extends GeoBlockRenderer<T, BlockEntityRenderState> {
    private final @Nullable IBoneLight<T> iBoneLight;

    public BMDBlockEntityRenderer(BlockEntityRendererProvider.Context context, GeoModel<T> model, @Nullable IBoneLight<T> iBoneLight) {
        super(context, model);
        this.iBoneLight = iBoneLight;
    }

    @Override
    public @Nullable RenderType getRenderType(BlockEntityRenderState renderState, Identifier texture) {
        return RenderTypes.entityCutout(texture);
    }

    @Override
    public void extractRenderState(
            T blockEntity,
            BlockEntityRenderState renderState,
            float partialTick,
            Vec3 cameraPos,
            @Nullable ModelFeatureRenderer.CrumblingOverlay damageOverlayState
    ) {
        renderState.addGeckolibData(BMDDataTickets.ANIMATABLE, blockEntity);
        super.extractRenderState(blockEntity, renderState, partialTick, cameraPos, damageOverlayState);
    }

    @Override
    public void applyAnimationControllers(RenderPassInfo<BlockEntityRenderState> renderPassInfo, BoneSnapshots boneSnapshots) {
        GeoModelRenderHelper.applyAnimationControllers(renderPassInfo, boneSnapshots);
    }

    @Override
    @SuppressWarnings("unchecked")
    public void submitRenderTasks(RenderPassInfo<BlockEntityRenderState> renderPassInfo, OrderedSubmitNodeCollector renderTasks, @Nullable RenderType renderType) {
        if (renderType == null) {
            return;
        }
        BakedGeoModel model = renderPassInfo.model();
        if (model.isMissingno()) {
            this.submitMissingModelRender(renderPassInfo, renderTasks);
            return;
        }
        int packedLight = renderPassInfo.packedLight();
        int packedOverlay = renderPassInfo.packedOverlay();
        int renderColor = renderPassInfo.renderColor();
        T animatable = (T) renderPassInfo.getGeckolibData(BMDDataTickets.ANIMATABLE);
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
                    animatable,
                    partialTick
            ));
            poseStack.popPose();
        });
    }
}
