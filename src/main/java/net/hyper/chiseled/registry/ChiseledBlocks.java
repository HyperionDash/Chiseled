package net.hyper.chiseled.registry;

import net.hyper.chiseled.content.block.*;
import net.hyper.chiseled.reference.ChiseledBlockItemIds;
import net.minecraft.references.BlockItemId;
import net.minecraft.world.level.block.*;

import static net.hyper.silliestlib.utils.SilliestLibRegUtils.*;

public interface ChiseledBlocks {
    Block STONE_WALL = regWallBlock(ChiseledBlockItemIds.STONE_WALL, Blocks.STONE);
    Block POLISHED_STONE = regBlock(ChiseledBlockItemIds.POLISHED_STONE, Blocks.STONE_BRICKS);
    Block POLISHED_STONE_STAIRS = regStairBlock(ChiseledBlockItemIds.POLISHED_STONE_STAIRS, POLISHED_STONE);
    Block POLISHED_STONE_SLAB = regSlabBlock(ChiseledBlockItemIds.POLISHED_STONE_SLAB, Blocks.STONE_BRICK_SLAB);
    Block POLISHED_STONE_WALL = regWallBlock(ChiseledBlockItemIds.POLISHED_STONE_WALL, Blocks.STONE_BRICK_WALL);
    Block CUT_STONE_BRICKS = regBlock(ChiseledBlockItemIds.CUT_STONE_BRICKS, Blocks.STONE_BRICKS);
    Block CRACKED_CUT_STONE_BRICKS = regBlock(ChiseledBlockItemIds.CRACKED_CUT_STONE_BRICKS, Blocks.STONE_BRICKS);
    Block CUT_STONE_BRICK_STAIRS = regStairBlock(ChiseledBlockItemIds.CUT_STONE_BRICK_STAIRS, CUT_STONE_BRICKS);
    Block CUT_STONE_BRICK_SLAB = regSlabBlock(ChiseledBlockItemIds.CUT_STONE_BRICK_SLAB, Blocks.STONE_BRICK_SLAB);
    Block MOSSY_CUT_STONE_BRICKS = regBlock(ChiseledBlockItemIds.MOSSY_CUT_STONE_BRICKS, Blocks.STONE_BRICKS);
    Block MOSSY_CUT_STONE_BRICK_STAIRS = regStairBlock(ChiseledBlockItemIds.MOSSY_CUT_STONE_BRICK_STAIRS, MOSSY_CUT_STONE_BRICKS);
    Block MOSSY_CUT_STONE_BRICK_SLAB = regSlabBlock(ChiseledBlockItemIds.MOSSY_CUT_STONE_BRICK_SLAB, Blocks.STONE_BRICK_SLAB);
    Block STONE_TILES = regBlock(ChiseledBlockItemIds.STONE_TILES, Blocks.STONE_BRICKS);
    Block CRACKED_STONE_TILES = regBlock(ChiseledBlockItemIds.CRACKED_STONE_TILES, Blocks.STONE_BRICKS);
    Block STONE_TILE_STAIRS = regStairBlock(ChiseledBlockItemIds.STONE_TILE_STAIRS, STONE_TILES);
    Block STONE_TILE_SLAB = regSlabBlock(ChiseledBlockItemIds.STONE_TILE_SLAB, Blocks.STONE_BRICK_SLAB);
    Block STONE_TILE_WALL = regWallBlock(ChiseledBlockItemIds.STONE_TILE_WALL, Blocks.STONE_BRICK_WALL);
    Block MOSSY_STONE_TILES = regBlock(ChiseledBlockItemIds.MOSSY_STONE_TILES, Blocks.STONE_BRICKS);
    Block MOSSY_STONE_TILE_STAIRS = regStairBlock(ChiseledBlockItemIds.MOSSY_STONE_TILE_STAIRS, STONE_TILE_WALL);
    Block MOSSY_STONE_TILE_SLAB = regSlabBlock(ChiseledBlockItemIds.MOSSY_STONE_TILE_SLAB, Blocks.STONE_BRICK_SLAB);
    Block MOSSY_STONE_TILE_WALL = regWallBlock(ChiseledBlockItemIds.MOSSY_STONE_TILE_WALL, Blocks.STONE_BRICK_WALL);

    Block POLISHED_GRANITE_WALL = regWallBlock(ChiseledBlockItemIds.POLISHED_GRANITE_WALL, Blocks.POLISHED_GRANITE);
    Block POLISHED_GRANITE_BRICKS = regBlock(ChiseledBlockItemIds.POLISHED_GRANITE_BRICKS, Blocks.POLISHED_GRANITE);
    Block POLISHED_GRANITE_BRICK_STAIRS = regStairBlock(ChiseledBlockItemIds.POLISHED_GRANITE_BRICK_STAIRS, POLISHED_GRANITE_BRICKS);
    Block POLISHED_GRANITE_BRICK_SLAB = regSlabBlock(ChiseledBlockItemIds.POLISHED_GRANITE_BRICK_SLAB, Blocks.POLISHED_GRANITE_SLAB);
    Block POLISHED_GRANITE_BRICK_WALL = regWallBlock(ChiseledBlockItemIds.POLISHED_GRANITE_BRICK_WALL, Blocks.POLISHED_GRANITE);
    Block CUT_POLISHED_GRANITE_BRICKS = regBlock(ChiseledBlockItemIds.CUT_POLISHED_GRANITE_BRICKS, Blocks.POLISHED_GRANITE);
    Block CUT_POLISHED_GRANITE_BRICK_STAIRS = regStairBlock(ChiseledBlockItemIds.CUT_POLISHED_GRANITE_BRICK_STAIRS, CUT_POLISHED_GRANITE_BRICKS);
    Block CUT_POLISHED_GRANITE_BRICK_SLAB = regSlabBlock(ChiseledBlockItemIds.CUT_POLISHED_GRANITE_BRICK_SLAB, Blocks.POLISHED_GRANITE_SLAB);
    Block POLISHED_GRANITE_TILES = regBlock(ChiseledBlockItemIds.POLISHED_GRANITE_TILES, Blocks.POLISHED_GRANITE);
    Block POLISHED_GRANITE_TILE_STAIRS = regStairBlock(ChiseledBlockItemIds.POLISHED_GRANITE_TILE_STAIRS, POLISHED_GRANITE_TILES);
    Block POLISHED_GRANITE_TILE_SLAB = regSlabBlock(ChiseledBlockItemIds.POLISHED_GRANITE_TILE_SLAB, Blocks.POLISHED_GRANITE_SLAB);
    Block POLISHED_GRANITE_TILE_WALL = regWallBlock(ChiseledBlockItemIds.POLISHED_GRANITE_TILE_WALL, Blocks.POLISHED_GRANITE);

