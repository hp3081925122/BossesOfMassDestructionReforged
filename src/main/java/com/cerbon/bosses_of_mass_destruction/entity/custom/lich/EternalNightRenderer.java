package com.cerbon.bosses_of_mass_destruction.entity.custom.lich;

import com.cerbon.bosses_of_mass_destruction.client.render.IRenderer;
import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.state.level.CameraRenderState;
import net.minecraft.world.clock.ClockNetworkState;
import net.minecraft.world.level.Level;

import java.util.Map;

public class EternalNightRenderer implements IRenderer<LichEntity> {
    @Override
    public void render(
            LichEntity entity,
            float yaw,
            float partialTicks,
            PoseStack poseStack,
            SubmitNodeCollector renderTasks,
            int light,
            CameraRenderState cameraState
    ) {
        Level level = entity.level();
        boolean isAddedToWorld = level.getEntity(entity.getId()) != null;

        if (entity.shouldSetToNighttime && level instanceof ClientLevel clientLevel && isAddedToWorld) {
            clientLevel.dimensionType().defaultClock().ifPresent(clock -> {
                long cur = clientLevel.clockManager().getTotalTicks(clock);
                long next = LichUtils.timeToNighttime(cur);
                if (next != cur) {
                    clientLevel.clockManager().handleUpdates(
                            clientLevel.getGameTime(),
                            Map.of(clock, new ClockNetworkState(next, clientLevel.clockManager().getPartialTick(clock), 1.0F))
                    );
                }
            });
        }
    }
}
