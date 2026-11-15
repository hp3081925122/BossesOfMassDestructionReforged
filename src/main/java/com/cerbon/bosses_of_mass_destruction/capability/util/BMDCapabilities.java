package com.cerbon.bosses_of_mass_destruction.capability.util;

import com.cerbon.bosses_of_mass_destruction.attachment.BMDAttachments;
import com.cerbon.bosses_of_mass_destruction.attachment.saved_data.LevelChunkBlockCache;
import com.cerbon.bosses_of_mass_destruction.capability.ChunkBlockCache;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;

import java.util.List;
import java.util.Optional;

public class BMDCapabilities {
    public static Optional<ChunkBlockCache> getChunkBlockCache(Level level) {
        return Optional.of(LevelChunkBlockCache.get(level));
    }

    public static List<Vec3> getPlayerPositions(ServerPlayer player) {
        return BMDAttachments.getPlayerPositions(player);
    }
}