    Block POLISHED_DIORITE_WALL = regWallBlock(ChiseledBlockItemIds.POLISHED_DIORITE_WALL, Blocks.POLISHED_DIORITE);
    Block POLISHED_DIORITE_BRICKS = regBlock(ChiseledBlockItemIds.POLISHED_DIORITE_BRICKS, Blocks.POLISHED_DIORITE);
    Block POLISHED_DIORITE_BRICK_STAIRS = regStairBlock(ChiseledBlockItemIds.POLISHED_DIORITE_BRICK_STAIRS, POLISHED_DIORITE_BRICKS);
    Block POLISHED_DIORITE_BRICK_SLAB = regSlabBlock(ChiseledBlockItemIds.POLISHED_DIORITE_BRICK_SLAB, Blocks.POLISHED_DIORITE_SLAB);
    Block POLISHED_DIORITE_BRICK_WALL = regWallBlock(ChiseledBlockItemIds.POLISHED_DIORITE_BRICK_WALL, Blocks.POLISHED_DIORITE);
    Block CUT_POLISHED_DIORITE_BRICKS = regBlock(ChiseledBlockItemIds.CUT_POLISHED_DIORITE_BRICKS, Blocks.POLISHED_DIORITE);
    Block CUT_POLISHED_DIORITE_BRICK_STAIRS = regStairBlock(ChiseledBlockItemIds.CUT_POLISHED_DIORITE_BRICK_STAIRS, CUT_POLISHED_DIORITE_BRICKS);
    Block CUT_POLISHED_DIORITE_BRICK_SLAB = regSlabBlock(ChiseledBlockItemIds.CUT_POLISHED_DIORITE_BRICK_SLAB, Blocks.POLISHED_DIORITE_SLAB);
    Block POLISHED_DIORITE_TILES = regBlock(ChiseledBlockItemIds.POLISHED_DIORITE_TILES, Blocks.POLISHED_DIORITE);
    Block POLISHED_DIORITE_TILE_STAIRS = regStairBlock(ChiseledBlockItemIds.POLISHED_DIORITE_TILE_STAIRS, POLISHED_DIORITE_TILES);
    Block POLISHED_DIORITE_TILE_SLAB = regSlabBlock(ChiseledBlockItemIds.POLISHED_DIORITE_TILE_SLAB, Blocks.POLISHED_DIORITE_SLAB);
    Block POLISHED_DIORITE_TILE_WALL = regWallBlock(ChiseledBlockItemIds.POLISHED_DIORITE_TILE_WALL, Blocks.POLISHED_DIORITE);

    Block POLISHED_ANDESITE_WALL = regWallBlock(ChiseledBlockItemIds.POLISHED_ANDESITE_WALL, Blocks.POLISHED_ANDESITE);
    Block POLISHED_ANDESITE_BRICKS = regBlock(ChiseledBlockItemIds.POLISHED_ANDESITE_BRICKS, Blocks.POLISHED_ANDESITE);
    Block POLISHED_ANDESITE_BRICK_STAIRS = regStairBlock(ChiseledBlockItemIds.POLISHED_ANDESITE_BRICK_STAIRS, POLISHED_ANDESITE_BRICKS);
    Block POLISHED_ANDESITE_BRICK_SLAB = regSlabBlock(ChiseledBlockItemIds.POLISHED_ANDESITE_BRICK_SLAB, Blocks.POLISHED_ANDESITE_SLAB);
    Block POLISHED_ANDESITE_BRICK_WALL = regWallBlock(ChiseledBlockItemIds.POLISHED_ANDESITE_BRICK_WALL, Blocks.POLISHED_ANDESITE);
    Block CUT_POLISHED_ANDESITE_BRICKS = regBlock(ChiseledBlockItemIds.CUT_POLISHED_ANDESITE_BRICKS, Blocks.POLISHED_ANDESITE);
    Block CUT_POLISHED_ANDESITE_BRICK_STAIRS = regStairBlock(ChiseledBlockItemIds.CUT_POLISHED_ANDESITE_BRICK_STAIRS, CUT_POLISHED_ANDESITE_BRICKS);
    Block CUT_POLISHED_ANDESITE_BRICK_SLAB = regSlabBlock(ChiseledBlockItemIds.CUT_POLISHED_ANDESITE_BRICK_SLAB, Blocks.POLISHED_ANDESITE_SLAB);
    Block POLISHED_ANDESITE_TILES = regBlock(ChiseledBlockItemIds.POLISHED_ANDESITE_TILES, Blocks.POLISHED_ANDESITE);
    Block POLISHED_ANDESITE_TILE_STAIRS = regStairBlock(ChiseledBlockItemIds.POLISHED_ANDESITE_TILE_STAIRS, POLISHED_ANDESITE_TILES);
    Block POLISHED_ANDESITE_TILE_SLAB = regSlabBlock(ChiseledBlockItemIds.POLISHED_ANDESITE_TILE_SLAB, Blocks.POLISHED_ANDESITE_SLAB);
    Block POLISHED_ANDESITE_TILE_WALL = regWallBlock(ChiseledBlockItemIds.POLISHED_ANDESITE_TILE_WALL, Blocks.POLISHED_ANDESITE);

