package net.hyper.chiseled.registry;

import net.hyper.chiseled.reference.ChiseledBlockItemIds;
import net.minecraft.references.BlockItemId;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.ColorCollection;

import static net.hyper.silliestlib.utils.SilliestLibRegUtils.*;

public interface ChiseledItems {
    Item STONE_WALL = regBlockItem(ChiseledBlockItemIds.STONE_WALL, ChiseledBlocks.STONE_WALL);
    Item POLISHED_STONE = regBlockItem(ChiseledBlockItemIds.POLISHED_STONE, ChiseledBlocks.POLISHED_STONE);
    Item POLISHED_STONE_STAIRS = regBlockItem(ChiseledBlockItemIds.POLISHED_STONE_STAIRS, ChiseledBlocks.POLISHED_STONE_STAIRS);
    Item POLISHED_STONE_SLAB = regBlockItem(ChiseledBlockItemIds.POLISHED_STONE_SLAB, ChiseledBlocks.POLISHED_STONE_SLAB);
    Item POLISHED_STONE_WALL = regBlockItem(ChiseledBlockItemIds.POLISHED_STONE_WALL, ChiseledBlocks.POLISHED_STONE_WALL);
    Item CUT_STONE_BRICKS = regBlockItem(ChiseledBlockItemIds.CUT_STONE_BRICKS, ChiseledBlocks.CUT_STONE_BRICKS);
    Item CRACKED_CUT_STONE_BRICKS = regBlockItem(ChiseledBlockItemIds.CRACKED_CUT_STONE_BRICKS, ChiseledBlocks.CRACKED_CUT_STONE_BRICKS);
    Item CUT_STONE_BRICK_STAIRS = regBlockItem(ChiseledBlockItemIds.CUT_STONE_BRICK_STAIRS, ChiseledBlocks.CUT_STONE_BRICK_STAIRS);
    Item CUT_STONE_BRICK_SLAB = regBlockItem(ChiseledBlockItemIds.CUT_STONE_BRICK_SLAB, ChiseledBlocks.CUT_STONE_BRICK_SLAB);
    Item MOSSY_CUT_STONE_BRICKS = regBlockItem(ChiseledBlockItemIds.MOSSY_CUT_STONE_BRICKS, ChiseledBlocks.MOSSY_CUT_STONE_BRICKS);
    Item MOSSY_CUT_STONE_BRICK_STAIRS = regBlockItem(ChiseledBlockItemIds.MOSSY_CUT_STONE_BRICK_STAIRS, ChiseledBlocks.MOSSY_CUT_STONE_BRICK_STAIRS);
    Item MOSSY_CUT_STONE_BRICK_SLAB = regBlockItem(ChiseledBlockItemIds.MOSSY_CUT_STONE_BRICK_SLAB, ChiseledBlocks.MOSSY_CUT_STONE_BRICK_SLAB);
    Item STONE_TILES = regBlockItem(ChiseledBlockItemIds.STONE_TILES, ChiseledBlocks.STONE_TILES);
    Item CRACKED_STONE_TILES = regBlockItem(ChiseledBlockItemIds.CRACKED_STONE_TILES, ChiseledBlocks.CRACKED_STONE_TILES);
    Item STONE_TILE_STAIRS = regBlockItem(ChiseledBlockItemIds.STONE_TILE_STAIRS, ChiseledBlocks.STONE_TILE_STAIRS);
    Item STONE_TILE_SLAB = regBlockItem(ChiseledBlockItemIds.STONE_TILE_SLAB, ChiseledBlocks.STONE_TILE_SLAB);
    Item STONE_TILE_WALL = regBlockItem(ChiseledBlockItemIds.STONE_TILE_WALL, ChiseledBlocks.STONE_TILE_WALL);
    Item MOSSY_STONE_TILES = regBlockItem(ChiseledBlockItemIds.MOSSY_STONE_TILES, ChiseledBlocks.MOSSY_STONE_TILES);
    Item MOSSY_STONE_TILE_STAIRS = regBlockItem(ChiseledBlockItemIds.MOSSY_STONE_TILE_STAIRS, ChiseledBlocks.MOSSY_STONE_TILE_STAIRS);
    Item MOSSY_STONE_TILE_SLAB = regBlockItem(ChiseledBlockItemIds.MOSSY_STONE_TILE_SLAB, ChiseledBlocks.MOSSY_STONE_TILE_SLAB);
    Item MOSSY_STONE_TILE_WALL = regBlockItem(ChiseledBlockItemIds.MOSSY_STONE_TILE_WALL, ChiseledBlocks.MOSSY_STONE_TILE_WALL);

