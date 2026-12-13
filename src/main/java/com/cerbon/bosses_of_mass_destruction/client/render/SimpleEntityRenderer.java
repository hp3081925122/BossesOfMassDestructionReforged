package com.cerbon.bosses_of_mass_destruction.client.render;

import com.geckolib.constant.DataTickets;
import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.entity.EntityRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.state.EntityRenderState;
import net.minecraft.client.renderer.state.level.CameraRenderState;
import net.minecraft.core.BlockPos;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.Entity;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public class SimpleEntityRenderer<T extends Entity> extends EntityRenderer<T, EntityRenderState> {
    private final IRenderer<T> renderer;
    private final ITextureProvider<T> textureProvider;
    private final @Nullable IRenderLight<T> brightness;

    public SimpleEntityRenderer(
            EntityRendererProvider.Context renderManager,
            IRenderer<T> renderer,
            ITextureProvider<T> textureProvider,
            @Nullable IRenderLight<T> brightness
    ) {
        super(renderManager);
        this.renderer = renderer;
        this.textureProvider = textureProvider;
        this.brightness = brightness;
    }

    @Override
    public @NotNull EntityRenderState createRenderState() {
        return new EntityRenderState();
    }

    @Override
    public void extractRenderState(@NotNull T entity, @NotNull EntityRenderState state, float partialTick) {
        super.extractRenderState(entity, state, partialTick);
        state.addGeckolibData(BMDDataTickets.ENTITY, entity);
        state.addGeckolibData(BMDDataTickets.ENTITY_YAW, Mth.lerp(partialTick, entity.yRotO, entity.getYRot()));
        state.addGeckolibData(DataTickets.PARTIAL_TICK, partialTick);
    }

    @Override
    @SuppressWarnings("unchecked")
    public void submit(
            @NotNull EntityRenderState state,
            @NotNull PoseStack poseStack,
            @NotNull SubmitNodeCollector submitNodeCollector,
            @NotNull CameraRenderState camera
    ) {
        T entity = (T) state.getGeckolibData(BMDDataTickets.ENTITY);
        float yaw = state.getOrDefaultGeckolibData(BMDDataTickets.ENTITY_YAW, 0.0f);
        if (entity != null) {
            poseStack.pushPose();
            renderer.render(entity, yaw, state.getPartialTick(), poseStack, submitNodeCollector, state.lightCoords, camera);
            poseStack.popPose();
        }
        super.submit(state, poseStack, submitNodeCollector, camera);
    }

    public ITextureProvider<T> getTextureProvider() {
        return textureProvider;
    }

    @Override
    protected int getBlockLightLevel(@NotNull T entity, @NotNull BlockPos pos) {
        return brightness != null ? brightness.getBlockLight(entity, pos) : super.getBlockLightLevel(entity, pos);
    }
}
