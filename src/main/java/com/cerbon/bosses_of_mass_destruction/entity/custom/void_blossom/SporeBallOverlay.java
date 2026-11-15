package com.cerbon.bosses_of_mass_destruction.entity.custom.void_blossom;

import com.cerbon.bosses_of_mass_destruction.client.render.IOverlayOverride;
import com.cerbon.bosses_of_mass_destruction.projectile.SporeBallProjectile;
import net.minecraft.client.renderer.texture.OverlayTexture;

public class SporeBallOverlay implements IOverlayOverride<SporeBallProjectile> {
    @Override
    public int getOverlay(SporeBallProjectile entity, float partialTicks) {
        if (entity == null) {
            return OverlayTexture.pack(OverlayTexture.u(0f), OverlayTexture.v(false));
        }
        float deathProgress = (!entity.impacted || entity.isRemoved()) ? 0f : (entity.impactedTicks + partialTicks) / SporeBallProjectile.explosionDelay;
        float scaledDeathProgress = (float) Math.pow(deathProgress, 2f);
        return OverlayTexture.pack(OverlayTexture.u(scaledDeathProgress), OverlayTexture.v(false));
    }
}