    Block CUT_DEEPSLATE_BRICKS = regBlock(ChiseledBlockItemIds.CUT_DEEPSLATE_BRICKS, Blocks.DEEPSLATE_BRICKS);
    Block CRACKED_CUT_DEEPSLATE_BRICKS = regBlock(ChiseledBlockItemIds.CRACKED_CUT_DEEPSLATE_BRICKS, Blocks.DEEPSLATE_BRICKS);
    Block CUT_DEEPSLATE_BRICK_STAIRS = regStairBlock(ChiseledBlockItemIds.CUT_DEEPSLATE_BRICK_STAIRS, CUT_DEEPSLATE_BRICKS);
    Block CUT_DEEPSLATE_BRICK_SLAB = regSlabBlock(ChiseledBlockItemIds.CUT_DEEPSLATE_BRICK_SLAB, Blocks.DEEPSLATE_BRICK_SLAB);

    Block CUT_TUFF_BRICKS = regBlock(ChiseledBlockItemIds.CUT_TUFF_BRICKS, Blocks.TUFF_BRICKS);
    Block CUT_TUFF_BRICK_STAIRS = regStairBlock(ChiseledBlockItemIds.CUT_TUFF_BRICK_STAIRS, CUT_TUFF_BRICKS);
    Block CUT_TUFF_BRICK_SLAB = regSlabBlock(ChiseledBlockItemIds.CUT_TUFF_BRICK_SLAB, Blocks.TUFF_BRICK_SLAB);

    Block CRACKED_BRICKS = regBlock(ChiseledBlockItemIds.CRACKED_BRICKS, Blocks.BRICKS);
    Block WEATHERED_BRICKS = regBlock(ChiseledBlockItemIds.WEATHERED_BRICKS, Blocks.BRICKS);
    Block WEATHERED_BRICK_STAIRS = regStairBlock(ChiseledBlockItemIds.WEATHERED_BRICK_STAIRS, WEATHERED_BRICKS);
    Block WEATHERED_BRICK_SLAB = regSlabBlock(ChiseledBlockItemIds.WEATHERED_BRICK_SLAB, Blocks.BRICK_SLAB);
    Block WEATHERED_BRICK_WALL = regWallBlock(ChiseledBlockItemIds.WEATHERED_BRICK_WALL, Blocks.BRICK_WALL);
    Block MOSSY_BRICKS = regBlock(ChiseledBlockItemIds.MOSSY_BRICKS, Blocks.BRICKS);
    Block MOSSY_BRICK_STAIRS = regStairBlock(ChiseledBlockItemIds.MOSSY_BRICK_STAIRS, MOSSY_BRICKS);
    Block MOSSY_BRICK_SLAB = regSlabBlock(ChiseledBlockItemIds.MOSSY_BRICK_SLAB, Blocks.BRICK_SLAB);
    Block MOSSY_BRICK_WALL = regWallBlock(ChiseledBlockItemIds.MOSSY_BRICK_WALL, Blocks.BRICK_WALL);

    Block PACKED_MUD_STAIRS = regStairBlock(ChiseledBlockItemIds.PACKED_MUD_STAIRS, Blocks.PACKED_MUD);
    Block PACKED_MUD_SLAB = regSlabBlock(ChiseledBlockItemIds.PACKED_MUD_SLAB, Blocks.PACKED_MUD);
    Block PACKED_MUD_WALL = regWallBlock(ChiseledBlockItemIds.PACKED_MUD_WALL, Blocks.PACKED_MUD);
    Block CUT_MUD_BRICKS = regBlock(ChiseledBlockItemIds.CUT_MUD_BRICKS, Blocks.MUD_BRICKS);
    Block CUT_MUD_BRICK_STAIRS = regStairBlock(ChiseledBlockItemIds.CUT_MUD_BRICK_STAIRS, CUT_MUD_BRICKS);
    Block CUT_MUD_BRICK_SLAB = regSlabBlock(ChiseledBlockItemIds.CUT_MUD_BRICK_SLAB, Blocks.MUD_BRICK_SLAB);
    Block MUD_TILES = regBlock(ChiseledBlockItemIds.MUD_TILES, Blocks.MUD_BRICKS);
    Block MUD_TILE_STAIRS = regStairBlock(ChiseledBlockItemIds.MUD_TILE_STAIRS, MUD_TILES);
    Block MUD_TILE_SLAB = regSlabBlock(ChiseledBlockItemIds.MUD_TILE_SLAB, Blocks.MUD_BRICK_SLAB);
    Block MUD_TILE_WALL = regWallBlock(ChiseledBlockItemIds.MUD_TILE_WALL, Blocks.MUD_BRICK_WALL);

    Block SMOOTH_SANDSTONE_WALL = regWallBlock(ChiseledBlockItemIds.SMOOTH_SANDSTONE_WALL, Blocks.SMOOTH_SANDSTONE);
    Block SMOOTH_SANDSTONE_BRICKS = regBlock(ChiseledBlockItemIds.SMOOTH_SANDSTONE_BRICKS, Blocks.SMOOTH_SANDSTONE);
    Block SMOOTH_SANDSTONE_BRICK_STAIRS = regStairBlock(ChiseledBlockItemIds.SMOOTH_SANDSTONE_BRICK_STAIRS, SMOOTH_SANDSTONE_BRICKS);
    Block SMOOTH_SANDSTONE_BRICK_SLAB = regSlabBlock(ChiseledBlockItemIds.SMOOTH_SANDSTONE_BRICK_SLAB, Blocks.SMOOTH_SANDSTONE_SLAB);
    Block SMOOTH_SANDSTONE_BRICK_WALL = regWallBlock(ChiseledBlockItemIds.SMOOTH_SANDSTONE_BRICK_WALL, Blocks.SMOOTH_SANDSTONE);
    Block CUT_SMOOTH_SANDSTONE_BRICKS = regBlock(ChiseledBlockItemIds.CUT_SMOOTH_SANDSTONE_BRICKS, Blocks.SMOOTH_SANDSTONE);
    Block CUT_SMOOTH_SANDSTONE_BRICK_STAIRS = regStairBlock(ChiseledBlockItemIds.CUT_SMOOTH_SANDSTONE_BRICK_STAIRS, CUT_SMOOTH_SANDSTONE_BRICKS);
    Block CUT_SMOOTH_SANDSTONE_BRICK_SLAB = regSlabBlock(ChiseledBlockItemIds.CUT_SMOOTH_SANDSTONE_BRICK_SLAB, Blocks.SMOOTH_SANDSTONE_SLAB);
    Block SMOOTH_SANDSTONE_TILES = regBlock(ChiseledBlockItemIds.SMOOTH_SANDSTONE_TILES, Blocks.SMOOTH_SANDSTONE);
    Block SMOOTH_SANDSTONE_TILE_STAIRS = regStairBlock(ChiseledBlockItemIds.SMOOTH_SANDSTONE_TILE_STAIRS, SMOOTH_SANDSTONE_TILES);
    Block SMOOTH_SANDSTONE_TILE_SLAB = regSlabBlock(ChiseledBlockItemIds.SMOOTH_SANDSTONE_TILE_SLAB, Blocks.SMOOTH_SANDSTONE_SLAB);
    Block SMOOTH_SANDSTONE_TILE_WALL = regWallBlock(ChiseledBlockItemIds.SMOOTH_SANDSTONE_TILE_WALL, Blocks.SMOOTH_SANDSTONE);

