package com.cerbon.bosses_of_mass_destruction.item;

import com.cerbon.bosses_of_mass_destruction.internal.cerbons_api.api.registry.RegistryEntry;
import com.cerbon.bosses_of_mass_destruction.internal.cerbons_api.api.registry.ResourcefulRegistries;
import com.cerbon.bosses_of_mass_destruction.internal.cerbons_api.api.registry.ResourcefulRegistry;
import com.cerbon.bosses_of_mass_destruction.util.BMDConstants;
import net.fabricmc.fabric.api.creativetab.v1.FabricCreativeModeTab;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;

public class BMDCreativeModeTabs {
    public static final ResourcefulRegistry<CreativeModeTab> CREATIVE_MODE_TABS =
            ResourcefulRegistries.create(BuiltInRegistries.CREATIVE_MODE_TAB, BMDConstants.MOD_ID);

    public static final RegistryEntry<CreativeModeTab> BOSSES_OF_MASS_DESTRUCTION = CREATIVE_MODE_TABS.register("bosses_of_mass_destruction",
            () -> FabricCreativeModeTab.builder()
                    .title(Component.translatable("itemGroup.bosses_of_mass_destruction.items"))
                    .icon(() -> new ItemStack(BMDItems.BLAZING_EYE.get()))
                    .build());

    public static void register() {
        CREATIVE_MODE_TABS.register();
    }
}