    Item POLISHED_GRANITE_WALL = regBlockItem(ChiseledBlockItemIds.POLISHED_GRANITE_WALL, ChiseledBlocks.POLISHED_GRANITE_WALL);
    Item POLISHED_GRANITE_BRICKS = regBlockItem(ChiseledBlockItemIds.POLISHED_GRANITE_BRICKS, ChiseledBlocks.POLISHED_GRANITE_BRICKS);
    Item POLISHED_GRANITE_BRICK_STAIRS = regBlockItem(ChiseledBlockItemIds.POLISHED_GRANITE_BRICK_STAIRS, ChiseledBlocks.POLISHED_GRANITE_BRICK_STAIRS);
    Item POLISHED_GRANITE_BRICK_SLAB = regBlockItem(ChiseledBlockItemIds.POLISHED_GRANITE_BRICK_SLAB, ChiseledBlocks.POLISHED_GRANITE_BRICK_SLAB);
    Item POLISHED_GRANITE_BRICK_WALL = regBlockItem(ChiseledBlockItemIds.POLISHED_GRANITE_BRICK_WALL, ChiseledBlocks.POLISHED_GRANITE_BRICK_WALL);
    Item CUT_POLISHED_GRANITE_BRICKS = regBlockItem(ChiseledBlockItemIds.CUT_POLISHED_GRANITE_BRICKS, ChiseledBlocks.CUT_POLISHED_GRANITE_BRICKS);
    Item CUT_POLISHED_GRANITE_BRICK_STAIRS = regBlockItem(ChiseledBlockItemIds.CUT_POLISHED_GRANITE_BRICK_STAIRS, ChiseledBlocks.CUT_POLISHED_GRANITE_BRICK_STAIRS);
    Item CUT_POLISHED_GRANITE_BRICK_SLAB = regBlockItem(ChiseledBlockItemIds.CUT_POLISHED_GRANITE_BRICK_SLAB, ChiseledBlocks.CUT_POLISHED_GRANITE_BRICK_SLAB);
    Item POLISHED_GRANITE_TILES = regBlockItem(ChiseledBlockItemIds.POLISHED_GRANITE_TILES, ChiseledBlocks.POLISHED_GRANITE_TILES);
    Item POLISHED_GRANITE_TILE_STAIRS = regBlockItem(ChiseledBlockItemIds.POLISHED_GRANITE_TILE_STAIRS, ChiseledBlocks.POLISHED_GRANITE_TILE_STAIRS);
    Item POLISHED_GRANITE_TILE_SLAB = regBlockItem(ChiseledBlockItemIds.POLISHED_GRANITE_TILE_SLAB, ChiseledBlocks.POLISHED_GRANITE_TILE_SLAB);
    Item POLISHED_GRANITE_TILE_WALL = regBlockItem(ChiseledBlockItemIds.POLISHED_GRANITE_TILE_WALL, ChiseledBlocks.POLISHED_GRANITE_TILE_WALL);

    Item POLISHED_DIORITE_WALL = regBlockItem(ChiseledBlockItemIds.POLISHED_DIORITE_WALL, ChiseledBlocks.POLISHED_DIORITE_WALL);
    Item POLISHED_DIORITE_BRICKS = regBlockItem(ChiseledBlockItemIds.POLISHED_DIORITE_BRICKS, ChiseledBlocks.POLISHED_DIORITE_BRICKS);
    Item POLISHED_DIORITE_BRICK_STAIRS = regBlockItem(ChiseledBlockItemIds.POLISHED_DIORITE_BRICK_STAIRS, ChiseledBlocks.POLISHED_DIORITE_BRICK_STAIRS);
    Item POLISHED_DIORITE_BRICK_SLAB = regBlockItem(ChiseledBlockItemIds.POLISHED_DIORITE_BRICK_SLAB, ChiseledBlocks.POLISHED_DIORITE_BRICK_SLAB);
    Item POLISHED_DIORITE_BRICK_WALL = regBlockItem(ChiseledBlockItemIds.POLISHED_DIORITE_BRICK_WALL, ChiseledBlocks.POLISHED_DIORITE_BRICK_WALL);
    Item CUT_POLISHED_DIORITE_BRICKS = regBlockItem(ChiseledBlockItemIds.CUT_POLISHED_DIORITE_BRICKS, ChiseledBlocks.CUT_POLISHED_DIORITE_BRICKS);
    Item CUT_POLISHED_DIORITE_BRICK_STAIRS = regBlockItem(ChiseledBlockItemIds.CUT_POLISHED_DIORITE_BRICK_STAIRS, ChiseledBlocks.CUT_POLISHED_DIORITE_BRICK_STAIRS);
    Item CUT_POLISHED_DIORITE_BRICK_SLAB = regBlockItem(ChiseledBlockItemIds.CUT_POLISHED_DIORITE_BRICK_SLAB, ChiseledBlocks.CUT_POLISHED_DIORITE_BRICK_SLAB);
    Item POLISHED_DIORITE_TILES = regBlockItem(ChiseledBlockItemIds.POLISHED_DIORITE_TILES, ChiseledBlocks.POLISHED_DIORITE_TILES);
    Item POLISHED_DIORITE_TILE_STAIRS = regBlockItem(ChiseledBlockItemIds.POLISHED_DIORITE_TILE_STAIRS, ChiseledBlocks.POLISHED_DIORITE_TILE_STAIRS);
    Item POLISHED_DIORITE_TILE_SLAB = regBlockItem(ChiseledBlockItemIds.POLISHED_DIORITE_TILE_SLAB, ChiseledBlocks.POLISHED_DIORITE_TILE_SLAB);
    Item POLISHED_DIORITE_TILE_WALL = regBlockItem(ChiseledBlockItemIds.POLISHED_DIORITE_TILE_WALL, ChiseledBlocks.POLISHED_DIORITE_TILE_WALL);

