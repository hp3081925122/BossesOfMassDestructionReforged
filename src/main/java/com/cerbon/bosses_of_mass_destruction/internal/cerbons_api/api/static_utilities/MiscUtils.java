package com.cerbon.bosses_of_mass_destruction.internal.cerbons_api.api.static_utilities;

import net.neoforged.fml.ModList;
import net.neoforged.fml.loading.FMLEnvironment;

public class MiscUtils {
    public static String getPlatformName() {
        return "NeoForge";
    }

    public static boolean isModLoaded(String modId) {
        return ModList.get().isLoaded(modId);
    }

    public static boolean isDevelopmentEnvironment() {
        return !FMLEnvironment.isProduction();
    }

    public static String getEnvironmentName() {
        return isDevelopmentEnvironment() ? "development" : "production";
    }
}
