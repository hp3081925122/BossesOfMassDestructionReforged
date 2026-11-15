package com.cerbon.bosses_of_mass_destruction.mixin.multipart_entities.client;

import com.cerbon.bosses_of_mass_destruction.internal.cerbons_api.api.multipart_entities.util.CompoundOrientedBox;
import com.cerbon.bosses_of_mass_destruction.internal.cerbons_api.api.multipart_entities.util.OrientedBox;
import net.minecraft.client.renderer.debug.EntityHitboxDebugRenderer;
import net.minecraft.gizmos.GizmoStyle;
import net.minecraft.gizmos.Gizmos;
import net.minecraft.util.ARGB;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(EntityHitboxDebugRenderer.class)
public class EntityHitboxDebugRendererMixin {
    @Unique
    private static final int[][] BMD_BOX_EDGES = {
            {0, 1}, {0, 2}, {0, 4},
            {1, 3}, {1, 5}, {2, 3},
            {2, 6}, {3, 7}, {4, 5},
            {4, 6}, {5, 7}, {6, 7}
    };

    @Inject(method = "showHitboxes", at = @At("TAIL"))
    private void bmd_drawOrientedBoxes(Entity entity, float partialTicks, boolean isServerEntity, CallbackInfo ci) {
        AABB box = entity.getBoundingBox();
        if (box instanceof CompoundOrientedBox compoundOrientedBox) {
            Vec3 offset = entity.getPosition(partialTicks).subtract(entity.position());
            int obbColor = ARGB.colorFromFloat(1.0F, 0.0F, 0.0F, 1.0F);
            int voxelColor = ARGB.colorFromFloat(1.0F, 0.0F, 1.0F, 0.0F);

            for (OrientedBox orientedBox : compoundOrientedBox) {
                Vec3[] vertices = orientedBox.getWorldVertices();
                for (int[] edge : BMD_BOX_EDGES) {
                    Gizmos.line(vertices[edge[0]].add(offset), vertices[edge[1]].add(offset), obbColor, 2.0F);
                }
            }

            compoundOrientedBox.toVoxelShape().forAllBoxes((minX, minY, minZ, maxX, maxY, maxZ) ->
                    Gizmos.cuboid(new AABB(minX, minY, minZ, maxX, maxY, maxZ).move(offset), GizmoStyle.stroke(voxelColor))
            );
        }
    }
}