    Block SMOOTH_RED_SANDSTONE_WALL = regWallBlock(ChiseledBlockItemIds.SMOOTH_RED_SANDSTONE_WALL, Blocks.SMOOTH_RED_SANDSTONE);
    Block SMOOTH_RED_SANDSTONE_BRICKS = regBlock(ChiseledBlockItemIds.SMOOTH_RED_SANDSTONE_BRICKS, Blocks.SMOOTH_RED_SANDSTONE);
    Block SMOOTH_RED_SANDSTONE_BRICK_STAIRS = regStairBlock(ChiseledBlockItemIds.SMOOTH_RED_SANDSTONE_BRICK_STAIRS, SMOOTH_RED_SANDSTONE_BRICKS);
    Block SMOOTH_RED_SANDSTONE_BRICK_SLAB = regSlabBlock(ChiseledBlockItemIds.SMOOTH_RED_SANDSTONE_BRICK_SLAB, Blocks.SMOOTH_RED_SANDSTONE_SLAB);
    Block SMOOTH_RED_SANDSTONE_BRICK_WALL = regWallBlock(ChiseledBlockItemIds.SMOOTH_RED_SANDSTONE_BRICK_WALL, Blocks.SMOOTH_RED_SANDSTONE);
    Block CUT_SMOOTH_RED_SANDSTONE_BRICKS = regBlock(ChiseledBlockItemIds.CUT_SMOOTH_RED_SANDSTONE_BRICKS, Blocks.SMOOTH_RED_SANDSTONE);
    Block CUT_SMOOTH_RED_SANDSTONE_BRICK_STAIRS = regStairBlock(ChiseledBlockItemIds.CUT_SMOOTH_RED_SANDSTONE_BRICK_STAIRS, CUT_SMOOTH_RED_SANDSTONE_BRICKS);
    Block CUT_SMOOTH_RED_SANDSTONE_BRICK_SLAB = regSlabBlock(ChiseledBlockItemIds.CUT_SMOOTH_RED_SANDSTONE_BRICK_SLAB, Blocks.SMOOTH_RED_SANDSTONE_SLAB);
    Block SMOOTH_RED_SANDSTONE_TILES = regBlock(ChiseledBlockItemIds.SMOOTH_RED_SANDSTONE_TILES, Blocks.SMOOTH_RED_SANDSTONE);
    Block SMOOTH_RED_SANDSTONE_TILE_STAIRS = regStairBlock(ChiseledBlockItemIds.SMOOTH_RED_SANDSTONE_TILE_STAIRS, SMOOTH_RED_SANDSTONE_TILES);
    Block SMOOTH_RED_SANDSTONE_TILE_SLAB = regSlabBlock(ChiseledBlockItemIds.SMOOTH_RED_SANDSTONE_TILE_SLAB, Blocks.SMOOTH_RED_SANDSTONE_SLAB);
    Block SMOOTH_RED_SANDSTONE_TILE_WALL = regWallBlock(ChiseledBlockItemIds.SMOOTH_RED_SANDSTONE_TILE_WALL, Blocks.SMOOTH_RED_SANDSTONE);

    Block CUT_CINNABAR_BRICKS = regBlock(ChiseledBlockItemIds.CUT_CINNABAR_BRICKS, Blocks.CINNABAR_BRICKS);
    Block CUT_CINNABAR_BRICK_STAIRS = regStairBlock(ChiseledBlockItemIds.CUT_CINNABAR_BRICK_STAIRS, CUT_CINNABAR_BRICKS);
    Block CUT_CINNABAR_BRICK_SLAB = regSlabBlock(ChiseledBlockItemIds.CUT_CINNABAR_BRICK_SLAB, Blocks.CINNABAR_BRICK_SLAB);
    Block CINNABAR_TILES = regBlock(ChiseledBlockItemIds.CINNABAR_TILES, Blocks.CINNABAR_BRICKS);
    Block CINNABAR_TILE_STAIRS = regStairBlock(ChiseledBlockItemIds.CINNABAR_TILE_STAIRS, CINNABAR_TILES);
    Block CINNABAR_TILE_SLAB = regSlabBlock(ChiseledBlockItemIds.CINNABAR_TILE_SLAB, Blocks.CINNABAR_BRICK_SLAB);
    Block CINNABAR_TILE_WALL = regWallBlock(ChiseledBlockItemIds.CINNABAR_TILE_WALL, Blocks.CINNABAR_BRICK_WALL);

    Block CUT_SULFUR_BRICKS = regBlock(ChiseledBlockItemIds.CUT_SULFUR_BRICKS, Blocks.SULFUR_BRICKS);
    Block CUT_SULFUR_BRICK_STAIRS = regStairBlock(ChiseledBlockItemIds.CUT_SULFUR_BRICK_STAIRS, CUT_SULFUR_BRICKS);
    Block CUT_SULFUR_BRICK_SLAB = regSlabBlock(ChiseledBlockItemIds.CUT_SULFUR_BRICK_SLAB, Blocks.SULFUR_BRICK_SLAB);
    Block SULFUR_TILES = regBlock(ChiseledBlockItemIds.SULFUR_TILES, Blocks.SULFUR_BRICKS);
    Block SULFUR_TILE_STAIRS = regStairBlock(ChiseledBlockItemIds.SULFUR_TILE_STAIRS, SULFUR_TILES);
    Block SULFUR_TILE_SLAB = regSlabBlock(ChiseledBlockItemIds.SULFUR_TILE_SLAB, Blocks.SULFUR_BRICK_SLAB);
    Block SULFUR_TILE_WALL = regWallBlock(ChiseledBlockItemIds.SULFUR_TILE_WALL, Blocks.SULFUR_BRICK_WALL);

