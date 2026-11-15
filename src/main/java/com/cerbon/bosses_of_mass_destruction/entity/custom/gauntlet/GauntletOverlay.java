package com.cerbon.bosses_of_mass_destruction.entity.custom.gauntlet;

import com.cerbon.bosses_of_mass_destruction.client.render.IOverlayOverride;
import net.minecraft.client.renderer.texture.OverlayTexture;

public class GauntletOverlay implements IOverlayOverride<GauntletEntity> {
    @Override
    public int getOverlay(GauntletEntity entity, float partialTicks) {
        if (entity == null) {
            return OverlayTexture.pack(OverlayTexture.u(0f), OverlayTexture.v(false));
        }
        float deathProgress = entity.deathTime == 0 ? 0f : (entity.deathTime + partialTicks) / ServerGauntletDeathHandler.deathAnimationTime;
        float flash = (float) Math.sin((double) deathProgress * 50) * 0.1f + deathProgress * 0.9f;
        return OverlayTexture.pack(OverlayTexture.u(flash), OverlayTexture.v(entity.hurtTime > 0));
    }
}
