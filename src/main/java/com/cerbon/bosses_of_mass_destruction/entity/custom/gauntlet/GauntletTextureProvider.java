package com.cerbon.bosses_of_mass_destruction.entity.custom.gauntlet;

import com.cerbon.bosses_of_mass_destruction.client.render.ITextureProvider;
import com.cerbon.bosses_of_mass_destruction.util.BMDConstants;
import net.minecraft.resources.Identifier;

public class GauntletTextureProvider implements ITextureProvider<GauntletEntity> {
    private static final Identifier HURT_TEXTURE = Identifier.fromNamespaceAndPath(BMDConstants.MOD_ID, "textures/entity/gauntlet_hurt.png");
    private static final Identifier NORMAL_TEXTURE = Identifier.fromNamespaceAndPath(BMDConstants.MOD_ID, "textures/entity/gauntlet.png");

    @Override
    public Identifier getTexture(GauntletEntity entity) {
        return entity != null && entity.hurtTime > 0 ? HURT_TEXTURE : NORMAL_TEXTURE;
    }
}