    Block POLISHED_PACKED_ICE = regBlock(ChiseledBlockItemIds.POLISHED_PACKED_ICE, Blocks.PACKED_ICE_BRICKS);
    Block POLISHED_PACKED_ICE_STAIRS = regStairBlock(ChiseledBlockItemIds.POLISHED_PACKED_ICE_STAIRS, POLISHED_PACKED_ICE);
    Block POLISHED_PACKED_ICE_SLAB = regSlabBlock(ChiseledBlockItemIds.POLISHED_PACKED_ICE_SLAB, Blocks.PACKED_ICE_BRICK_SLAB);
    Block POLISHED_PACKED_ICE_WALL = regWallBlock(ChiseledBlockItemIds.POLISHED_PACKED_ICE_WALL, Blocks.PACKED_ICE_BRICK_WALL);
    Block CUT_PACKED_ICE_BRICKS = regBlock(ChiseledBlockItemIds.CUT_PACKED_ICE_BRICKS, Blocks.PACKED_ICE_BRICKS);
    Block CUT_PACKED_ICE_BRICK_STAIRS = regStairBlock(ChiseledBlockItemIds.CUT_PACKED_ICE_BRICK_STAIRS, CUT_PACKED_ICE_BRICKS);
    Block CUT_PACKED_ICE_BRICK_SLAB = regSlabBlock(ChiseledBlockItemIds.CUT_PACKED_ICE_BRICK_SLAB, Blocks.PACKED_ICE_BRICK_SLAB);

    Block SNOW_STAIRS = regStairBlock(ChiseledBlockItemIds.SNOW_STAIRS, Blocks.SNOW_BLOCK);
    Block SNOW_SLAB = regSlabBlock(ChiseledBlockItemIds.SNOW_SLAB, Blocks.SNOW_BLOCK);
    Block SNOW_WALL = regWallBlock(ChiseledBlockItemIds.SNOW_WALL, Blocks.SNOW_BLOCK);
    Block CUT_SNOW_BRICKS = regBlock(ChiseledBlockItemIds.CUT_SNOW_BRICKS, Blocks.SNOW_BRICKS);
    Block CUT_SNOW_BRICK_STAIRS = regStairBlock(ChiseledBlockItemIds.CUT_SNOW_BRICK_STAIRS, CUT_SNOW_BRICKS);
    Block CUT_SNOW_BRICK_SLAB = regSlabBlock(ChiseledBlockItemIds.CUT_SNOW_BRICK_SLAB, Blocks.SNOW_BRICK_SLAB);
    Block SNOW_TILES = regBlock(ChiseledBlockItemIds.SNOW_TILES, Blocks.SNOW_BRICKS);
    Block SNOW_TILE_STAIRS = regStairBlock(ChiseledBlockItemIds.SNOW_TILE_STAIRS, SNOW_TILES);
    Block SNOW_TILE_SLAB = regSlabBlock(ChiseledBlockItemIds.SNOW_TILE_SLAB, Blocks.SNOW_BRICK_SLAB);
    Block SNOW_TILE_WALL = regWallBlock(ChiseledBlockItemIds.SNOW_TILE_WALL, Blocks.SNOW_BRICK_WALL);

    Block CUT_POLISHED_CALCITE_BRICKS = regBlock(ChiseledBlockItemIds.CUT_POLISHED_CALCITE_BRICKS, Blocks.POLISHED_CALCITE_BRICKS);
    Block CUT_POLISHED_CALCITE_BRICK_STAIRS = regStairBlock(ChiseledBlockItemIds.CUT_POLISHED_CALCITE_BRICK_STAIRS, CUT_POLISHED_CALCITE_BRICKS);
    Block CUT_POLISHED_CALCITE_BRICK_SLAB = regSlabBlock(ChiseledBlockItemIds.CUT_POLISHED_CALCITE_BRICK_SLAB, Blocks.POLISHED_CALCITE_BRICK_SLAB);

    Block PRISMARINE_BRICK_WALL = regWallBlock(ChiseledBlockItemIds.PRISMARINE_BRICK_WALL, Blocks.PRISMARINE_BRICKS);
    Block CUT_PRISMARINE_BRICKS = regBlock(ChiseledBlockItemIds.CUT_PRISMARINE_BRICKS, Blocks.PRISMARINE_BRICKS);
    Block CUT_PRISMARINE_BRICK_STAIRS = regStairBlock(ChiseledBlockItemIds.CUT_PRISMARINE_BRICK_STAIRS, CUT_PRISMARINE_BRICKS);
    Block CUT_PRISMARINE_BRICK_SLAB = regSlabBlock(ChiseledBlockItemIds.CUT_PRISMARINE_BRICK_SLAB, Blocks.PRISMARINE_BRICK_SLAB);
    Block PRISMARINE_TILES = regBlock(ChiseledBlockItemIds.PRISMARINE_TILES, Blocks.PRISMARINE_BRICKS);
    Block PRISMARINE_TILE_STAIRS = regStairBlock(ChiseledBlockItemIds.PRISMARINE_TILE_STAIRS, PRISMARINE_TILES);
    Block PRISMARINE_TILE_SLAB = regSlabBlock(ChiseledBlockItemIds.PRISMARINE_TILE_SLAB, Blocks.PRISMARINE_BRICK_SLAB);
    Block PRISMARINE_TILE_WALL = regWallBlock(ChiseledBlockItemIds.PRISMARINE_TILE_WALL, Blocks.PRISMARINE_BRICKS);

