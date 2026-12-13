package com.cerbon.bosses_of_mass_destruction.block;

import com.cerbon.bosses_of_mass_destruction.block.custom.LevitationBlockEntity;
import com.cerbon.bosses_of_mass_destruction.block.custom.MobWardBlockEntity;
import com.cerbon.bosses_of_mass_destruction.block.custom.MonolithBlockEntity;
import com.cerbon.bosses_of_mass_destruction.block.custom.VoidBlossomSummonBlockEntity;
import com.cerbon.bosses_of_mass_destruction.block.custom.VoidLilyBlockEntity;
import com.cerbon.bosses_of_mass_destruction.internal.cerbons_api.api.registry.RegistryEntry;
import com.cerbon.bosses_of_mass_destruction.internal.cerbons_api.api.registry.ResourcefulRegistries;
import com.cerbon.bosses_of_mass_destruction.internal.cerbons_api.api.registry.ResourcefulRegistry;
import com.cerbon.bosses_of_mass_destruction.util.BMDConstants;
import net.fabricmc.fabric.api.object.builder.v1.block.entity.FabricBlockEntityTypeBuilder;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.level.block.entity.BlockEntityType;

public class BMDBlockEntities {
    public static final ResourcefulRegistry<BlockEntityType<?>> BLOCKS_ENTITIES =
            ResourcefulRegistries.create(BuiltInRegistries.BLOCK_ENTITY_TYPE, BMDConstants.MOD_ID);

    public static final RegistryEntry<BlockEntityType<MobWardBlockEntity>> MOB_WARD = BLOCKS_ENTITIES.register("mob_ward",
            () -> FabricBlockEntityTypeBuilder.create(MobWardBlockEntity::new, BMDBlocks.MOB_WARD.get()).build());

    public static final RegistryEntry<BlockEntityType<MonolithBlockEntity>> MONOLITH_BLOCK_ENTITY = BLOCKS_ENTITIES.register("monolith_block",
            () -> FabricBlockEntityTypeBuilder.create(MonolithBlockEntity::new, BMDBlocks.MONOLITH_BLOCK.get()).build());

    public static final RegistryEntry<BlockEntityType<LevitationBlockEntity>> LEVITATION_BLOCK_ENTITY = BLOCKS_ENTITIES.register("levitation_block",
            () -> FabricBlockEntityTypeBuilder.create(LevitationBlockEntity::new, BMDBlocks.LEVITATION_BLOCK.get()).build());

    public static final RegistryEntry<BlockEntityType<VoidBlossomSummonBlockEntity>> VOID_BLOSSOM_SUMMON_BLOCK_ENTITY = BLOCKS_ENTITIES.register("void_blossom_block",
            () -> FabricBlockEntityTypeBuilder.create(VoidBlossomSummonBlockEntity::new, BMDBlocks.VOID_BLOSSOM_SUMMON_BLOCK.get()).build());

    public static final RegistryEntry<BlockEntityType<VoidLilyBlockEntity>> VOID_LILY_BLOCK_ENTITY = BLOCKS_ENTITIES.register("void_lily",
            () -> FabricBlockEntityTypeBuilder.create(VoidLilyBlockEntity::new, BMDBlocks.VOID_LILY_BLOCK.get()).build());

    public static void register() {
        BLOCKS_ENTITIES.register();
    }
}
