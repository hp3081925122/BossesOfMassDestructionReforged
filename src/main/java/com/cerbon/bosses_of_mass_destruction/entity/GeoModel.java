package com.cerbon.bosses_of_mass_destruction.entity;

import com.cerbon.bosses_of_mass_destruction.client.render.BMDDataTickets;
import com.cerbon.bosses_of_mass_destruction.client.render.ITextureProvider;
import com.cerbon.bosses_of_mass_destruction.entity.util.animation.ICodeAnimations;
import com.geckolib.animatable.GeoAnimatable;
import com.geckolib.renderer.base.BoneSnapshots;
import com.geckolib.renderer.base.GeoRenderState;
import net.minecraft.client.renderer.rendertype.RenderType;
import net.minecraft.resources.Identifier;
import org.jetbrains.annotations.Nullable;

import java.util.function.Function;

public class GeoModel<T extends GeoAnimatable> extends com.geckolib.model.GeoModel<T> {
    private final Function<T, Identifier> modelLocation;
    private final ITextureProvider<T> textureProvider;
    private final Identifier animationLocation;
    private final ICodeAnimations<T> codeAnimations;
    private final Function<Identifier, RenderType> renderType;

    public GeoModel(
            Function<T, Identifier> modelLocation,
            ITextureProvider<T> textureProvider,
            Identifier animationLocation,
            ICodeAnimations<T> codeAnimations,
            Function<Identifier, RenderType> renderType
    ) {
        this.modelLocation = modelLocation;
        this.textureProvider = textureProvider;
        this.animationLocation = animationLocation;
        this.codeAnimations = codeAnimations;
        this.renderType = renderType;
    }

    @Override
    @SuppressWarnings("unchecked")
    public Identifier getModelResource(GeoRenderState renderState) {
        T animatable = (T) renderState.getGeckolibData(BMDDataTickets.ANIMATABLE);
        return modelLocation.apply(animatable);
    }

    @Override
    @SuppressWarnings("unchecked")
    public Identifier getTextureResource(GeoRenderState renderState) {
        T animatable = (T) renderState.getGeckolibData(BMDDataTickets.ANIMATABLE);
        return textureProvider.getTexture(animatable);
    }

    @Override
    public Identifier getAnimationResource(T animatable) {
        return animationLocation;
    }

    @Override
    public void addAdditionalStateData(T animatable, @Nullable Object relatedObject, GeoRenderState renderState) {
        renderState.addGeckolibData(BMDDataTickets.ANIMATABLE, animatable);
    }

    public RenderType getRenderType(Identifier texture) {
        return renderType.apply(texture);
    }

    public void applyCodeAnimations(@Nullable T animatable, float partialTick, BoneSnapshots snapshots) {
        if (animatable != null && codeAnimations != null) {
            codeAnimations.animate(animatable, partialTick, snapshots, this);
        }
    }
}