    Block DARK_PRISMARINE_WALL = regWallBlock(ChiseledBlockItemIds.DARK_PRISMARINE_WALL, Blocks.DARK_PRISMARINE);
    Block DARK_PRISMARINE_BRICKS = regBlock(ChiseledBlockItemIds.DARK_PRISMARINE_BRICKS, Blocks.PRISMARINE_BRICKS);
    Block DARK_PRISMARINE_BRICK_STAIRS = regStairBlock(ChiseledBlockItemIds.DARK_PRISMARINE_BRICK_STAIRS, DARK_PRISMARINE_BRICKS);
    Block DARK_PRISMARINE_BRICK_SLAB = regSlabBlock(ChiseledBlockItemIds.DARK_PRISMARINE_BRICK_SLAB, Blocks.PRISMARINE_BRICK_SLAB);
    Block DARK_PRISMARINE_BRICK_WALL = regWallBlock(ChiseledBlockItemIds.DARK_PRISMARINE_BRICK_WALL, Blocks.PRISMARINE_BRICKS);
    Block CUT_DARK_PRISMARINE_BRICKS = regBlock(ChiseledBlockItemIds.CUT_DARK_PRISMARINE_BRICKS, Blocks.PRISMARINE_BRICKS);
    Block CUT_DARK_PRISMARINE_BRICK_STAIRS = regStairBlock(ChiseledBlockItemIds.CUT_DARK_PRISMARINE_BRICK_STAIRS, CUT_DARK_PRISMARINE_BRICKS);
    Block CUT_DARK_PRISMARINE_BRICK_SLAB = regSlabBlock(ChiseledBlockItemIds.CUT_DARK_PRISMARINE_BRICK_SLAB, Blocks.PRISMARINE_BRICK_SLAB);
    Block DARK_PRISMARINE_TILES = regBlock(ChiseledBlockItemIds.DARK_PRISMARINE_TILES, Blocks.PRISMARINE_BRICKS);
    Block DARK_PRISMARINE_TILE_STAIRS = regStairBlock(ChiseledBlockItemIds.DARK_PRISMARINE_TILE_STAIRS, DARK_PRISMARINE_TILES);
    Block DARK_PRISMARINE_TILE_SLAB = regSlabBlock(ChiseledBlockItemIds.DARK_PRISMARINE_TILE_SLAB, Blocks.PRISMARINE_BRICK_SLAB);
    Block DARK_PRISMARINE_TILE_WALL = regWallBlock(ChiseledBlockItemIds.DARK_PRISMARINE_TILE_WALL, Blocks.PRISMARINE_BRICKS);

    Block CRACKED_RED_NETHER_BRICKS = regBlock(ChiseledBlockItemIds.CRACKED_RED_NETHER_BRICKS, Blocks.CRACKED_NETHER_BRICKS);
    Block RED_NETHER_BRICK_FENCE = regFenceBlock(ChiseledBlockItemIds.RED_NETHER_BRICK_FENCE, Blocks.NETHER_BRICK_FENCE);
    Block CHISELED_RED_NETHER_BRICKS = regBlock(ChiseledBlockItemIds.CHISELED_RED_NETHER_BRICKS, Blocks.CHISELED_NETHER_BRICKS);

    Block CUT_POLISHED_BLACKSTONE_BRICKS = regBlock(ChiseledBlockItemIds.CUT_POLISHED_BLACKSTONE_BRICKS, Blocks.POLISHED_BLACKSTONE_BRICKS);
    Block CRACKED_CUT_POLISHED_BLACKSTONE_BRICKS = regBlock(ChiseledBlockItemIds.CRACKED_CUT_POLISHED_BLACKSTONE_BRICKS, Blocks.CRACKED_POLISHED_BLACKSTONE_BRICKS);
    Block CUT_POLISHED_BLACKSTONE_BRICK_STAIRS = regStairBlock(ChiseledBlockItemIds.CUT_POLISHED_BLACKSTONE_BRICK_STAIRS, CUT_POLISHED_BLACKSTONE_BRICKS);
    Block CUT_POLISHED_BLACKSTONE_BRICK_SLAB = regSlabBlock(ChiseledBlockItemIds.CUT_POLISHED_BLACKSTONE_BRICK_SLAB, Blocks.POLISHED_BLACKSTONE_BRICK_SLAB);
    Block POLISHED_BLACKSTONE_TILES = regBlock(ChiseledBlockItemIds.POLISHED_BLACKSTONE_TILES, Blocks.POLISHED_BLACKSTONE_BRICKS);
    Block CRACKED_POLISHED_BLACKSTONE_TILES = regBlock(ChiseledBlockItemIds.CRACKED_POLISHED_BLACKSTONE_TILES, Blocks.CRACKED_POLISHED_BLACKSTONE_BRICKS);
    Block POLISHED_BLACKSTONE_TILE_STAIRS = regStairBlock(ChiseledBlockItemIds.POLISHED_BLACKSTONE_TILE_STAIRS, POLISHED_BLACKSTONE_TILES);
    Block POLISHED_BLACKSTONE_TILE_SLAB = regSlabBlock(ChiseledBlockItemIds.POLISHED_BLACKSTONE_TILE_SLAB, Blocks.POLISHED_BLACKSTONE_BRICK_SLAB);
    Block POLISHED_BLACKSTONE_TILE_WALL = regWallBlock(ChiseledBlockItemIds.POLISHED_BLACKSTONE_TILE_WALL, Blocks.POLISHED_BLACKSTONE_BRICK_WALL);

