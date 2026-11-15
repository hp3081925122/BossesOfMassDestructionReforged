package com.cerbon.bosses_of_mass_destruction.client.render;

import com.cerbon.bosses_of_mass_destruction.projectile.PetalBladeProjectile;
import com.cerbon.bosses_of_mass_destruction.util.VanillaCopies;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.rendertype.RenderType;
import net.minecraft.client.renderer.state.level.CameraRenderState;

public class PetalBladeRenderer implements IRenderer<PetalBladeProjectile> {
    private final RenderType renderType;

    public PetalBladeRenderer(RenderType renderType) {
        this.renderType = renderType;
    }

    @Override
    public void render(
            PetalBladeProjectile entity,
            float yaw,
            float partialTicks,
            PoseStack poseStack,
            SubmitNodeCollector renderTasks,
            int light,
            CameraRenderState cameraState
    ) {
        float scale = 0.5f;
        poseStack.pushPose();
        poseStack.scale(scale, scale, scale);
        VanillaCopies.renderBillboard(
                poseStack,
                renderTasks,
                light,
                cameraState,
                renderType,
                Axis.ZP.rotationDegrees(-entity.getEntityData().get(PetalBladeProjectile.renderRotation))
        );
        poseStack.popPose();
    }
}
