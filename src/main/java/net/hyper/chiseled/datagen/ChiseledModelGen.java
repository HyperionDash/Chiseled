package net.hyper.chiseled.datagen;

import net.fabricmc.fabric.api.client.datagen.v1.provider.FabricModelProvider;
import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.minecraft.client.data.models.BlockModelGenerators;
import net.minecraft.client.data.models.ItemModelGenerators;
import net.minecraft.client.data.models.model.TextureMapping;
import net.minecraft.client.resources.model.sprite.Material;
import net.minecraft.resources.Identifier;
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

        createStandaloneWall(POLISHED_GRANITE_WALL, Blocks.POLISHED_GRANITE, blockModelGenerators);
        blockModelGenerators.family(POLISHED_GRANITE_BRICKS).stairs(POLISHED_GRANITE_BRICK_STAIRS).slab(POLISHED_GRANITE_BRICK_SLAB).wall(POLISHED_GRANITE_BRICK_WALL);
        blockModelGenerators.family(CUT_POLISHED_GRANITE_BRICKS).stairs(CUT_POLISHED_GRANITE_BRICK_STAIRS).slab(CUT_POLISHED_GRANITE_BRICK_SLAB);
        blockModelGenerators.family(POLISHED_GRANITE_TILES).stairs(POLISHED_GRANITE_TILE_STAIRS).slab(POLISHED_GRANITE_TILE_SLAB).wall(POLISHED_GRANITE_TILE_WALL);
        
        createStandaloneWall(POLISHED_DIORITE_WALL, Blocks.POLISHED_DIORITE, blockModelGenerators);
        blockModelGenerators.family(POLISHED_DIORITE_BRICKS).stairs(POLISHED_DIORITE_BRICK_STAIRS).slab(POLISHED_DIORITE_BRICK_SLAB).wall(POLISHED_DIORITE_BRICK_WALL);
        blockModelGenerators.family(CUT_POLISHED_DIORITE_BRICKS).stairs(CUT_POLISHED_DIORITE_BRICK_STAIRS).slab(CUT_POLISHED_DIORITE_BRICK_SLAB);
        blockModelGenerators.family(POLISHED_DIORITE_TILES).stairs(POLISHED_DIORITE_TILE_STAIRS).slab(POLISHED_DIORITE_TILE_SLAB).wall(POLISHED_DIORITE_TILE_WALL);
        
        createStandaloneWall(POLISHED_ANDESITE_WALL, Blocks.POLISHED_ANDESITE, blockModelGenerators);
        blockModelGenerators.family(POLISHED_ANDESITE_BRICKS).stairs(POLISHED_ANDESITE_BRICK_STAIRS).slab(POLISHED_ANDESITE_BRICK_SLAB).wall(POLISHED_ANDESITE_BRICK_WALL);
        blockModelGenerators.family(CUT_POLISHED_ANDESITE_BRICKS).stairs(CUT_POLISHED_ANDESITE_BRICK_STAIRS).slab(CUT_POLISHED_ANDESITE_BRICK_SLAB);
        blockModelGenerators.family(POLISHED_ANDESITE_TILES).stairs(POLISHED_ANDESITE_TILE_STAIRS).slab(POLISHED_ANDESITE_TILE_SLAB).wall(POLISHED_ANDESITE_TILE_WALL);

        blockModelGenerators.family(CUT_DEEPSLATE_BRICKS).stairs(CUT_DEEPSLATE_BRICK_STAIRS).slab(CUT_DEEPSLATE_BRICK_SLAB);
        blockModelGenerators.createTrivialCube(CRACKED_CUT_DEEPSLATE_BRICKS);

        blockModelGenerators.family(CUT_TUFF_BRICKS).stairs(CUT_TUFF_BRICK_STAIRS).slab(CUT_TUFF_BRICK_SLAB);

        blockModelGenerators.createTrivialCube(CRACKED_BRICKS);
        blockModelGenerators.family(WEATHERED_BRICKS).stairs(WEATHERED_BRICK_STAIRS).slab(WEATHERED_BRICK_SLAB).wall(WEATHERED_BRICK_WALL);
        blockModelGenerators.family(MOSSY_BRICKS).stairs(MOSSY_BRICK_STAIRS).slab(MOSSY_BRICK_SLAB).wall(MOSSY_BRICK_WALL);

        createStandaloneStairs(PACKED_MUD_STAIRS, Blocks.PACKED_MUD, blockModelGenerators);
        createStandaloneSlab(PACKED_MUD_SLAB, Blocks.PACKED_MUD, blockModelGenerators);
        createStandaloneWall(PACKED_MUD_WALL, Blocks.PACKED_MUD, blockModelGenerators);
        createStandaloneStairs(CUT_MUD_BRICK_STAIRS, CUT_MUD_BRICKS, blockModelGenerators);
        createStandaloneSlab(CUT_MUD_BRICK_SLAB, CUT_MUD_BRICKS, blockModelGenerators);
        createStandaloneStairs(MUD_TILE_STAIRS, MUD_TILES, blockModelGenerators);
        createStandaloneSlab(MUD_TILE_SLAB, MUD_TILES, blockModelGenerators);
        createStandaloneWall(MUD_TILE_WALL, MUD_TILES, blockModelGenerators);

        createStandaloneWall(SMOOTH_SANDSTONE_WALL, TextureMapping.getBlockTexture(Blocks.SANDSTONE, "_top"), blockModelGenerators);
        blockModelGenerators.family(SMOOTH_SANDSTONE_BRICKS).stairs(SMOOTH_SANDSTONE_BRICK_STAIRS).slab(SMOOTH_SANDSTONE_BRICK_SLAB).wall(SMOOTH_SANDSTONE_BRICK_WALL);
        blockModelGenerators.family(CUT_SMOOTH_SANDSTONE_BRICKS).stairs(CUT_SMOOTH_SANDSTONE_BRICK_STAIRS).slab(CUT_SMOOTH_SANDSTONE_BRICK_SLAB);
        blockModelGenerators.family(SMOOTH_SANDSTONE_TILES).stairs(SMOOTH_SANDSTONE_TILE_STAIRS).slab(SMOOTH_SANDSTONE_TILE_SLAB).wall(SMOOTH_SANDSTONE_TILE_WALL);

        createStandaloneWall(SMOOTH_RED_SANDSTONE_WALL, TextureMapping.getBlockTexture(Blocks.RED_SANDSTONE, "_top"), blockModelGenerators);
        blockModelGenerators.family(SMOOTH_RED_SANDSTONE_BRICKS).stairs(SMOOTH_RED_SANDSTONE_BRICK_STAIRS).slab(SMOOTH_RED_SANDSTONE_BRICK_SLAB).wall(SMOOTH_RED_SANDSTONE_BRICK_WALL);
        blockModelGenerators.family(CUT_SMOOTH_RED_SANDSTONE_BRICKS).stairs(CUT_SMOOTH_RED_SANDSTONE_BRICK_STAIRS).slab(CUT_SMOOTH_RED_SANDSTONE_BRICK_SLAB);
        blockModelGenerators.family(SMOOTH_RED_SANDSTONE_TILES).stairs(SMOOTH_RED_SANDSTONE_TILE_STAIRS).slab(SMOOTH_RED_SANDSTONE_TILE_SLAB).wall(SMOOTH_RED_SANDSTONE_TILE_WALL);

        blockModelGenerators.family(CUT_CINNABAR_BRICKS).stairs(CUT_CINNABAR_BRICK_STAIRS).slab(CUT_CINNABAR_BRICK_SLAB);
        blockModelGenerators.family(CINNABAR_TILES).stairs(CINNABAR_TILE_STAIRS).slab(CINNABAR_TILE_SLAB).wall(CINNABAR_TILE_WALL);

        blockModelGenerators.family(CUT_SULFUR_BRICKS).stairs(CUT_SULFUR_BRICK_STAIRS).slab(CUT_SULFUR_BRICK_SLAB);
        blockModelGenerators.family(SULFUR_TILES).stairs(SULFUR_TILE_STAIRS).slab(SULFUR_TILE_SLAB).wall(SULFUR_TILE_WALL);

        blockModelGenerators.family(POLISHED_PACKED_ICE).stairs(POLISHED_PACKED_ICE_STAIRS).wall(POLISHED_PACKED_ICE_WALL);
        blockModelGenerators.createDoubleSlab(POLISHED_PACKED_ICE, POLISHED_PACKED_ICE_SLAB);
        blockModelGenerators.family(CUT_PACKED_ICE_BRICKS).stairs(CUT_PACKED_ICE_BRICK_STAIRS).slab(CUT_PACKED_ICE_BRICK_SLAB);

        createStandaloneStairs(SNOW_STAIRS, new Material(Identifier.withDefaultNamespace("block/snow")), blockModelGenerators);
        createStandaloneSlab(SNOW_SLAB, Blocks.SNOW_BLOCK, new Material(Identifier.withDefaultNamespace("block/snow")), blockModelGenerators);
        createStandaloneWall(SNOW_WALL, new Material(Identifier.withDefaultNamespace("block/snow")), blockModelGenerators);
        blockModelGenerators.family(CUT_SNOW_BRICKS).stairs(CUT_SNOW_BRICK_STAIRS).slab(CUT_SNOW_BRICK_SLAB);
        blockModelGenerators.family(SNOW_TILES).stairs(SNOW_TILE_STAIRS).slab(SNOW_TILE_SLAB).wall(SNOW_TILE_WALL);

        blockModelGenerators.family(CUT_POLISHED_CALCITE_BRICKS).stairs(CUT_POLISHED_CALCITE_BRICK_STAIRS).slab(CUT_POLISHED_CALCITE_BRICK_SLAB);

        createStandaloneWall(PRISMARINE_BRICK_WALL, Blocks.PRISMARINE_BRICKS, blockModelGenerators);
        blockModelGenerators.family(CUT_PRISMARINE_BRICKS).stairs(CUT_PRISMARINE_BRICK_STAIRS).slab(CUT_PRISMARINE_BRICK_SLAB);
        blockModelGenerators.family(PRISMARINE_TILES).stairs(PRISMARINE_TILE_STAIRS).slab(PRISMARINE_TILE_SLAB).wall(PRISMARINE_TILE_WALL);

        createStandaloneWall(DARK_PRISMARINE_WALL, Blocks.DARK_PRISMARINE, blockModelGenerators);
        blockModelGenerators.family(DARK_PRISMARINE_BRICKS).stairs(DARK_PRISMARINE_BRICK_STAIRS).slab(DARK_PRISMARINE_BRICK_SLAB).wall(DARK_PRISMARINE_BRICK_WALL);
        blockModelGenerators.family(CUT_DARK_PRISMARINE_BRICKS).stairs(CUT_DARK_PRISMARINE_BRICK_STAIRS).slab(CUT_DARK_PRISMARINE_BRICK_SLAB);
        blockModelGenerators.family(DARK_PRISMARINE_TILES).stairs(DARK_PRISMARINE_TILE_STAIRS).slab(DARK_PRISMARINE_TILE_SLAB).wall(DARK_PRISMARINE_TILE_WALL);

        blockModelGenerators.createTrivialCube(CRACKED_RED_NETHER_BRICKS);
        createStandaloneFence(RED_NETHER_BRICK_FENCE, Blocks.RED_NETHER_BRICKS, blockModelGenerators);
        blockModelGenerators.createTrivialCube(CHISELED_RED_NETHER_BRICKS);

        blockModelGenerators.family(CUT_POLISHED_BLACKSTONE_BRICKS).stairs(CUT_POLISHED_BLACKSTONE_BRICK_STAIRS).slab(CUT_POLISHED_BLACKSTONE_BRICK_SLAB);
        blockModelGenerators.createTrivialCube(CRACKED_CUT_POLISHED_BLACKSTONE_BRICKS);
        blockModelGenerators.family(POLISHED_BLACKSTONE_TILES).stairs(POLISHED_BLACKSTONE_TILE_STAIRS).slab(POLISHED_BLACKSTONE_TILE_SLAB).wall(POLISHED_BLACKSTONE_TILE_WALL);
        blockModelGenerators.createTrivialCube(CRACKED_POLISHED_BLACKSTONE_TILES);

        createStandaloneStairs(END_STONE_STAIRS, Blocks.END_STONE, blockModelGenerators);
        createStandaloneSlab(END_STONE_SLAB, Blocks.END_STONE, blockModelGenerators);
        createStandaloneWall(END_STONE_WALL, Blocks.END_STONE, blockModelGenerators);
        blockModelGenerators.family(POLISHED_END_STONE).stairs(POLISHED_END_STONE_STAIRS).slab(POLISHED_END_STONE_SLAB).wall(POLISHED_END_STONE_WALL);
        blockModelGenerators.createTrivialCube(CRACKED_END_STONE_BRICKS);
        blockModelGenerators.family(CUT_END_STONE_BRICKS).stairs(CUT_END_STONE_BRICK_STAIRS).slab(CUT_END_STONE_BRICK_SLAB);
        blockModelGenerators.createTrivialCube(CRACKED_CUT_END_STONE_BRICKS);
        blockModelGenerators.family(END_STONE_TILES).stairs(END_STONE_TILE_STAIRS).slab(END_STONE_TILE_SLAB).wall(END_STONE_TILE_WALL);
        blockModelGenerators.createTrivialCube(CRACKED_END_STONE_TILES);

        createStandaloneWall(QUARTZ_WALL, TextureMapping.getBlockTexture(Blocks.QUARTZ_BLOCK, "_side"), blockModelGenerators);
        createStandaloneWall(SMOOTH_QUARTZ_WALL, TextureMapping.getBlockTexture(Blocks.QUARTZ_BLOCK, "_bottom"), blockModelGenerators);
        createStandaloneStairs(QUARTZ_BRICK_STAIRS, Blocks.QUARTZ_BRICKS, blockModelGenerators);
        createStandaloneSlab(QUARTZ_BRICK_SLAB, Blocks.QUARTZ_BRICKS, blockModelGenerators);
        createStandaloneWall(QUARTZ_BRICK_WALL, Blocks.QUARTZ_BRICKS, blockModelGenerators);
        blockModelGenerators.family(CUT_QUARTZ_BRICKS).stairs(CUT_QUARTZ_BRICK_STAIRS).slab(CUT_QUARTZ_BRICK_SLAB);
        blockModelGenerators.family(QUARTZ_TILES).stairs(QUARTZ_TILE_STAIRS).slab(QUARTZ_TILE_SLAB).wall(QUARTZ_TILE_WALL);

        blockModelGenerators.family(POLISHED_AMETHYST).stairs(POLISHED_AMETHYST_STAIRS).wall(POLISHED_AMETHYST_WALL);
        blockModelGenerators.createDoubleSlab(POLISHED_AMETHYST, POLISHED_AMETHYST_SLAB);
        blockModelGenerators.family(AMETHYST_BRICKS).stairs(AMETHYST_BRICK_STAIRS).slab(AMETHYST_BRICK_SLAB).wall(AMETHYST_BRICK_WALL);
        blockModelGenerators.family(CUT_AMETHYST_BRICKS).stairs(CUT_AMETHYST_BRICK_STAIRS).slab(CUT_AMETHYST_BRICK_SLAB);

        createStandaloneStairs(NETHERITE_STAIRS, Blocks.NETHERITE_BLOCK, blockModelGenerators);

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