    Block END_STONE_STAIRS = regStairBlock(ChiseledBlockItemIds.END_STONE_STAIRS, Blocks.END_STONE);
    Block END_STONE_SLAB = regSlabBlock(ChiseledBlockItemIds.END_STONE_SLAB, Blocks.END_STONE);
    Block END_STONE_WALL = regWallBlock(ChiseledBlockItemIds.END_STONE_WALL, Blocks.END_STONE);
    Block POLISHED_END_STONE = regBlock(ChiseledBlockItemIds.POLISHED_END_STONE, Blocks.END_STONE_BRICKS);
    Block POLISHED_END_STONE_STAIRS = regStairBlock(ChiseledBlockItemIds.POLISHED_END_STONE_STAIRS, POLISHED_END_STONE);
    Block POLISHED_END_STONE_SLAB = regSlabBlock(ChiseledBlockItemIds.POLISHED_END_STONE_SLAB, Blocks.END_STONE_BRICK_SLAB);
    Block POLISHED_END_STONE_WALL = regWallBlock(ChiseledBlockItemIds.POLISHED_END_STONE_WALL, Blocks.END_STONE_BRICK_WALL);
    Block CRACKED_END_STONE_BRICKS = regBlock(ChiseledBlockItemIds.CRACKED_END_STONE_BRICKS, Blocks.END_STONE_BRICKS);
    Block CUT_END_STONE_BRICKS = regBlock(ChiseledBlockItemIds.CUT_END_STONE_BRICKS, Blocks.END_STONE_BRICKS);
    Block CRACKED_CUT_END_STONE_BRICKS = regBlock(ChiseledBlockItemIds.CRACKED_CUT_END_STONE_BRICKS, Blocks.END_STONE_BRICKS);
    Block CUT_END_STONE_BRICK_STAIRS = regStairBlock(ChiseledBlockItemIds.CUT_END_STONE_BRICK_STAIRS, CUT_END_STONE_BRICKS);
    Block CUT_END_STONE_BRICK_SLAB = regSlabBlock(ChiseledBlockItemIds.CUT_END_STONE_BRICK_SLAB, Blocks.END_STONE_BRICK_SLAB);
    Block END_STONE_TILES = regBlock(ChiseledBlockItemIds.END_STONE_TILES, Blocks.END_STONE_BRICKS);
    Block CRACKED_END_STONE_TILES = regBlock(ChiseledBlockItemIds.CRACKED_END_STONE_TILES, Blocks.END_STONE_BRICKS);
    Block END_STONE_TILE_STAIRS = regStairBlock(ChiseledBlockItemIds.END_STONE_TILE_STAIRS, END_STONE_TILES);
    Block END_STONE_TILE_SLAB = regSlabBlock(ChiseledBlockItemIds.END_STONE_TILE_SLAB, Blocks.END_STONE_BRICK_SLAB);
    Block END_STONE_TILE_WALL = regWallBlock(ChiseledBlockItemIds.END_STONE_TILE_WALL, Blocks.END_STONE_BRICK_WALL);

    Block POLISHED_AMETHYST = regAmethystBlock(ChiseledBlockItemIds.POLISHED_AMETHYST, Blocks.AMETHYST_BLOCK);
    Block POLISHED_AMETHYST_STAIRS = regAmethystStairBlock(ChiseledBlockItemIds.POLISHED_AMETHYST_STAIRS, POLISHED_AMETHYST);
    Block POLISHED_AMETHYST_SLAB = regAmethystSlabBlock(ChiseledBlockItemIds.POLISHED_AMETHYST_SLAB, Blocks.AMETHYST_BLOCK);
    Block POLISHED_AMETHYST_WALL = regAmethystWallBlock(ChiseledBlockItemIds.POLISHED_AMETHYST_WALL, Blocks.AMETHYST_BLOCK);
    Block AMETHYST_BRICKS = regAmethystBlock(ChiseledBlockItemIds.AMETHYST_BRICKS, Blocks.AMETHYST_BLOCK);
    Block AMETHYST_BRICK_STAIRS = regAmethystStairBlock(ChiseledBlockItemIds.AMETHYST_BRICK_STAIRS, AMETHYST_BRICKS);
    Block AMETHYST_BRICK_SLAB = regAmethystSlabBlock(ChiseledBlockItemIds.AMETHYST_BRICK_SLAB, Blocks.AMETHYST_BLOCK);
    Block AMETHYST_BRICK_WALL = regAmethystWallBlock(ChiseledBlockItemIds.AMETHYST_BRICK_WALL, Blocks.AMETHYST_BLOCK);
    Block CUT_AMETHYST_BRICKS = regAmethystBlock(ChiseledBlockItemIds.CUT_AMETHYST_BRICKS, Blocks.AMETHYST_BLOCK);
    Block CUT_AMETHYST_BRICK_STAIRS = regAmethystStairBlock(ChiseledBlockItemIds.CUT_AMETHYST_BRICK_STAIRS, CUT_AMETHYST_BRICKS);
    Block CUT_AMETHYST_BRICK_SLAB = regAmethystSlabBlock(ChiseledBlockItemIds.CUT_AMETHYST_BRICK_SLAB, Blocks.AMETHYST_BLOCK);

    Block QUARTZ_WALL = regWallBlock(ChiseledBlockItemIds.QUARTZ_WALL, Blocks.QUARTZ_BLOCK);
    Block SMOOTH_QUARTZ_WALL = regWallBlock(ChiseledBlockItemIds.SMOOTH_QUARTZ_WALL, Blocks.SMOOTH_QUARTZ);
    Block QUARTZ_BRICK_STAIRS = regStairBlock(ChiseledBlockItemIds.QUARTZ_BRICK_STAIRS, Blocks.QUARTZ_BRICKS);
    Block QUARTZ_BRICK_SLAB = regSlabBlock(ChiseledBlockItemIds.QUARTZ_BRICK_SLAB, Blocks.QUARTZ_BRICKS);
    Block QUARTZ_BRICK_WALL = regWallBlock(ChiseledBlockItemIds.QUARTZ_BRICK_WALL, Blocks.QUARTZ_BRICKS);
    Block CUT_QUARTZ_BRICKS = regBlock(ChiseledBlockItemIds.CUT_QUARTZ_BRICKS, Blocks.QUARTZ_BRICKS);
    Block CUT_QUARTZ_BRICK_STAIRS = regStairBlock(ChiseledBlockItemIds.CUT_QUARTZ_BRICK_STAIRS, CUT_QUARTZ_BRICKS);
    Block CUT_QUARTZ_BRICK_SLAB = regSlabBlock(ChiseledBlockItemIds.CUT_QUARTZ_BRICK_SLAB, Blocks.QUARTZ_BRICKS);
    Block QUARTZ_TILES = regBlock(ChiseledBlockItemIds.QUARTZ_TILES, Blocks.QUARTZ_BRICKS);
    Block QUARTZ_TILE_STAIRS = regStairBlock(ChiseledBlockItemIds.QUARTZ_TILE_STAIRS, QUARTZ_TILES);
    Block QUARTZ_TILE_SLAB = regSlabBlock(ChiseledBlockItemIds.QUARTZ_TILE_SLAB, Blocks.QUARTZ_BRICKS);
    Block QUARTZ_TILE_WALL = regWallBlock(ChiseledBlockItemIds.QUARTZ_TILE_WALL, Blocks.QUARTZ_BRICKS);

