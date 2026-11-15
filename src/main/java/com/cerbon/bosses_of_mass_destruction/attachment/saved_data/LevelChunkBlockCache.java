package com.cerbon.bosses_of_mass_destruction.attachment.saved_data;

import com.cerbon.bosses_of_mass_destruction.capability.ChunkBlockCache;
import com.cerbon.bosses_of_mass_destruction.util.BMDConstants;
import com.mojang.serialization.MapCodec;
import net.minecraft.resources.Identifier;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.saveddata.SavedData;
import net.minecraft.world.level.saveddata.SavedDataType;

public class LevelChunkBlockCache extends SavedData {
    private static final SavedDataType<LevelChunkBlockCache> TYPE = new SavedDataType<>(
            Identifier.fromNamespaceAndPath(BMDConstants.MOD_ID, "level_chunk_block_cache"),
            LevelChunkBlockCache::new,
            MapCodec.unitCodec(LevelChunkBlockCache::new),
            null
    );

    private static LevelChunkBlockCache clientInstance = new LevelChunkBlockCache();
    private ChunkBlockCache chunkBlockCache;

    public LevelChunkBlockCache() {
    }

    public static void resetClient() {
        clientInstance = new LevelChunkBlockCache();
    }

    public static ChunkBlockCache get(Level level) {
        LevelChunkBlockCache data = level.isClientSide()
                ? clientInstance
                : ((ServerLevel) level).getDataStorage().computeIfAbsent(TYPE);
        if (data.chunkBlockCache == null) {
            data.chunkBlockCache = new ChunkBlockCache();
        }
        return data.chunkBlockCache;
    }
}
