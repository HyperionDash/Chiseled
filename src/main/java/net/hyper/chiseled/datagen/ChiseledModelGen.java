package net.hyper.chiseled.datagen;

import net.fabricmc.fabric.api.client.datagen.v1.provider.FabricModelProvider;
import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.hyper.chiseled.registry.ChiseledBlocks;
import net.minecraft.client.data.models.BlockModelGenerators;
import net.minecraft.client.data.models.ItemModelGenerators;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.level.block.Blocks;
import org.jspecify.annotations.NonNull;

import static net.hyper.chiseled.registry.ChiseledBlocks.*;
import static net.hyper.silliestlib.utils.SilliestLibDataUtils.*;

public class ChiseledModelGen extends FabricModelProvider {
    public ChiseledModelGen(FabricPackOutput output) {
        super(output);
    }

    @Override
    public void generateBlockStateModels(@NonNull BlockModelGenerators blockModelGenerators) {
        createStandaloneWall(STONE_WALL, Blocks.STONE, blockModelGenerators);
        blockModelGenerators.family(POLISHED_STONE).stairs(POLISHED_STONE_STAIRS).slab(POLISHED_STONE_SLAB).wall(POLISHED_STONE_WALL);
        blockModelGenerators.family(CUT_STONE_BRICKS).stairs(CUT_STONE_BRICK_STAIRS).slab(CUT_STONE_BRICK_SLAB);
        blockModelGenerators.createTrivialCube(CRACKED_CUT_STONE_BRICKS);
        blockModelGenerators.family(MOSSY_CUT_STONE_BRICKS).stairs(MOSSY_CUT_STONE_BRICK_STAIRS).slab(MOSSY_CUT_STONE_BRICK_SLAB);
        blockModelGenerators.family(STONE_TILES).stairs(STONE_TILE_STAIRS).slab(STONE_TILE_SLAB).wall(STONE_TILE_WALL);
        blockModelGenerators.createTrivialCube(CRACKED_STONE_TILES);
        blockModelGenerators.family(MOSSY_STONE_TILES).stairs(MOSSY_STONE_TILE_STAIRS).slab(MOSSY_STONE_TILE_SLAB).wall(MOSSY_STONE_TILE_WALL);

        createStandaloneWall(ChiseledBlocks.POLISHED_GRANITE_WALL, Blocks.POLISHED_GRANITE, blockModelGenerators);
        blockModelGenerators.family(ChiseledBlocks.POLISHED_GRANITE_BRICKS).stairs(ChiseledBlocks.POLISHED_GRANITE_BRICK_STAIRS).slab(ChiseledBlocks.POLISHED_GRANITE_BRICK_SLAB).wall(ChiseledBlocks.POLISHED_GRANITE_BRICK_WALL);
        blockModelGenerators.family(ChiseledBlocks.CUT_POLISHED_GRANITE_BRICKS).stairs(ChiseledBlocks.CUT_POLISHED_GRANITE_BRICK_STAIRS).slab(ChiseledBlocks.CUT_POLISHED_GRANITE_BRICK_SLAB);
        blockModelGenerators.family(ChiseledBlocks.POLISHED_GRANITE_TILES).stairs(ChiseledBlocks.POLISHED_GRANITE_TILE_STAIRS).slab(ChiseledBlocks.POLISHED_GRANITE_TILE_SLAB).wall(ChiseledBlocks.POLISHED_GRANITE_TILE_WALL);
        
        createStandaloneWall(ChiseledBlocks.POLISHED_DIORITE_WALL, Blocks.POLISHED_DIORITE, blockModelGenerators);
        blockModelGenerators.family(ChiseledBlocks.POLISHED_DIORITE_BRICKS).stairs(ChiseledBlocks.POLISHED_DIORITE_BRICK_STAIRS).slab(ChiseledBlocks.POLISHED_DIORITE_BRICK_SLAB).wall(ChiseledBlocks.POLISHED_DIORITE_BRICK_WALL);
        blockModelGenerators.family(ChiseledBlocks.CUT_POLISHED_DIORITE_BRICKS).stairs(ChiseledBlocks.CUT_POLISHED_DIORITE_BRICK_STAIRS).slab(ChiseledBlocks.CUT_POLISHED_DIORITE_BRICK_SLAB);
        blockModelGenerators.family(ChiseledBlocks.POLISHED_DIORITE_TILES).stairs(ChiseledBlocks.POLISHED_DIORITE_TILE_STAIRS).slab(ChiseledBlocks.POLISHED_DIORITE_TILE_SLAB).wall(ChiseledBlocks.POLISHED_DIORITE_TILE_WALL);
        
        createStandaloneWall(ChiseledBlocks.POLISHED_ANDESITE_WALL, Blocks.POLISHED_ANDESITE, blockModelGenerators);
        blockModelGenerators.family(ChiseledBlocks.POLISHED_ANDESITE_BRICKS).stairs(ChiseledBlocks.POLISHED_ANDESITE_BRICK_STAIRS).slab(ChiseledBlocks.POLISHED_ANDESITE_BRICK_SLAB).wall(ChiseledBlocks.POLISHED_ANDESITE_BRICK_WALL);
        blockModelGenerators.family(ChiseledBlocks.CUT_POLISHED_ANDESITE_BRICKS).stairs(ChiseledBlocks.CUT_POLISHED_ANDESITE_BRICK_STAIRS).slab(ChiseledBlocks.CUT_POLISHED_ANDESITE_BRICK_SLAB);
        blockModelGenerators.family(ChiseledBlocks.POLISHED_ANDESITE_TILES).stairs(ChiseledBlocks.POLISHED_ANDESITE_TILE_STAIRS).slab(ChiseledBlocks.POLISHED_ANDESITE_TILE_SLAB).wall(ChiseledBlocks.POLISHED_ANDESITE_TILE_WALL);

        blockModelGenerators.family(ChiseledBlocks.CUT_DEEPSLATE_BRICKS).stairs(ChiseledBlocks.CUT_DEEPSLATE_BRICK_STAIRS).slab(ChiseledBlocks.CUT_DEEPSLATE_BRICK_SLAB);
        blockModelGenerators.createTrivialCube(CRACKED_CUT_DEEPSLATE_BRICKS);

        blockModelGenerators.family(ChiseledBlocks.CUT_TUFF_BRICKS).stairs(ChiseledBlocks.CUT_TUFF_BRICK_STAIRS).slab(ChiseledBlocks.CUT_TUFF_BRICK_SLAB);

        blockModelGenerators.createTrivialCube(ChiseledBlocks.CRACKED_BRICKS);
        blockModelGenerators.family(ChiseledBlocks.WEATHERED_BRICKS).stairs(ChiseledBlocks.WEATHERED_BRICK_STAIRS).slab(ChiseledBlocks.WEATHERED_BRICK_SLAB).wall(ChiseledBlocks.WEATHERED_BRICK_WALL);
        blockModelGenerators.family(ChiseledBlocks.MOSSY_BRICKS).stairs(ChiseledBlocks.MOSSY_BRICK_STAIRS).slab(ChiseledBlocks.MOSSY_BRICK_SLAB).wall(ChiseledBlocks.MOSSY_BRICK_WALL);

        createStandaloneStairs(ChiseledBlocks.PACKED_MUD_STAIRS, Blocks.PACKED_MUD, blockModelGenerators);
        createStandaloneSlab(ChiseledBlocks.PACKED_MUD_SLAB, Blocks.PACKED_MUD, blockModelGenerators);
        createStandaloneWall(ChiseledBlocks.PACKED_MUD_WALL, Blocks.PACKED_MUD, blockModelGenerators);

        blockModelGenerators.family(TERRACOTTA_BRICKS).stairs(TERRACOTTA_BRICK_STAIRS).slab(TERRACOTTA_BRICK_SLAB).wall(TERRACOTTA_BRICK_WALL);
        createStandaloneStairs(TERRACOTTA_STAIRS, Blocks.TERRACOTTA, blockModelGenerators);
        createStandaloneSlab(TERRACOTTA_SLAB, Blocks.TERRACOTTA, blockModelGenerators);
        createStandaloneWall(TERRACOTTA_WALL, Blocks.TERRACOTTA, blockModelGenerators);
        for (DyeColor dyeColor : DyeColor.values()) {
            blockModelGenerators.family(DYED_TERRACOTTA_BRICKS.pick(dyeColor)).stairs(DYED_TERRACOTTA_BRICK_STAIRS.pick(dyeColor)).slab(DYED_TERRACOTTA_BRICK_SLAB.pick(dyeColor)).wall(DYED_TERRACOTTA_BRICK_WALL.pick(dyeColor));
            createStandaloneStairs(DYED_TERRACOTTA_STAIRS.pick(dyeColor), Blocks.DYED_TERRACOTTA.pick(dyeColor), blockModelGenerators);
            createStandaloneSlab(DYED_TERRACOTTA_SLAB.pick(dyeColor), Blocks.DYED_TERRACOTTA.pick(dyeColor), blockModelGenerators);
            createStandaloneWall(DYED_TERRACOTTA_WALL.pick(dyeColor), Blocks.DYED_TERRACOTTA.pick(dyeColor), blockModelGenerators);
            createStandaloneWall(CONCRETE_WALL.pick(dyeColor), Blocks.CONCRETE.pick(dyeColor), blockModelGenerators);
        }
    }

    @Override
    public void generateItemModels(@NonNull ItemModelGenerators itemModelGenerators) {}
}
