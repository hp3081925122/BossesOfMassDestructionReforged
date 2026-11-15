package com.cerbon.bosses_of_mass_destruction.internal.cerbons_api.api.multipart_entities.entity;

import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.Entity;
import org.jetbrains.annotations.Nullable;

public interface MultipartAwareEntity extends MultipartEntity {
    EntityBounds getBounds();

    void onSetPos(double x, double y, double z);

    void setNextDamagedPart(@Nullable String part);

    default InteractionResult interact(Entity entity, InteractionHand hand, String part) {
        return InteractionResult.PASS;
    }
}
