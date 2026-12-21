package net.hyper.chiseled.registry;

import net.hyper.chiseled.reference.ChiseledBlockItemIds;
import net.minecraft.references.BlockItemId;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.ColorCollection;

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
