package com.cerbon.bosses_of_mass_destruction.entity.custom.obsidilith;

import com.cerbon.bosses_of_mass_destruction.client.render.GeoModelRenderHelper;
import com.cerbon.bosses_of_mass_destruction.client.render.IBoneLight;
import com.cerbon.bosses_of_mass_destruction.client.render.IRendererWithModel;
import com.cerbon.bosses_of_mass_destruction.internal.cerbons_api.api.static_utilities.Vec3Colors;
import com.cerbon.bosses_of_mass_destruction.internal.cerbons_api.api.static_utilities.VecUtils;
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
import net.minecraft.world.phys.Vec3;

import java.util.concurrent.ThreadLocalRandom;

public class ObsidilithArmorRenderer implements IRendererWithModel<ObsidilithEntity> {
    private static final Identifier ARMOR_TEXTURE = Identifier.fromNamespaceAndPath(BMDConstants.MOD_ID, "textures/entity/obsidilith_armor.png");

    @Override
    public <R extends GeoRenderState> void submitWithModel(
            ObsidilithEntity entity,
            RenderPassInfo<R> renderPassInfo,
            OrderedSubmitNodeCollector renderTasks,
            float partialTicks,
            int packedLightIn,
            int packedOverlayIn,
            int renderColor
    ) {
        if (!entity.isShielded()) {
            return;
        }

        float renderAge = entity.tickCount + partialTicks;
        float textureOffset = (renderAge * ThreadLocalRandom.current().nextFloat()) % 1.0f;
        RenderType swirlType = RenderTypes.energySwirl(ARMOR_TEXTURE, textureOffset, textureOffset);

        Vec3 color = getColor(entity).add(VecUtils.unit).normalize().scale(0.6);
        int colour = ARGB.colorFromFloat(1.0f, (float) color.x, (float) color.y, (float) color.z);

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
                    1.08f,
                    1.05f,
                    1.08f
            ));
            poseStack.popPose();
        });
    }

    private Vec3 getColor(ObsidilithEntity obsidilithEntity) {
        return switch (obsidilithEntity.currentAttack) {
            case ObsidilithUtils.burstAttackStatus -> Vec3Colors.ORANGE;
            case ObsidilithUtils.waveAttackStatus -> Vec3Colors.RED;
            case ObsidilithUtils.spikeAttackStatus -> Vec3Colors.COMET_BLUE;
            case ObsidilithUtils.anvilAttackStatus -> Vec3Colors.ENDER_PURPLE;
            case ObsidilithUtils.pillarDefenseStatus -> Vec3Colors.WHITE;
            default -> Vec3Colors.WHITE;
        };
    }
}
