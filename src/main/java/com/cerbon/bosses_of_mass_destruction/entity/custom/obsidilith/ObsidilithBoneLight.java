package com.cerbon.bosses_of_mass_destruction.entity.custom.obsidilith;

import com.cerbon.bosses_of_mass_destruction.client.render.IBoneLight;
import com.cerbon.bosses_of_mass_destruction.internal.cerbons_api.api.static_utilities.Vec3Colors;
import com.geckolib.cache.model.GeoBone;
import net.minecraft.world.phys.Vec3;
import org.jetbrains.annotations.Nullable;
import org.joml.Vector4f;

public class ObsidilithBoneLight implements IBoneLight<ObsidilithEntity> {
    private final Vector4f defaultBoneColor = new Vector4f(0.5f, 0.5f, 0.5f, 1f);

    @Override
    public int getLightForBone(GeoBone bone, int packedLight, @Nullable ObsidilithEntity entity, float partialTicks) {
        if (bone.name().equals("middle_runes") && entity != null && entity.currentAttack > 0) {
            return IBoneLight.fullbright;
        }
        return packedLight;
    }

    @Override
    public Vector4f getColorForBone(GeoBone bone, Vector4f rgbaColor, @Nullable ObsidilithEntity entity, float partialTicks) {
        if (bone.name().equals("middle_runes") && entity != null) {
            return switch (entity.currentAttack) {
                case ObsidilithUtils.burstAttackStatus -> colorToVec4(Vec3Colors.ORANGE);
                case ObsidilithUtils.waveAttackStatus -> colorToVec4(Vec3Colors.RED);
                case ObsidilithUtils.spikeAttackStatus -> colorToVec4(Vec3Colors.COMET_BLUE);
                case ObsidilithUtils.anvilAttackStatus -> colorToVec4(Vec3Colors.ENDER_PURPLE);
                case ObsidilithUtils.pillarDefenseStatus -> colorToVec4(Vec3Colors.WHITE);
                default -> new Vector4f(defaultBoneColor);
            };
        }
        return rgbaColor;
    }

    private Vector4f colorToVec4(Vec3 color) {
        return new Vector4f((float) color.x, (float) color.y, (float) color.z, 1.0f);
    }
}
