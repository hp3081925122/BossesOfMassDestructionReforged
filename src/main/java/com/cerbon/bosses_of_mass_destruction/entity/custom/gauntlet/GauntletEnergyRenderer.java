package com.cerbon.bosses_of_mass_destruction.entity.custom.gauntlet;

import com.cerbon.bosses_of_mass_destruction.client.render.GeoModelRenderHelper;
import com.cerbon.bosses_of_mass_destruction.client.render.IBoneLight;
import com.cerbon.bosses_of_mass_destruction.client.render.IRendererWithModel;
import com.cerbon.bosses_of_mass_destruction.util.BMDConstants;
import com.geckolib.renderer.base.GeoRenderState;
import com.geckolib.renderer.base.RenderPassInfo;
import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.renderer.OrderedSubmitNodeCollector;
import net.minecraft.client.renderer.rendertype.RenderType;
import net.minecraft.client.renderer.rendertype.RenderTypes;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.resources.Identifier;
import net.minecraft.util.ARGB;
import net.minecraft.util.Mth;

public class GauntletEnergyRenderer implements IRendererWithModel<GauntletEntity> {
    private static final Identifier ARMOR_TEXTURE = Identifier.fromNamespaceAndPath(BMDConstants.MOD_ID, "textures/entity/obsidilith_armor.png");

    @Override
    public <R extends GeoRenderState> void submitWithModel(
            GauntletEntity entity,
            RenderPassInfo<R> renderPassInfo,
            OrderedSubmitNodeCollector renderTasks,
            float partialTicks,
            int packedLightIn,
            int packedOverlayIn,
            int renderColor
    ) {
        float renderAlpha = entity.energyShieldHandler.getRenderAlpha();
        if (renderAlpha <= 0.0f) {
            return;
        }

        float renderAge = entity.tickCount + partialTicks;
        float textureOffset = (renderAge * 0.01f) % 1.0f;
        RenderType swirlType = RenderTypes.energySwirl(ARMOR_TEXTURE, textureOffset, textureOffset);

        float lerpedAlpha = Mth.clamp(Mth.lerp(partialTicks, renderAlpha - 0.1f, renderAlpha), 0.0f, 1.0f);
        int colour = ARGB.colorFromFloat(
                lerpedAlpha,
                0.8f * lerpedAlpha,
                0.2f * lerpedAlpha,
                0.2f * lerpedAlpha
        );

        OrderedSubmitNodeCollector ordered = renderTasks instanceof net.minecraft.client.renderer.SubmitNodeCollector snc ? snc.order(1) : renderTasks;
        ordered.submitCustomGeometry(renderPassInfo.poseStack(), swirlType, (pose, vertexConsumer) -> {
            PoseStack poseStack = renderPassInfo.poseStack();
            poseStack.pushPose();
            poseStack.last().set(pose);
            renderPassInfo.renderPosed(() -> GeoModelRenderHelper.renderScaledCubesModel(
                    renderPassInfo,
                    poseStack,
                    vertexConsumer,
                    IBoneLight.fullbright,
                    OverlayTexture.NO_OVERLAY,
                    colour,
                    1.1f,
                    1.05f,
                    1.1f
            ));
            poseStack.popPose();
        });
    }
}
