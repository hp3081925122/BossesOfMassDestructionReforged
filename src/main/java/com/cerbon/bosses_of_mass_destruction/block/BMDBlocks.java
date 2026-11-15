package com.cerbon.bosses_of_mass_destruction.block;

import com.cerbon.bosses_of_mass_destruction.block.custom.*;
import com.cerbon.bosses_of_mass_destruction.internal.cerbons_api.api.registry.RegistryEntry;
import com.cerbon.bosses_of_mass_destruction.internal.cerbons_api.api.registry.ResourcefulRegistries;
import com.cerbon.bosses_of_mass_destruction.internal.cerbons_api.api.registry.ResourcefulRegistry;
import com.cerbon.bosses_of_mass_destruction.util.BMDConstants;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.material.MapColor;
import net.neoforged.bus.api.IEventBus;

public class BMDBlocks {
    public static final ResourcefulRegistry<Block> BLOCKS = ResourcefulRegistries.create(BuiltInRegistries.BLOCK, BMDConstants.MOD_ID);

    public static final RegistryEntry<Block> OBSIDILITH_RUNE = BLOCKS.registerWithKey("obsidilith_rune", key ->
            new ObsidilithRuneBlock(BlockBehaviour.Properties.of().mapColor(MapColor.COLOR_BLACK).requiresCorrectToolForDrops().strength(50.0F, 1200.0F).setId(key)));

    public static final RegistryEntry<Block> VOID_BLOSSOM = BLOCKS.registerWithKey("void_blossom", key ->
            new VoidBlossomBlock(BlockBehaviour.Properties.of().mapColor(MapColor.COLOR_BLACK).instabreak().noCollision().lightLevel(value -> 11).sound(SoundType.SPORE_BLOSSOM).setId(key)));

    public static final RegistryEntry<Block> VINE_WALL = BLOCKS.registerWithKey("vine_wall", key ->
            new VineWallBlock(BlockBehaviour.Properties.of().mapColor(MapColor.COLOR_GREEN).sound(SoundType.WOOD).strength(2.0f, 6.0f).setId(key)));

    public static final RegistryEntry<Block> OBSIDILITH_SUMMON_BLOCK = BLOCKS.registerWithKey("obsidilith_end_frame", key ->
            new ObsidilithSummonBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.END_PORTAL_FRAME).setId(key)));

    public static final RegistryEntry<Block> GAUNTLET_BLACKSTONE = BLOCKS.registerWithKey("gauntlet_blackstone", key ->
            new GauntletBlackstoneBlock(BlockBehaviour.Properties.of().mapColor(MapColor.COLOR_BLACK).requiresCorrectToolForDrops().strength(50.0F, 1200.0F).setId(key)));

    public static final RegistryEntry<Block> SEALED_BLACKSTONE = BLOCKS.registerWithKey("sealed_blackstone", key ->
            new Block(BlockBehaviour.Properties.ofFullCopy(Blocks.BEDROCK).setId(key)));

    public static final RegistryEntry<Block> CHISELED_STONE_ALTAR = BLOCKS.registerWithKey("chiseled_stone_altar", key ->
            new ChiseledStoneAltarBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.BEDROCK).lightLevel(blockState -> blockState.getValue(BlockStateProperties.LIT) ? 11 : 0).setId(key)));

    public static final RegistryEntry<Block> MOB_WARD = BLOCKS.registerWithKey("mob_ward", key ->
            new MobWardBlock(BlockBehaviour.Properties.of().mapColor(MapColor.COLOR_BLACK).requiresCorrectToolForDrops().noOcclusion().lightLevel(value -> 15).strength(10.0F, 1200.0F).setId(key)));

    public static final RegistryEntry<Block> MONOLITH_BLOCK = BLOCKS.registerWithKey("monolith_block", key ->
            new MonolithBlock(BlockBehaviour.Properties.of().mapColor(MapColor.COLOR_BLACK).requiresCorrectToolForDrops().noOcclusion().lightLevel(value -> 4).strength(10.0F, 1200.0F).setId(key)));

    public static final RegistryEntry<Block> LEVITATION_BLOCK = BLOCKS.registerWithKey("levitation_block", key ->
            new LevitationBlock(BlockBehaviour.Properties.of().mapColor(MapColor.COLOR_BLUE).requiresCorrectToolForDrops().noOcclusion().lightLevel(value -> 4).strength(10.0F, 1200.0F).setId(key)));

    public static final RegistryEntry<Block> VOID_BLOSSOM_SUMMON_BLOCK = BLOCKS.registerWithKey("void_blossom_block", key ->
            new VoidBlossomSummonBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.BEDROCK).setId(key)));

    public static final RegistryEntry<Block> VOID_LILY_BLOCK = BLOCKS.registerWithKey("void_lily", key ->
            new VoidLilyBlock(BlockBehaviour.Properties.of().noCollision().randomTicks().instabreak().sound(SoundType.GRASS).lightLevel(value -> 8).setId(key)));

    public static void register(IEventBus eventBus) {
        BLOCKS.register(eventBus);
    }
}
