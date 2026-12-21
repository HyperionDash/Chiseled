package net.hyper.chiseled.datagen;

import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricBlockLootSubProvider;
import net.hyper.chiseled.registry.ChiseledBlocks;
import net.minecraft.core.HolderLookup;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.level.block.Block;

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
