package com.cerbon.bosses_of_mass_destruction.client.render;

import com.cerbon.bosses_of_mass_destruction.util.VanillaCopies;
import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.rendertype.RenderType;
import net.minecraft.client.renderer.state.level.CameraRenderState;
import net.minecraft.world.entity.Entity;
import org.joml.Quaternionf;

public class BillboardRenderer<T extends Entity> implements IRenderer<T> {
    private final RenderType renderType;
    private final ScaleFunction<T> scale;

    public BillboardRenderer(RenderType renderLayer, ScaleFunction<T> scale) {
        this.renderType = renderLayer;
        this.scale = scale;
    }

    @Override
    public void render(
            T entity,
            float yaw,
            float partialTicks,
            PoseStack poseStack,
            SubmitNodeCollector renderTasks,
            int light,
            CameraRenderState cameraState
    ) {
        float scaleValue = scale.apply(entity);
        poseStack.pushPose();
        poseStack.scale(scaleValue, scaleValue, scaleValue);
        VanillaCopies.renderBillboard(poseStack, renderTasks, light, cameraState, renderType, new Quaternionf());
        poseStack.popPose();
    }

    public interface ScaleFunction<T> {
        float apply(T entity);
    }
}
