package net.hyper.chiseled.datagen;

import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricBlockLootSubProvider;
import net.hyper.chiseled.registry.ChiseledBlocks;
import net.minecraft.core.HolderLookup;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.storage.loot.providers.number.ints.ContextIntProviders;

import java.util.concurrent.CompletableFuture;

public class ChiseledBlockLootGen extends FabricBlockLootSubProvider {
    public ChiseledBlockLootGen(FabricPackOutput packOutput, CompletableFuture<HolderLookup.Provider> registriesFuture) {
        super(packOutput, registriesFuture);
    }

    @Override
    public void generate() {
        dropSelf(ChiseledBlocks.STONE_WALL);
        dropSelf(ChiseledBlocks.POLISHED_STONE);
        dropSelf(ChiseledBlocks.POLISHED_STONE_STAIRS);
        dropSlab(ChiseledBlocks.POLISHED_STONE_SLAB);
        dropSelf(ChiseledBlocks.POLISHED_STONE_WALL);
        dropSelf(ChiseledBlocks.CUT_STONE_BRICKS);
        dropSelf(ChiseledBlocks.CRACKED_CUT_STONE_BRICKS);
        dropSelf(ChiseledBlocks.CUT_STONE_BRICK_STAIRS);
        dropSlab(ChiseledBlocks.CUT_STONE_BRICK_SLAB);
        dropSelf(ChiseledBlocks.MOSSY_CUT_STONE_BRICKS);
        dropSelf(ChiseledBlocks.MOSSY_CUT_STONE_BRICK_STAIRS);
        dropSlab(ChiseledBlocks.MOSSY_CUT_STONE_BRICK_SLAB);
        dropSelf(ChiseledBlocks.STONE_TILES);
        dropSelf(ChiseledBlocks.CRACKED_STONE_TILES);
        dropSelf(ChiseledBlocks.STONE_TILE_STAIRS);
        dropSlab(ChiseledBlocks.STONE_TILE_SLAB);
        dropSelf(ChiseledBlocks.STONE_TILE_WALL);
        dropSelf(ChiseledBlocks.MOSSY_STONE_TILES);
        dropSelf(ChiseledBlocks.MOSSY_STONE_TILE_STAIRS);
        dropSlab(ChiseledBlocks.MOSSY_STONE_TILE_SLAB);
        dropSelf(ChiseledBlocks.MOSSY_STONE_TILE_WALL);

        dropSelf(ChiseledBlocks.POLISHED_GRANITE_WALL);
        dropSelf(ChiseledBlocks.POLISHED_GRANITE_BRICKS);
        dropSelf(ChiseledBlocks.POLISHED_GRANITE_BRICK_STAIRS);
        dropSlab(ChiseledBlocks.POLISHED_GRANITE_BRICK_SLAB);
        dropSelf(ChiseledBlocks.POLISHED_GRANITE_BRICK_WALL);
        dropSelf(ChiseledBlocks.CUT_POLISHED_GRANITE_BRICKS);
        dropSelf(ChiseledBlocks.CUT_POLISHED_GRANITE_BRICK_STAIRS);
        dropSlab(ChiseledBlocks.CUT_POLISHED_GRANITE_BRICK_SLAB);
        dropSelf(ChiseledBlocks.POLISHED_GRANITE_TILES);
        dropSelf(ChiseledBlocks.POLISHED_GRANITE_TILE_STAIRS);
        dropSlab(ChiseledBlocks.POLISHED_GRANITE_TILE_SLAB);
        dropSelf(ChiseledBlocks.POLISHED_GRANITE_TILE_WALL);

        dropSelf(ChiseledBlocks.POLISHED_DIORITE_WALL);
        dropSelf(ChiseledBlocks.POLISHED_DIORITE_BRICKS);
        dropSelf(ChiseledBlocks.POLISHED_DIORITE_BRICK_STAIRS);
        dropSlab(ChiseledBlocks.POLISHED_DIORITE_BRICK_SLAB);
        dropSelf(ChiseledBlocks.POLISHED_DIORITE_BRICK_WALL);
        dropSelf(ChiseledBlocks.CUT_POLISHED_DIORITE_BRICKS);
        dropSelf(ChiseledBlocks.CUT_POLISHED_DIORITE_BRICK_STAIRS);
        dropSlab(ChiseledBlocks.CUT_POLISHED_DIORITE_BRICK_SLAB);
        dropSelf(ChiseledBlocks.POLISHED_DIORITE_TILES);
        dropSelf(ChiseledBlocks.POLISHED_DIORITE_TILE_STAIRS);
        dropSlab(ChiseledBlocks.POLISHED_DIORITE_TILE_SLAB);
        dropSelf(ChiseledBlocks.POLISHED_DIORITE_TILE_WALL);

        dropSelf(ChiseledBlocks.POLISHED_ANDESITE_WALL);
        dropSelf(ChiseledBlocks.POLISHED_ANDESITE_BRICKS);
        dropSelf(ChiseledBlocks.POLISHED_ANDESITE_BRICK_STAIRS);
        dropSlab(ChiseledBlocks.POLISHED_ANDESITE_BRICK_SLAB);
        dropSelf(ChiseledBlocks.POLISHED_ANDESITE_BRICK_WALL);
        dropSelf(ChiseledBlocks.CUT_POLISHED_ANDESITE_BRICKS);
        dropSelf(ChiseledBlocks.CUT_POLISHED_ANDESITE_BRICK_STAIRS);
        dropSlab(ChiseledBlocks.CUT_POLISHED_ANDESITE_BRICK_SLAB);
        dropSelf(ChiseledBlocks.POLISHED_ANDESITE_TILES);
        dropSelf(ChiseledBlocks.POLISHED_ANDESITE_TILE_STAIRS);
        dropSlab(ChiseledBlocks.POLISHED_ANDESITE_TILE_SLAB);
        dropSelf(ChiseledBlocks.POLISHED_ANDESITE_TILE_WALL);

        dropSelf(ChiseledBlocks.CUT_DEEPSLATE_BRICKS);
        dropSelf(ChiseledBlocks.CRACKED_CUT_DEEPSLATE_BRICKS);
        dropSelf(ChiseledBlocks.CUT_DEEPSLATE_BRICK_STAIRS);
        dropSlab(ChiseledBlocks.CUT_DEEPSLATE_BRICK_SLAB);

        dropSelf(ChiseledBlocks.CUT_TUFF_BRICKS);
        dropSelf(ChiseledBlocks.CUT_TUFF_BRICK_STAIRS);
        dropSlab(ChiseledBlocks.CUT_TUFF_BRICK_SLAB);

        dropSelf(ChiseledBlocks.CRACKED_BRICKS);
        dropSelf(ChiseledBlocks.WEATHERED_BRICKS);
        dropSelf(ChiseledBlocks.WEATHERED_BRICK_STAIRS);
        dropSlab(ChiseledBlocks.WEATHERED_BRICK_SLAB);
        dropSelf(ChiseledBlocks.WEATHERED_BRICK_WALL);
        dropSelf(ChiseledBlocks.MOSSY_BRICKS);
        dropSelf(ChiseledBlocks.MOSSY_BRICK_STAIRS);
        dropSlab(ChiseledBlocks.MOSSY_BRICK_SLAB);
        dropSelf(ChiseledBlocks.MOSSY_BRICK_WALL);

        dropSelf(ChiseledBlocks.PACKED_MUD_STAIRS);
        dropSlab(ChiseledBlocks.PACKED_MUD_SLAB);
        dropSelf(ChiseledBlocks.PACKED_MUD_WALL);
        dropSelf(ChiseledBlocks.CUT_MUD_BRICKS);
        dropSelf(ChiseledBlocks.CUT_MUD_BRICK_STAIRS);
        dropSlab(ChiseledBlocks.CUT_MUD_BRICK_SLAB);
        dropSelf(ChiseledBlocks.MUD_TILES);
        dropSelf(ChiseledBlocks.MUD_TILE_STAIRS);
        dropSlab(ChiseledBlocks.MUD_TILE_SLAB);
        dropSelf(ChiseledBlocks.MUD_TILE_WALL);

        dropSelf(ChiseledBlocks.SMOOTH_SANDSTONE_WALL);
        dropSelf(ChiseledBlocks.SMOOTH_SANDSTONE_BRICKS);
        dropSelf(ChiseledBlocks.SMOOTH_SANDSTONE_BRICK_STAIRS);
        dropSlab(ChiseledBlocks.SMOOTH_SANDSTONE_BRICK_SLAB);
        dropSelf(ChiseledBlocks.SMOOTH_SANDSTONE_BRICK_WALL);
        dropSelf(ChiseledBlocks.CUT_SMOOTH_SANDSTONE_BRICKS);
        dropSelf(ChiseledBlocks.CUT_SMOOTH_SANDSTONE_BRICK_STAIRS);
        dropSlab(ChiseledBlocks.CUT_SMOOTH_SANDSTONE_BRICK_SLAB);
        dropSelf(ChiseledBlocks.SMOOTH_SANDSTONE_TILES);
        dropSelf(ChiseledBlocks.SMOOTH_SANDSTONE_TILE_STAIRS);
        dropSlab(ChiseledBlocks.SMOOTH_SANDSTONE_TILE_SLAB);
        dropSelf(ChiseledBlocks.SMOOTH_SANDSTONE_TILE_WALL);

        dropSelf(ChiseledBlocks.SMOOTH_RED_SANDSTONE_WALL);
        dropSelf(ChiseledBlocks.SMOOTH_RED_SANDSTONE_BRICKS);
        dropSelf(ChiseledBlocks.SMOOTH_RED_SANDSTONE_BRICK_STAIRS);
        dropSlab(ChiseledBlocks.SMOOTH_RED_SANDSTONE_BRICK_SLAB);
        dropSelf(ChiseledBlocks.SMOOTH_RED_SANDSTONE_BRICK_WALL);
        dropSelf(ChiseledBlocks.CUT_SMOOTH_RED_SANDSTONE_BRICKS);
        dropSelf(ChiseledBlocks.CUT_SMOOTH_RED_SANDSTONE_BRICK_STAIRS);
        dropSlab(ChiseledBlocks.CUT_SMOOTH_RED_SANDSTONE_BRICK_SLAB);
        dropSelf(ChiseledBlocks.SMOOTH_RED_SANDSTONE_TILES);
        dropSelf(ChiseledBlocks.SMOOTH_RED_SANDSTONE_TILE_STAIRS);
        dropSlab(ChiseledBlocks.SMOOTH_RED_SANDSTONE_TILE_SLAB);
        dropSelf(ChiseledBlocks.SMOOTH_RED_SANDSTONE_TILE_WALL);

        dropSelf(ChiseledBlocks.CUT_CINNABAR_BRICKS);
        dropSelf(ChiseledBlocks.CUT_CINNABAR_BRICK_STAIRS);
        dropSlab(ChiseledBlocks.CUT_CINNABAR_BRICK_SLAB);
        dropSelf(ChiseledBlocks.CINNABAR_TILES);
        dropSelf(ChiseledBlocks.CINNABAR_TILE_STAIRS);
        dropSlab(ChiseledBlocks.CINNABAR_TILE_SLAB);
        dropSelf(ChiseledBlocks.CINNABAR_TILE_WALL);

        dropSelf(ChiseledBlocks.CUT_SULFUR_BRICKS);
        dropSelf(ChiseledBlocks.CUT_SULFUR_BRICK_STAIRS);
        dropSlab(ChiseledBlocks.CUT_SULFUR_BRICK_SLAB);
        dropSelf(ChiseledBlocks.SULFUR_TILES);
        dropSelf(ChiseledBlocks.SULFUR_TILE_STAIRS);
        dropSlab(ChiseledBlocks.SULFUR_TILE_SLAB);
        dropSelf(ChiseledBlocks.SULFUR_TILE_WALL);

        dropSelf(ChiseledBlocks.POLISHED_PACKED_ICE);
        dropSelf(ChiseledBlocks.POLISHED_PACKED_ICE_STAIRS);
        dropSlab(ChiseledBlocks.POLISHED_PACKED_ICE_SLAB);
        dropSelf(ChiseledBlocks.POLISHED_PACKED_ICE_WALL);
        dropSelf(ChiseledBlocks.CUT_PACKED_ICE_BRICKS);
        dropSelf(ChiseledBlocks.CUT_PACKED_ICE_BRICK_STAIRS);
        dropSlab(ChiseledBlocks.CUT_PACKED_ICE_BRICK_SLAB);

        add(ChiseledBlocks.SNOW_STAIRS, block -> createSingleItemTableWithSilkTouch(block, Items.SNOWBALL, ContextIntProviders.exactly(4)));
        add(ChiseledBlocks.SNOW_WALL, block -> createSingleItemTableWithSilkTouch(block, Items.SNOWBALL, ContextIntProviders.exactly(4)));
        dropSelf(ChiseledBlocks.CUT_SNOW_BRICKS);
        dropSelf(ChiseledBlocks.CUT_SNOW_BRICK_STAIRS);
        dropSlab(ChiseledBlocks.CUT_SNOW_BRICK_SLAB);
        dropSelf(ChiseledBlocks.SNOW_TILES);
        dropSelf(ChiseledBlocks.SNOW_TILE_STAIRS);
        dropSlab(ChiseledBlocks.SNOW_TILE_SLAB);
        dropSelf(ChiseledBlocks.SNOW_TILE_WALL);

        dropSelf(ChiseledBlocks.CUT_POLISHED_CALCITE_BRICKS);
        dropSelf(ChiseledBlocks.CUT_POLISHED_CALCITE_BRICK_STAIRS);
        dropSlab(ChiseledBlocks.CUT_POLISHED_CALCITE_BRICK_SLAB);

        dropSelf(ChiseledBlocks.PRISMARINE_BRICK_WALL);
        dropSelf(ChiseledBlocks.CUT_PRISMARINE_BRICKS);
        dropSelf(ChiseledBlocks.CUT_PRISMARINE_BRICK_STAIRS);
        dropSlab(ChiseledBlocks.CUT_PRISMARINE_BRICK_SLAB);
        dropSelf(ChiseledBlocks.PRISMARINE_TILES);
        dropSelf(ChiseledBlocks.PRISMARINE_TILE_STAIRS);
        dropSlab(ChiseledBlocks.PRISMARINE_TILE_SLAB);
        dropSelf(ChiseledBlocks.PRISMARINE_TILE_WALL);

        dropSelf(ChiseledBlocks.DARK_PRISMARINE_WALL);
        dropSelf(ChiseledBlocks.DARK_PRISMARINE_BRICKS);
        dropSelf(ChiseledBlocks.DARK_PRISMARINE_BRICK_STAIRS);
        dropSlab(ChiseledBlocks.DARK_PRISMARINE_BRICK_SLAB);
        dropSelf(ChiseledBlocks.DARK_PRISMARINE_BRICK_WALL);
        dropSelf(ChiseledBlocks.CUT_DARK_PRISMARINE_BRICKS);
        dropSelf(ChiseledBlocks.CUT_DARK_PRISMARINE_BRICK_STAIRS);
        dropSlab(ChiseledBlocks.CUT_DARK_PRISMARINE_BRICK_SLAB);
        dropSelf(ChiseledBlocks.DARK_PRISMARINE_TILES);
        dropSelf(ChiseledBlocks.DARK_PRISMARINE_TILE_STAIRS);
        dropSlab(ChiseledBlocks.DARK_PRISMARINE_TILE_SLAB);
        dropSelf(ChiseledBlocks.DARK_PRISMARINE_TILE_WALL);

        dropSelf(ChiseledBlocks.CRACKED_RED_NETHER_BRICKS);
        dropSelf(ChiseledBlocks.RED_NETHER_BRICK_FENCE);
        dropSelf(ChiseledBlocks.CHISELED_RED_NETHER_BRICKS);

        dropSelf(ChiseledBlocks.CUT_POLISHED_BLACKSTONE_BRICKS);
        dropSelf(ChiseledBlocks.CRACKED_CUT_POLISHED_BLACKSTONE_BRICKS);
        dropSelf(ChiseledBlocks.CUT_POLISHED_BLACKSTONE_BRICK_STAIRS);
        dropSlab(ChiseledBlocks.CUT_POLISHED_BLACKSTONE_BRICK_SLAB);
        dropSelf(ChiseledBlocks.POLISHED_BLACKSTONE_TILES);
        dropSelf(ChiseledBlocks.CRACKED_POLISHED_BLACKSTONE_TILES);
        dropSelf(ChiseledBlocks.POLISHED_BLACKSTONE_TILE_STAIRS);
        dropSlab(ChiseledBlocks.POLISHED_BLACKSTONE_TILE_SLAB);
        dropSelf(ChiseledBlocks.POLISHED_BLACKSTONE_TILE_WALL);

        dropSelf(ChiseledBlocks.END_STONE_STAIRS);
        dropSlab(ChiseledBlocks.END_STONE_SLAB);
        dropSelf(ChiseledBlocks.END_STONE_WALL);
        dropSelf(ChiseledBlocks.POLISHED_END_STONE);
        dropSelf(ChiseledBlocks.POLISHED_END_STONE_STAIRS);
        dropSlab(ChiseledBlocks.POLISHED_END_STONE_SLAB);
        dropSelf(ChiseledBlocks.POLISHED_END_STONE_WALL);
        dropSelf(ChiseledBlocks.CRACKED_END_STONE_BRICKS);
        dropSelf(ChiseledBlocks.CUT_END_STONE_BRICKS);
        dropSelf(ChiseledBlocks.CRACKED_CUT_END_STONE_BRICKS);
        dropSelf(ChiseledBlocks.CUT_END_STONE_BRICK_STAIRS);
        dropSlab(ChiseledBlocks.CUT_END_STONE_BRICK_SLAB);
        dropSelf(ChiseledBlocks.END_STONE_TILES);
        dropSelf(ChiseledBlocks.CRACKED_END_STONE_TILES);
        dropSelf(ChiseledBlocks.END_STONE_TILE_STAIRS);
        dropSlab(ChiseledBlocks.END_STONE_TILE_SLAB);
        dropSelf(ChiseledBlocks.END_STONE_TILE_WALL);

        dropSelf(ChiseledBlocks.POLISHED_AMETHYST);
        dropSelf(ChiseledBlocks.POLISHED_AMETHYST_STAIRS);
        dropSlab(ChiseledBlocks.POLISHED_AMETHYST_SLAB);
        dropSelf(ChiseledBlocks.POLISHED_AMETHYST_WALL);
        dropSelf(ChiseledBlocks.AMETHYST_BRICKS);
        dropSelf(ChiseledBlocks.AMETHYST_BRICK_STAIRS);
        dropSlab(ChiseledBlocks.AMETHYST_BRICK_SLAB);
        dropSelf(ChiseledBlocks.AMETHYST_BRICK_WALL);
        dropSelf(ChiseledBlocks.CUT_AMETHYST_BRICKS);
        dropSelf(ChiseledBlocks.CUT_AMETHYST_BRICK_STAIRS);
        dropSlab(ChiseledBlocks.CUT_AMETHYST_BRICK_SLAB);

        dropSelf(ChiseledBlocks.QUARTZ_WALL);
        dropSelf(ChiseledBlocks.SMOOTH_QUARTZ_WALL);
        dropSelf(ChiseledBlocks.QUARTZ_BRICK_STAIRS);
        dropSlab(ChiseledBlocks.QUARTZ_BRICK_SLAB);
        dropSelf(ChiseledBlocks.QUARTZ_BRICK_WALL);
        dropSelf(ChiseledBlocks.CUT_QUARTZ_BRICKS);
        dropSelf(ChiseledBlocks.CUT_QUARTZ_BRICK_STAIRS);
        dropSlab(ChiseledBlocks.CUT_QUARTZ_BRICK_SLAB);
        dropSelf(ChiseledBlocks.QUARTZ_TILES);
        dropSelf(ChiseledBlocks.QUARTZ_TILE_STAIRS);
        dropSlab(ChiseledBlocks.QUARTZ_TILE_SLAB);
        dropSelf(ChiseledBlocks.QUARTZ_TILE_WALL);

        dropSelf(ChiseledBlocks.NETHERITE_STAIRS);

        dropSelf(ChiseledBlocks.TERRACOTTA_BRICKS);
        dropSelf(ChiseledBlocks.TERRACOTTA_BRICK_STAIRS);
        dropSlab(ChiseledBlocks.TERRACOTTA_BRICK_SLAB);
        dropSelf(ChiseledBlocks.TERRACOTTA_BRICK_WALL);
        dropSelf(ChiseledBlocks.TERRACOTTA_STAIRS);
        dropSlab(ChiseledBlocks.TERRACOTTA_SLAB);
        dropSelf(ChiseledBlocks.TERRACOTTA_WALL);
        for (DyeColor dyeColor : DyeColor.values()) {
            dropSelf(ChiseledBlocks.DYED_TERRACOTTA_BRICKS.pick(dyeColor));
            dropSelf(ChiseledBlocks.DYED_TERRACOTTA_BRICK_STAIRS.pick(dyeColor));
            dropSlab(ChiseledBlocks.DYED_TERRACOTTA_BRICK_SLAB.pick(dyeColor));
            dropSelf(ChiseledBlocks.DYED_TERRACOTTA_BRICK_WALL.pick(dyeColor));
            dropSelf(ChiseledBlocks.DYED_TERRACOTTA_STAIRS.pick(dyeColor));
            dropSlab(ChiseledBlocks.DYED_TERRACOTTA_SLAB.pick(dyeColor));
            dropSelf(ChiseledBlocks.DYED_TERRACOTTA_WALL.pick(dyeColor));
            dropSelf(ChiseledBlocks.CONCRETE_WALL.pick(dyeColor));
        }
    }
    protected void dropSlab(Block block) {
        add(block, this::createSlabItemTable);
    }
}
