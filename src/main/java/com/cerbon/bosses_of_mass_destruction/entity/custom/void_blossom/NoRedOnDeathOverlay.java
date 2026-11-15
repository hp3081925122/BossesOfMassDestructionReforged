package com.cerbon.bosses_of_mass_destruction.entity.custom.void_blossom;

import com.cerbon.bosses_of_mass_destruction.client.render.IOverlayOverride;
import net.minecraft.client.renderer.texture.OverlayTexture;

public class NoRedOnDeathOverlay implements IOverlayOverride<VoidBlossomEntity> {
    @Override
    public int getOverlay(VoidBlossomEntity entity, float partialTicks) {
        if (entity == null) {
            return OverlayTexture.pack(OverlayTexture.u(0f), OverlayTexture.v(false));
        }
        return OverlayTexture.pack(OverlayTexture.u(0f), OverlayTexture.v(entity.hurtTime > 0 && !entity.isDeadOrDying()));
    }
}