    Item POLISHED_ANDESITE_WALL = regBlockItem(ChiseledBlockItemIds.POLISHED_ANDESITE_WALL, ChiseledBlocks.POLISHED_ANDESITE_WALL);
    Item POLISHED_ANDESITE_BRICKS = regBlockItem(ChiseledBlockItemIds.POLISHED_ANDESITE_BRICKS, ChiseledBlocks.POLISHED_ANDESITE_BRICKS);
    Item POLISHED_ANDESITE_BRICK_STAIRS = regBlockItem(ChiseledBlockItemIds.POLISHED_ANDESITE_BRICK_STAIRS, ChiseledBlocks.POLISHED_ANDESITE_BRICK_STAIRS);
    Item POLISHED_ANDESITE_BRICK_SLAB = regBlockItem(ChiseledBlockItemIds.POLISHED_ANDESITE_BRICK_SLAB, ChiseledBlocks.POLISHED_ANDESITE_BRICK_SLAB);
    Item POLISHED_ANDESITE_BRICK_WALL = regBlockItem(ChiseledBlockItemIds.POLISHED_ANDESITE_BRICK_WALL, ChiseledBlocks.POLISHED_ANDESITE_BRICK_WALL);
    Item CUT_POLISHED_ANDESITE_BRICKS = regBlockItem(ChiseledBlockItemIds.CUT_POLISHED_ANDESITE_BRICKS, ChiseledBlocks.CUT_POLISHED_ANDESITE_BRICKS);
    Item CUT_POLISHED_ANDESITE_BRICK_STAIRS = regBlockItem(ChiseledBlockItemIds.CUT_POLISHED_ANDESITE_BRICK_STAIRS, ChiseledBlocks.CUT_POLISHED_ANDESITE_BRICK_STAIRS);
    Item CUT_POLISHED_ANDESITE_BRICK_SLAB = regBlockItem(ChiseledBlockItemIds.CUT_POLISHED_ANDESITE_BRICK_SLAB, ChiseledBlocks.CUT_POLISHED_ANDESITE_BRICK_SLAB);
    Item POLISHED_ANDESITE_TILES = regBlockItem(ChiseledBlockItemIds.POLISHED_ANDESITE_TILES, ChiseledBlocks.POLISHED_ANDESITE_TILES);
    Item POLISHED_ANDESITE_TILE_STAIRS = regBlockItem(ChiseledBlockItemIds.POLISHED_ANDESITE_TILE_STAIRS, ChiseledBlocks.POLISHED_ANDESITE_TILE_STAIRS);
    Item POLISHED_ANDESITE_TILE_SLAB = regBlockItem(ChiseledBlockItemIds.POLISHED_ANDESITE_TILE_SLAB, ChiseledBlocks.POLISHED_ANDESITE_TILE_SLAB);
    Item POLISHED_ANDESITE_TILE_WALL = regBlockItem(ChiseledBlockItemIds.POLISHED_ANDESITE_TILE_WALL, ChiseledBlocks.POLISHED_ANDESITE_TILE_WALL);

