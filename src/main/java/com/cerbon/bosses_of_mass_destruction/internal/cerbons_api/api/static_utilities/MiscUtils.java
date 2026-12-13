package com.cerbon.bosses_of_mass_destruction.internal.cerbons_api.api.static_utilities;

import net.fabricmc.loader.api.FabricLoader;

public class MiscUtils {
    public static String getPlatformName() {
        return "Fabric";
    }

    public static boolean isModLoaded(String modId) {
        return FabricLoader.getInstance().isModLoaded(modId);
    }

    public static boolean isDevelopmentEnvironment() {
        return FabricLoader.getInstance().isDevelopmentEnvironment();
    }

    public static String getEnvironmentName() {
        return isDevelopmentEnvironment() ? "development" : "production";
    }
}
