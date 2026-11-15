package com.cerbon.bosses_of_mass_destruction.item;

import com.cerbon.bosses_of_mass_destruction.block.BMDBlocks;
import com.cerbon.bosses_of_mass_destruction.internal.cerbons_api.api.registry.RegistryEntry;
import com.cerbon.bosses_of_mass_destruction.internal.cerbons_api.api.registry.ResourcefulRegistries;
import com.cerbon.bosses_of_mass_destruction.internal.cerbons_api.api.registry.ResourcefulRegistry;
import com.cerbon.bosses_of_mass_destruction.item.custom.*;
import com.cerbon.bosses_of_mass_destruction.structure.structure_repair.GauntletStructureRepair;
import com.cerbon.bosses_of_mass_destruction.structure.structure_repair.LichStructureRepair;
import com.cerbon.bosses_of_mass_destruction.structure.structure_repair.ObsidilithStructureRepair;
import com.cerbon.bosses_of_mass_destruction.structure.structure_repair.VoidBlossomStructureRepair;
import com.cerbon.bosses_of_mass_destruction.util.BMDConstants;
import net.minecraft.ChatFormatting;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Rarity;
import net.neoforged.bus.api.IEventBus;

import java.util.List;

public class BMDItems {
    public static final ResourcefulRegistry<Item> ITEMS = ResourcefulRegistries.create(BuiltInRegistries.ITEM, BMDConstants.MOD_ID);

    public static final RegistryEntry<Item> SOUL_STAR = ITEMS.registerWithKey("soul_star", key ->
            new SoulStarItem(new Item.Properties().setId(key)));

    public static final RegistryEntry<Item> ANCIENT_ANIMA = ITEMS.registerWithKey("ancient_anima", key ->
            new MaterialItem(new Item.Properties().rarity(Rarity.RARE).setId(key)));

    public static final RegistryEntry<Item> BLAZING_EYE = ITEMS.registerWithKey("blazing_eye", key ->
            new MaterialItem(new Item.Properties().rarity(Rarity.RARE).fireResistant().setId(key)));

    public static final RegistryEntry<Item> OBSIDIAN_HEART = ITEMS.registerWithKey("obsidian_heart", key ->
            new MaterialItem(new Item.Properties().rarity(Rarity.RARE).fireResistant().setId(key)));

    public static final RegistryEntry<Item> EARTHDIVE_SPEAR = ITEMS.registerWithKey("earthdive_spear", key ->
            new EarthdiveSpear(new Item.Properties()
                    .fireResistant()
                    .durability(250)
                    .attributes(EarthdiveSpear.createAttributes())
                    .enchantable(1)
                    .setId(key)));

    public static final RegistryEntry<Item> VOID_THORN = ITEMS.registerWithKey("void_thorn", key ->
            new MaterialItem(new Item.Properties().rarity(Rarity.RARE).fireResistant().setId(key)));

    public static final RegistryEntry<Item> CRYSTAL_FRUIT = ITEMS.registerWithKey("crystal_fruit", key ->
            new CrystalFruitItem(new Item.Properties()
                    .rarity(Rarity.RARE)
                    .fireResistant()
                    .food(BMDFoods.CRYSTAL_FRUIT, BMDFoods.CRYSTAL_FRUIT_CONSUMABLE)
                    .setId(key)));

    public static final RegistryEntry<Item> CHARGED_ENDER_PEARL = ITEMS.registerWithKey("charged_ender_pearl", key ->
            new ChargedEnderPearlItem(new Item.Properties().fireResistant().stacksTo(1).setId(key)));

    public static final RegistryEntry<Item> BRIMSTONE_NECTAR = ITEMS.registerWithKey("brimstone_nectar", key ->
            new BrimstoneNectarItem(new Item.Properties().rarity(Rarity.RARE).fireResistant().setId(key), List.of(
                    new GauntletStructureRepair(), new LichStructureRepair(), new ObsidilithStructureRepair(), new VoidBlossomStructureRepair())));

    public static final RegistryEntry<Item> OBSIDILITH_RUNE = ITEMS.registerWithKey("obsidilith_rune", key ->
            new BlockItem(BMDBlocks.OBSIDILITH_RUNE.get(), new Item.Properties().useBlockDescriptionPrefix().setId(key)));