    Item CUT_DEEPSLATE_BRICKS = regBlockItem(ChiseledBlockItemIds.CUT_DEEPSLATE_BRICKS, ChiseledBlocks.CUT_DEEPSLATE_BRICKS);
    Item CRACKED_CUT_DEEPSLATE_BRICKS = regBlockItem(ChiseledBlockItemIds.CRACKED_CUT_DEEPSLATE_BRICKS, ChiseledBlocks.CRACKED_CUT_DEEPSLATE_BRICKS);
    Item CUT_DEEPSLATE_BRICK_STAIRS = regBlockItem(ChiseledBlockItemIds.CUT_DEEPSLATE_BRICK_STAIRS, ChiseledBlocks.CUT_DEEPSLATE_BRICK_STAIRS);
    Item CUT_DEEPSLATE_BRICK_SLAB = regBlockItem(ChiseledBlockItemIds.CUT_DEEPSLATE_BRICK_SLAB, ChiseledBlocks.CUT_DEEPSLATE_BRICK_SLAB);
    
    Item CUT_TUFF_BRICKS = regBlockItem(ChiseledBlockItemIds.CUT_TUFF_BRICKS, ChiseledBlocks.CUT_TUFF_BRICKS);
    Item CUT_TUFF_BRICK_STAIRS = regBlockItem(ChiseledBlockItemIds.CUT_TUFF_BRICK_STAIRS, ChiseledBlocks.CUT_TUFF_BRICK_STAIRS);
    Item CUT_TUFF_BRICK_SLAB = regBlockItem(ChiseledBlockItemIds.CUT_TUFF_BRICK_SLAB, ChiseledBlocks.CUT_TUFF_BRICK_SLAB);

    Item CRACKED_BRICKS = regBlockItem(ChiseledBlockItemIds.CRACKED_BRICKS, ChiseledBlocks.CRACKED_BRICKS);
    Item WEATHERED_BRICKS = regBlockItem(ChiseledBlockItemIds.WEATHERED_BRICKS, ChiseledBlocks.WEATHERED_BRICKS);
    Item WEATHERED_BRICK_STAIRS = regBlockItem(ChiseledBlockItemIds.WEATHERED_BRICK_STAIRS, ChiseledBlocks.WEATHERED_BRICK_STAIRS);
    Item WEATHERED_BRICK_SLAB = regBlockItem(ChiseledBlockItemIds.WEATHERED_BRICK_SLAB, ChiseledBlocks.WEATHERED_BRICK_SLAB);
    Item WEATHERED_BRICK_WALL = regBlockItem(ChiseledBlockItemIds.WEATHERED_BRICK_WALL, ChiseledBlocks.WEATHERED_BRICK_WALL);
    Item MOSSY_BRICKS = regBlockItem(ChiseledBlockItemIds.MOSSY_BRICKS, ChiseledBlocks.MOSSY_BRICKS);
    Item MOSSY_BRICK_STAIRS = regBlockItem(ChiseledBlockItemIds.MOSSY_BRICK_STAIRS, ChiseledBlocks.MOSSY_BRICK_STAIRS);
    Item MOSSY_BRICK_SLAB = regBlockItem(ChiseledBlockItemIds.MOSSY_BRICK_SLAB, ChiseledBlocks.MOSSY_BRICK_SLAB);
    Item MOSSY_BRICK_WALL = regBlockItem(ChiseledBlockItemIds.MOSSY_BRICK_WALL, ChiseledBlocks.MOSSY_BRICK_WALL);

    Item PACKED_MUD_STAIRS = regBlockItem(ChiseledBlockItemIds.PACKED_MUD_STAIRS, ChiseledBlocks.PACKED_MUD_STAIRS);
    Item PACKED_MUD_SLAB = regBlockItem(ChiseledBlockItemIds.PACKED_MUD_SLAB, ChiseledBlocks.PACKED_MUD_SLAB);
    Item PACKED_MUD_WALL = regBlockItem(ChiseledBlockItemIds.PACKED_MUD_WALL, ChiseledBlocks.PACKED_MUD_WALL);
    Item CUT_MUD_BRICKS = regBlockItem(ChiseledBlockItemIds.CUT_MUD_BRICKS, ChiseledBlocks.CUT_MUD_BRICKS);
    Item CUT_MUD_BRICK_STAIRS = regBlockItem(ChiseledBlockItemIds.CUT_MUD_BRICK_STAIRS, ChiseledBlocks.CUT_MUD_BRICK_STAIRS);
    Item CUT_MUD_BRICK_SLAB = regBlockItem(ChiseledBlockItemIds.CUT_MUD_BRICK_SLAB, ChiseledBlocks.CUT_MUD_BRICK_SLAB);
    Item MUD_TILES = regBlockItem(ChiseledBlockItemIds.MUD_TILES, ChiseledBlocks.MUD_TILES);
    Item MUD_TILE_STAIRS = regBlockItem(ChiseledBlockItemIds.MUD_TILE_STAIRS, ChiseledBlocks.MUD_TILE_STAIRS);
    Item MUD_TILE_SLAB = regBlockItem(ChiseledBlockItemIds.MUD_TILE_SLAB, ChiseledBlocks.MUD_TILE_SLAB);
    Item MUD_TILE_WALL = regBlockItem(ChiseledBlockItemIds.MUD_TILE_WALL, ChiseledBlocks.MUD_TILE_WALL);

