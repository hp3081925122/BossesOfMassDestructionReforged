package com.cerbon.bosses_of_mass_destruction.internal.cerbons_api.api.general.event;

import com.cerbon.bosses_of_mass_destruction.util.BMDConstants;
import com.mojang.serialization.MapCodec;
import net.minecraft.resources.Identifier;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.saveddata.SavedData;
import net.minecraft.world.level.saveddata.SavedDataType;

public class LevelEventScheduler extends SavedData {
    private static final SavedDataType<LevelEventScheduler> TYPE = new SavedDataType<>(
            Identifier.fromNamespaceAndPath(BMDConstants.MOD_ID, "event_scheduler"),
            LevelEventScheduler::new,
            MapCodec.unitCodec(LevelEventScheduler::new),
            null
    );
    private static volatile LevelEventScheduler clientInstance = new LevelEventScheduler();
    private final EventScheduler eventScheduler = new EventScheduler();

    public LevelEventScheduler() {
    }

    public static void resetClient() {
        clientInstance = new LevelEventScheduler();
    }

    public static EventScheduler get(Level level) {
        if (level.isClientSide()) {
            return clientInstance.eventScheduler;
        }
        return ((ServerLevel) level).getDataStorage().computeIfAbsent(TYPE).eventScheduler;
    }
}