    public static final RegistryEntry<Item> CHISELED_STONE_ALTAR = ITEMS.registerWithKey("chiseled_stone_altar", key ->
            new BlockItem(BMDBlocks.CHISELED_STONE_ALTAR.get(), new Item.Properties().useBlockDescriptionPrefix().setId(key)));

    public static final RegistryEntry<Item> VOID_BLOSSOM = ITEMS.registerWithKey("void_blossom", key ->
            new BlockItem(BMDBlocks.VOID_BLOSSOM.get(), new Item.Properties().useBlockDescriptionPrefix().setId(key)));

    public static final RegistryEntry<Item> VINE_WALL = ITEMS.registerWithKey("vine_wall", key ->
            new BlockItem(BMDBlocks.VINE_WALL.get(), new Item.Properties().useBlockDescriptionPrefix().setId(key)));

    public static final RegistryEntry<Item> OBSIDILITH_SUMMON_BLOCK = ITEMS.registerWithKey("obsidilith_end_frame", key ->
            new BlockItem(BMDBlocks.OBSIDILITH_SUMMON_BLOCK.get(), new Item.Properties().useBlockDescriptionPrefix().setId(key)));

    public static final RegistryEntry<Item> GAUNTLET_BLACKSTONE = ITEMS.registerWithKey("gauntlet_blackstone", key ->
            new BlockItem(BMDBlocks.GAUNTLET_BLACKSTONE.get(), new Item.Properties().useBlockDescriptionPrefix().setId(key)));

    public static final RegistryEntry<Item> SEALED_BLACKSTONE = ITEMS.registerWithKey("sealed_blackstone", key ->
            new BlockItem(BMDBlocks.SEALED_BLACKSTONE.get(), new Item.Properties().useBlockDescriptionPrefix().setId(key)));

    public static final RegistryEntry<Item> MOB_WARD = ITEMS.registerWithKey("mob_ward", key ->
            new TooltipBlockItem(BMDBlocks.MOB_WARD.get(),
                    new Item.Properties().useBlockDescriptionPrefix().setId(key),
                    List.of("item.bosses_of_mass_destruction.mob_ward.tooltip"),
                    ChatFormatting.DARK_GRAY));

    public static final RegistryEntry<Item> MONOLITH_BLOCK = ITEMS.registerWithKey("monolith_block", key ->
            new TooltipBlockItem(BMDBlocks.MONOLITH_BLOCK.get(),
                    new Item.Properties().useBlockDescriptionPrefix().setId(key),
                    List.of("item.bosses_of_mass_destruction.monolith_block.tooltip_0", "item.bosses_of_mass_destruction.monolith_block.tooltip_1"),
                    ChatFormatting.DARK_GRAY));

    public static final RegistryEntry<Item> LEVITATION_BLOCK = ITEMS.registerWithKey("levitation_block", key ->
            new TooltipBlockItem(BMDBlocks.LEVITATION_BLOCK.get(),
                    new Item.Properties().useBlockDescriptionPrefix().setId(key),
                    List.of("item.bosses_of_mass_destruction.levitation_block.tooltip"),
                    ChatFormatting.DARK_GRAY));

    public static final RegistryEntry<Item> VOID_BLOSSOM_SUMMON_BLOCK = ITEMS.registerWithKey("void_blossom_block", key ->
            new BlockItem(BMDBlocks.VOID_BLOSSOM_SUMMON_BLOCK.get(), new Item.Properties().useBlockDescriptionPrefix().setId(key)));

    public static final RegistryEntry<Item> VOID_LILY = ITEMS.registerWithKey("void_lily", key ->
            new TooltipBlockItem(BMDBlocks.VOID_LILY_BLOCK.get(),
                    new Item.Properties().useBlockDescriptionPrefix().setId(key),
                    List.of("block.bosses_of_mass_destruction.void_lily.tooltip"),
                    ChatFormatting.DARK_GRAY));

    public static void register(IEventBus eventBus) {
        ITEMS.register(eventBus);
    }
}