    Item TERRACOTTA_BRICKS = regBlockItem(ChiseledBlockItemIds.TERRACOTTA_BRICKS, ChiseledBlocks.TERRACOTTA_BRICKS);
    Item TERRACOTTA_BRICK_STAIRS = regBlockItem(ChiseledBlockItemIds.TERRACOTTA_BRICK_STAIRS, ChiseledBlocks.TERRACOTTA_BRICK_STAIRS);
    Item TERRACOTTA_BRICK_SLAB = regBlockItem(ChiseledBlockItemIds.TERRACOTTA_BRICK_SLAB, ChiseledBlocks.TERRACOTTA_BRICK_SLAB);
    Item TERRACOTTA_BRICK_WALL = regBlockItem(ChiseledBlockItemIds.TERRACOTTA_BRICK_WALL, ChiseledBlocks.TERRACOTTA_BRICK_WALL);
    Item TERRACOTTA_STAIRS = regBlockItem(ChiseledBlockItemIds.TERRACOTTA_STAIRS, ChiseledBlocks.TERRACOTTA_STAIRS);
    Item TERRACOTTA_SLAB = regBlockItem(ChiseledBlockItemIds.TERRACOTTA_SLAB, ChiseledBlocks.TERRACOTTA_SLAB);
    Item TERRACOTTA_WALL = regBlockItem(ChiseledBlockItemIds.TERRACOTTA_WALL, ChiseledBlocks.TERRACOTTA_WALL);
    ColorCollection<Item> DYED_TERRACOTTA_BRICKS =  regDyedBlockItems(ChiseledBlockItemIds.DYED_TERRACOTTA_BRICKS, ChiseledBlocks.DYED_TERRACOTTA_BRICKS);
    ColorCollection<Item> DYED_TERRACOTTA_BRICK_STAIRS =  regDyedBlockItems(ChiseledBlockItemIds.DYED_TERRACOTTA_BRICK_STAIRS, ChiseledBlocks.DYED_TERRACOTTA_BRICK_STAIRS);
    ColorCollection<Item> DYED_TERRACOTTA_BRICK_SLAB =  regDyedBlockItems(ChiseledBlockItemIds.DYED_TERRACOTTA_BRICK_SLAB, ChiseledBlocks.DYED_TERRACOTTA_BRICK_SLAB);
    ColorCollection<Item> DYED_TERRACOTTA_BRICK_WALL =  regDyedBlockItems(ChiseledBlockItemIds.DYED_TERRACOTTA_BRICK_WALL, ChiseledBlocks.DYED_TERRACOTTA_BRICK_WALL);
    ColorCollection<Item> DYED_TERRACOTTA_STAIRS =  regDyedBlockItems(ChiseledBlockItemIds.DYED_TERRACOTTA_STAIRS, ChiseledBlocks.DYED_TERRACOTTA_STAIRS);
    ColorCollection<Item> DYED_TERRACOTTA_SLAB =  regDyedBlockItems(ChiseledBlockItemIds.DYED_TERRACOTTA_SLAB, ChiseledBlocks.DYED_TERRACOTTA_SLAB);
    ColorCollection<Item> DYED_TERRACOTTA_WALL =  regDyedBlockItems(ChiseledBlockItemIds.DYED_TERRACOTTA_WALL, ChiseledBlocks.DYED_TERRACOTTA_WALL);
    ColorCollection<Item> CONCRETE_WALL =  regDyedBlockItems(ChiseledBlockItemIds.CONCRETE_WALL, ChiseledBlocks.CONCRETE_WALL);

    private static ColorCollection<Item> regDyedBlockItems(ColorCollection<BlockItemId> ids, ColorCollection<Block> blocks) {
        return ColorCollection.registerBlockItems(ids, blocks, (id, block, _) -> regBlockItem(id, block));
    }
    static void init() {}
}
