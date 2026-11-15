package com.cerbon.bosses_of_mass_destruction.internal.cerbons_api.api.static_utilities;

import com.cerbon.bosses_of_mass_destruction.internal.cerbons_api.api.general.event.EventScheduler;
import com.cerbon.bosses_of_mass_destruction.internal.cerbons_api.api.general.event.LevelEventScheduler;
import net.minecraft.world.level.Level;

public class CapabilityUtils {
    public static EventScheduler getLevelEventScheduler(Level level) {
        return LevelEventScheduler.get(level);
    }
}
