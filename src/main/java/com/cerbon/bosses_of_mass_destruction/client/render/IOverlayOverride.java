package com.cerbon.bosses_of_mass_destruction.client.render;

public interface IOverlayOverride<T> {
    int getOverlay(T entity, float partialTicks);
}
