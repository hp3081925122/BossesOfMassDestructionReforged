package com.cerbon.bosses_of_mass_destruction.client.render;

import com.geckolib.animation.AnimationProcessor;
import com.geckolib.animation.state.ControllerState;
import com.geckolib.cache.model.GeoBone;
import com.geckolib.cache.model.cuboid.CuboidGeoBone;
import com.geckolib.cache.model.cuboid.GeoCube;
import com.geckolib.constant.DataTickets;
import com.geckolib.renderer.base.BoneSnapshots;
import com.geckolib.renderer.base.GeoRenderState;
import com.geckolib.renderer.base.RenderPassInfo;
import com.geckolib.util.RenderUtil;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.util.ARGB;
import net.minecraft.util.Mth;
import org.jetbrains.annotations.Nullable;
import org.joml.Vector4f;

public final class GeoModelRenderHelper {
    private GeoModelRenderHelper() {
    }

    public static <R extends GeoRenderState> void applyAnimationControllers(RenderPassInfo<R> renderPassInfo, BoneSnapshots boneSnapshots) {
        ControllerState[] controllerStates = renderPassInfo.getOrDefaultGeckolibData(DataTickets.ANIMATION_CONTROLLER_STATES, new ControllerState[0]);
        for (ControllerState controllerState : controllerStates) {
            ControllerState safeState = controllerState.transitionTicks() <= 0 && controllerState.transitionTime() >= 0.0
                    ? new ControllerState(
                            controllerState.animationPoint(),
                            controllerState.prevAnimationPoint(),
                            -1.0,
                            controllerState.transitionTicks(),
                            controllerState.additive(),
                            controllerState.easingOverride(),
                            controllerState.renderState(),
                            controllerState.queryValues()
                    )
                    : controllerState;
            AnimationProcessor.createBoneSnapshots(safeState, boneSnapshots);
        }
    }

    public static <T, R extends GeoRenderState> void renderModelWithBoneLight(
            RenderPassInfo<R> renderPassInfo,
            PoseStack poseStack,
            VertexConsumer vertexConsumer,
            int packedLight,
            int packedOverlay,
            int renderColor,
            @Nullable IBoneLight<T> boneLight,
            @Nullable T animatable,
            float partialTicks
    ) {
        for (GeoBone bone : renderPassInfo.model().topLevelBones()) {
            renderBoneRecursively(renderPassInfo, poseStack, bone, vertexConsumer, packedLight, packedOverlay, renderColor, boneLight, animatable, partialTicks);
        }
    }

    private static <T, R extends GeoRenderState> void renderBoneRecursively(
            RenderPassInfo<R> renderPassInfo,
            PoseStack poseStack,
            GeoBone bone,
            VertexConsumer vertexConsumer,
            int packedLight,
            int packedOverlay,
            int renderColor,
            @Nullable IBoneLight<T> boneLight,
            @Nullable T animatable,
            float partialTicks
    ) {
        poseStack.pushPose();
        RenderUtil.prepMatrixForBoneAndUpdateListeners(poseStack, bone, renderPassInfo);

        int bonePackedLight = boneLight != null ? boneLight.getLightForBone(bone, packedLight, animatable, partialTicks) : packedLight;
        int boneRenderColor = renderColor;
        if (boneLight != null) {
            Vector4f rgba = new Vector4f(
                    ARGB.red(renderColor) / 255.0f,
                    ARGB.green(renderColor) / 255.0f,
                    ARGB.blue(renderColor) / 255.0f,
                    ARGB.alpha(renderColor) / 255.0f
            );
            Vector4f modified = boneLight.getColorForBone(bone, rgba, animatable, partialTicks);
            boneRenderColor = ARGB.color(
                    Mth.clamp((int) (modified.w * 255.0f), 0, 255),
                    Mth.clamp((int) (modified.x * 255.0f), 0, 255),
                    Mth.clamp((int) (modified.y * 255.0f), 0, 255),
                    Mth.clamp((int) (modified.z * 255.0f), 0, 255)
            );
        }

        bone.render(renderPassInfo, poseStack, vertexConsumer, bonePackedLight, packedOverlay, boneRenderColor);

        if (bone.frameSnapshot == null || !bone.frameSnapshot.areChildrenHidden()) {
            for (GeoBone child : bone.children()) {
                renderBoneRecursively(renderPassInfo, poseStack, child, vertexConsumer, bonePackedLight, packedOverlay, boneRenderColor, boneLight, animatable, partialTicks);
            }
        }
        poseStack.popPose();
    }

    public static <R extends GeoRenderState> void renderScaledCubesModel(
            RenderPassInfo<R> renderPassInfo,
            PoseStack poseStack,
            VertexConsumer vertexConsumer,
            int packedLight,
            int packedOverlay,
            int renderColor,
            float scaleX,
            float scaleY,
            float scaleZ
    ) {
        for (GeoBone bone : renderPassInfo.model().topLevelBones()) {
            renderScaledBoneRecursively(poseStack, bone, vertexConsumer, packedLight, packedOverlay, renderColor, scaleX, scaleY, scaleZ);
        }
    }

    private static void renderScaledBoneRecursively(
            PoseStack poseStack,
            GeoBone bone,
            VertexConsumer vertexConsumer,
            int packedLight,
            int packedOverlay,
            int renderColor,
            float scaleX,
            float scaleY,
            float scaleZ
    ) {
        poseStack.pushPose();
        RenderUtil.prepMatrixForBone(poseStack, bone);

        if ((bone.frameSnapshot == null || !bone.frameSnapshot.isHidden()) && bone instanceof CuboidGeoBone cuboidBone) {
            for (GeoCube cube : cuboidBone.cubes) {
                poseStack.pushPose();
                poseStack.scale(scaleX, scaleY, scaleZ);
                cube.render(poseStack, vertexConsumer, packedLight, packedOverlay, renderColor);
                poseStack.popPose();
            }
        }

        if (bone.frameSnapshot == null || !bone.frameSnapshot.areChildrenHidden()) {
            for (GeoBone child : bone.children()) {
                renderScaledBoneRecursively(poseStack, child, vertexConsumer, packedLight, packedOverlay, renderColor, scaleX, scaleY, scaleZ);
            }
        }
        poseStack.popPose();
    }
}
