package com.cerbon.bosses_of_mass_destruction.client.render;

import com.geckolib.renderer.base.GeoRenderState;
import com.geckolib.renderer.base.RenderPassInfo;
import net.minecraft.client.renderer.OrderedSubmitNodeCollector;

public interface IRendererWithModel<T> {
    <R extends GeoRenderState> void submitWithModel(
            T entity,
            RenderPassInfo<R> renderPassInfo,
            OrderedSubmitNodeCollector renderTasks,
            float partialTicks,
            int packedLightIn,
            int packedOverlayIn,
            int renderColor
    );
}