    Block NETHERITE_STAIRS = regStairBlock(ChiseledBlockItemIds.NETHERITE_STAIRS, Blocks.NETHERITE_BLOCK);

    Block TERRACOTTA_BRICKS = regBlock(ChiseledBlockItemIds.TERRACOTTA_BRICKS, Blocks.TERRACOTTA);
    Block TERRACOTTA_BRICK_STAIRS = regStairBlock(ChiseledBlockItemIds.TERRACOTTA_BRICK_STAIRS, TERRACOTTA_BRICKS);
    Block TERRACOTTA_BRICK_SLAB = regSlabBlock(ChiseledBlockItemIds.TERRACOTTA_BRICK_SLAB, Blocks.TERRACOTTA);
    Block TERRACOTTA_BRICK_WALL = regWallBlock(ChiseledBlockItemIds.TERRACOTTA_BRICK_WALL, Blocks.TERRACOTTA);
    Block TERRACOTTA_STAIRS = regStairBlock(ChiseledBlockItemIds.TERRACOTTA_STAIRS, Blocks.TERRACOTTA);
    Block TERRACOTTA_SLAB = regSlabBlock(ChiseledBlockItemIds.TERRACOTTA_SLAB, Blocks.TERRACOTTA);
    Block TERRACOTTA_WALL = regWallBlock(ChiseledBlockItemIds.TERRACOTTA_WALL, Blocks.TERRACOTTA);
    ColorCollection<Block> DYED_TERRACOTTA_BRICKS = regDyedBlocks(ChiseledBlockItemIds.DYED_TERRACOTTA_BRICKS, Blocks.DYED_TERRACOTTA);
    ColorCollection<Block> DYED_TERRACOTTA_BRICK_STAIRS = regDyedStairBlocks(ChiseledBlockItemIds.DYED_TERRACOTTA_BRICK_STAIRS, DYED_TERRACOTTA_BRICKS);
    ColorCollection<Block> DYED_TERRACOTTA_BRICK_SLAB = regDyedSlabBlocks(ChiseledBlockItemIds.DYED_TERRACOTTA_BRICK_SLAB, Blocks.DYED_TERRACOTTA);
    ColorCollection<Block> DYED_TERRACOTTA_BRICK_WALL = regDyedWallBlocks(ChiseledBlockItemIds.DYED_TERRACOTTA_BRICK_WALL, Blocks.DYED_TERRACOTTA);
    ColorCollection<Block> DYED_TERRACOTTA_STAIRS = regDyedStairBlocks(ChiseledBlockItemIds.DYED_TERRACOTTA_STAIRS, Blocks.DYED_TERRACOTTA);
    ColorCollection<Block> DYED_TERRACOTTA_SLAB = regDyedSlabBlocks(ChiseledBlockItemIds.DYED_TERRACOTTA_SLAB, Blocks.DYED_TERRACOTTA);
    ColorCollection<Block> DYED_TERRACOTTA_WALL = regDyedWallBlocks(ChiseledBlockItemIds.DYED_TERRACOTTA_WALL, Blocks.DYED_TERRACOTTA);
    ColorCollection<Block> CONCRETE_WALL = regDyedWallBlocks(ChiseledBlockItemIds.CONCRETE_WALL, Blocks.CONCRETE);

    static Block regAmethystBlock(BlockItemId id, Block baseBlock) {
        return regBlock(id, AmethystBlock::new, baseBlock.properties().strength(1.75F));
    }
    static Block regAmethystStairBlock(BlockItemId id, Block baseBlock) {
        return regBlock(id, p -> new AmethystStairBlock(baseBlock.defaultBlockState(), p), baseBlock.properties().isViewBlocking(Blocks.NEAR_PLANE_INTERSECTS_OUTLINE).strength(1.75F));
    }
    static Block regAmethystSlabBlock(BlockItemId id, Block baseBlock) {
        return regBlock(id, AmethystSlabBlock::new, baseBlock.properties().isViewBlocking(Blocks.NEAR_PLANE_INTERSECTS_OUTLINE).strength(1.75F));
    }
    static Block regAmethystWallBlock(BlockItemId id, Block baseBlock) {
        return regBlock(id, AmethystWallBlock::new, baseBlock.properties().forceSolidOn().strength(1.75F));
    }
    private static ColorCollection<Block> regDyedBlocks(ColorCollection<BlockItemId> ids, ColorCollection<Block> baseBlock) {
        return ColorCollection.zipMap(ColorCollection.VALUES, ids, (color, id) -> regBlock(id, baseBlock.pick(color)));
    }
    private static ColorCollection<Block> regDyedStairBlocks(ColorCollection<BlockItemId> ids, ColorCollection<Block> baseBlock) {
        return ColorCollection.zipMap(ColorCollection.VALUES, ids, (color, id) -> regStairBlock(id, baseBlock.pick(color)));
    }
    private static ColorCollection<Block> regDyedSlabBlocks(ColorCollection<BlockItemId> ids, ColorCollection<Block> baseBlock) {
        return ColorCollection.zipMap(ColorCollection.VALUES, ids, (color, id) -> regSlabBlock(id, baseBlock.pick(color)));
    }
    private static ColorCollection<Block> regDyedWallBlocks(ColorCollection<BlockItemId> ids, ColorCollection<Block> baseBlock) {
        return ColorCollection.zipMap(ColorCollection.VALUES, ids, (color, id) -> regWallBlock(id, baseBlock.pick(color)));
    }
    static void init() {}
}
