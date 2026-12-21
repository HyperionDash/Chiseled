package net.hyper.chiseled.datagen.tag;

import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricTagsProvider;
import net.minecraft.core.HolderLookup;
import org.jspecify.annotations.NonNull;

import java.util.concurrent.CompletableFuture;

public class ChiseledBlockTagGen extends FabricTagsProvider.BlockTagsProvider {
    public ChiseledBlockTagGen(FabricPackOutput output, CompletableFuture<HolderLookup.Provider> registryLookupFuture) {
        super(output, registryLookupFuture);
    }

    @Override
    protected void addTags(HolderLookup.@NonNull Provider registries) {
        /*builder(BlockTags.MINEABLE_WITH_PICKAXE)
                .add(ChiseledBlockItemIds.STONE_WALL)
                .add(ChiseledBlockItemIds.POLISHED_STONE)
                .add(ChiseledBlockItemIds.POLISHED_STONE_STAIRS)
                .add(ChiseledBlockItemIds.POLISHED_STONE_SLAB)
                .add(ChiseledBlockItemIds.POLISHED_STONE_WALL)
                .add(ChiseledBlockItemIds.CUT_STONE_BRICKS)
                .add(ChiseledBlockItemIds.CRACKED_CUT_STONE_BRICKS)
                .add(ChiseledBlockItemIds.CUT_STONE_BRICK_STAIRS)
                .add(ChiseledBlockItemIds.CUT_STONE_BRICK_SLAB)
                .add(ChiseledBlockItemIds.MOSSY_CUT_STONE_BRICKS)
                .add(ChiseledBlockItemIds.MOSSY_CUT_STONE_BRICK_STAIRS)
                .add(ChiseledBlockItemIds.MOSSY_CUT_STONE_BRICK_SLAB)
                .add(ChiseledBlockItemIds.STONE_TILES)
                .add(ChiseledBlockItemIds.CRACKED_STONE_TILES)
                .add(ChiseledBlockItemIds.STONE_TILE_STAIRS)
                .add(ChiseledBlockItemIds.STONE_TILE_SLAB)
                .add(ChiseledBlockItemIds.STONE_TILE_WALL)
                .add(ChiseledBlockItemIds.MOSSY_STONE_TILES)
                .add(ChiseledBlockItemIds.MOSSY_STONE_TILE_STAIRS)
                .add(ChiseledBlockItemIds.MOSSY_STONE_TILE_SLAB)
                .add(ChiseledBlockItemIds.MOSSY_STONE_TILE_WALL)

                .add(ChiseledBlockItemIds.POLISHED_GRANITE_WALL)
                .add(ChiseledBlockItemIds.POLISHED_GRANITE_BRICKS)
                .add(ChiseledBlockItemIds.POLISHED_GRANITE_BRICK_STAIRS)
                .add(ChiseledBlockItemIds.POLISHED_GRANITE_BRICK_SLAB)
                .add(ChiseledBlockItemIds.POLISHED_GRANITE_BRICK_WALL)
                .add(ChiseledBlockItemIds.CUT_POLISHED_GRANITE_BRICKS)
                .add(ChiseledBlockItemIds.CUT_POLISHED_GRANITE_BRICK_STAIRS)
                .add(ChiseledBlockItemIds.CUT_POLISHED_GRANITE_BRICK_SLAB)
                .add(ChiseledBlockItemIds.POLISHED_GRANITE_TILES)
                .add(ChiseledBlockItemIds.POLISHED_GRANITE_TILE_STAIRS)
                .add(ChiseledBlockItemIds.POLISHED_GRANITE_TILE_SLAB)
                .add(ChiseledBlockItemIds.POLISHED_GRANITE_TILE_WALL)

                .add(ChiseledBlockItemIds.POLISHED_DIORITE_WALL)
                .add(ChiseledBlockItemIds.POLISHED_DIORITE_BRICKS)
                .add(ChiseledBlockItemIds.POLISHED_DIORITE_BRICK_STAIRS)
                .add(ChiseledBlockItemIds.POLISHED_DIORITE_BRICK_SLAB)
                .add(ChiseledBlockItemIds.POLISHED_DIORITE_BRICK_WALL)
                .add(ChiseledBlockItemIds.CUT_POLISHED_DIORITE_BRICKS)
                .add(ChiseledBlockItemIds.CUT_POLISHED_DIORITE_BRICK_STAIRS)
                .add(ChiseledBlockItemIds.CUT_POLISHED_DIORITE_BRICK_SLAB)
                .add(ChiseledBlockItemIds.POLISHED_DIORITE_TILES)
                .add(ChiseledBlockItemIds.POLISHED_DIORITE_TILE_STAIRS)
                .add(ChiseledBlockItemIds.POLISHED_DIORITE_TILE_SLAB)
                .add(ChiseledBlockItemIds.POLISHED_DIORITE_TILE_WALL)

                .add(ChiseledBlockItemIds.POLISHED_ANDESITE_WALL)
                .add(ChiseledBlockItemIds.POLISHED_ANDESITE_BRICKS)
                .add(ChiseledBlockItemIds.POLISHED_ANDESITE_BRICK_STAIRS)
                .add(ChiseledBlockItemIds.POLISHED_ANDESITE_BRICK_SLAB)
                .add(ChiseledBlockItemIds.POLISHED_ANDESITE_BRICK_WALL)
                .add(ChiseledBlockItemIds.CUT_POLISHED_ANDESITE_BRICKS)
                .add(ChiseledBlockItemIds.CUT_POLISHED_ANDESITE_BRICK_STAIRS)
                .add(ChiseledBlockItemIds.CUT_POLISHED_ANDESITE_BRICK_SLAB)
                .add(ChiseledBlockItemIds.POLISHED_ANDESITE_TILES)
                .add(ChiseledBlockItemIds.POLISHED_ANDESITE_TILE_STAIRS)
                .add(ChiseledBlockItemIds.POLISHED_ANDESITE_TILE_SLAB)
                .add(ChiseledBlockItemIds.POLISHED_ANDESITE_TILE_WALL)

                .add(ChiseledBlockItemIds.CUT_DEEPSLATE_BRICKS)
                .add(ChiseledBlockItemIds.CRACKED_CUT_DEEPSLATE_BRICKS)
                .add(ChiseledBlockItemIds.CUT_DEEPSLATE_BRICK_STAIRS)
                .add(ChiseledBlockItemIds.CUT_DEEPSLATE_BRICK_SLAB)

                .add(ChiseledBlockItemIds.CUT_TUFF_BRICKS)
                .add(ChiseledBlockItemIds.CUT_TUFF_BRICK_STAIRS)
                .add(ChiseledBlockItemIds.CUT_TUFF_BRICK_SLAB)

                .add(ChiseledBlockItemIds.CRACKED_BRICKS)
                .add(ChiseledBlockItemIds.WEATHERED_BRICKS)
                .add(ChiseledBlockItemIds.WEATHERED_BRICK_STAIRS)
                .add(ChiseledBlockItemIds.WEATHERED_BRICK_SLAB)
                .add(ChiseledBlockItemIds.WEATHERED_BRICK_WALL)
                .add(ChiseledBlockItemIds.MOSSY_BRICKS)
                .add(ChiseledBlockItemIds.MOSSY_BRICK_STAIRS)
                .add(ChiseledBlockItemIds.MOSSY_BRICK_SLAB)
                .add(ChiseledBlockItemIds.MOSSY_BRICK_WALL)

                .add(ChiseledBlockItemIds.PACKED_MUD_STAIRS)
                .add(ChiseledBlockItemIds.PACKED_MUD_SLAB)
                .add(ChiseledBlockItemIds.PACKED_MUD_WALL)
                .add(ChiseledBlockItemIds.CUT_MUD_BRICKS)
                .add(ChiseledBlockItemIds.CUT_MUD_BRICK_STAIRS)
                .add(ChiseledBlockItemIds.CUT_MUD_BRICK_SLAB)
                .add(ChiseledBlockItemIds.MUD_TILES)
                .add(ChiseledBlockItemIds.MUD_TILE_STAIRS)
                .add(ChiseledBlockItemIds.MUD_TILE_SLAB)
                .add(ChiseledBlockItemIds.MUD_TILE_WALL);

        builder(BlockTags.STAIRS)
                .add(ChiseledBlockItemIds.POLISHED_STONE_STAIRS)
                .add(ChiseledBlockItemIds.CUT_STONE_BRICK_STAIRS)
                .add(ChiseledBlockItemIds.MOSSY_CUT_STONE_BRICK_STAIRS)
                .add(ChiseledBlockItemIds.STONE_TILE_STAIRS)
                .add(ChiseledBlockItemIds.POLISHED_GRANITE_BRICK_STAIRS)
                .add(ChiseledBlockItemIds.CUT_POLISHED_GRANITE_BRICK_STAIRS)
                .add(ChiseledBlockItemIds.POLISHED_GRANITE_TILE_STAIRS)
                .add(ChiseledBlockItemIds.POLISHED_DIORITE_BRICK_STAIRS)
                .add(ChiseledBlockItemIds.CUT_POLISHED_DIORITE_BRICK_STAIRS)
                .add(ChiseledBlockItemIds.POLISHED_DIORITE_TILE_STAIRS)
                .add(ChiseledBlockItemIds.POLISHED_ANDESITE_BRICK_STAIRS)
                .add(ChiseledBlockItemIds.CUT_POLISHED_ANDESITE_BRICK_STAIRS)
                .add(ChiseledBlockItemIds.POLISHED_ANDESITE_TILE_STAIRS)
                .add(ChiseledBlockItemIds.MOSSY_STONE_TILE_STAIRS)
                .add(ChiseledBlockItemIds.TERRACOTTA_BRICK_STAIRS)
                .add(ChiseledBlockItemIds.TERRACOTTA_STAIRS)
                .add(ChiseledBlockItemIds.CUT_DEEPSLATE_BRICK_STAIRS)
                .add(ChiseledBlockItemIds.CUT_TUFF_BRICK_STAIRS)
                .add(ChiseledBlockItemIds.WEATHERED_BRICK_STAIRS)
                .add(ChiseledBlockItemIds.MOSSY_BRICK_STAIRS);
        builder(BlockTags.SLABS)
                .add(ChiseledBlockItemIds.POLISHED_STONE_SLAB)
                .add(ChiseledBlockItemIds.CUT_STONE_BRICK_SLAB)
                .add(ChiseledBlockItemIds.MOSSY_CUT_STONE_BRICK_SLAB)
                .add(ChiseledBlockItemIds.STONE_TILE_SLAB)
                .add(ChiseledBlockItemIds.POLISHED_GRANITE_BRICK_SLAB)
                .add(ChiseledBlockItemIds.CUT_POLISHED_GRANITE_BRICK_SLAB)
                .add(ChiseledBlockItemIds.POLISHED_GRANITE_TILE_SLAB)
                .add(ChiseledBlockItemIds.POLISHED_DIORITE_BRICK_SLAB)
                .add(ChiseledBlockItemIds.CUT_POLISHED_DIORITE_BRICK_SLAB)
                .add(ChiseledBlockItemIds.POLISHED_DIORITE_TILE_SLAB)
                .add(ChiseledBlockItemIds.POLISHED_ANDESITE_BRICK_SLAB)
                .add(ChiseledBlockItemIds.CUT_POLISHED_ANDESITE_BRICK_SLAB)
                .add(ChiseledBlockItemIds.POLISHED_ANDESITE_TILE_SLAB)
                .add(ChiseledBlockItemIds.MOSSY_STONE_TILE_SLAB)
                .add(ChiseledBlockItemIds.TERRACOTTA_BRICK_SLAB)
                .add(ChiseledBlockItemIds.TERRACOTTA_SLAB)
                .add(ChiseledBlockItemIds.CUT_DEEPSLATE_BRICK_SLAB)
                .add(ChiseledBlockItemIds.CUT_TUFF_BRICK_SLAB)
                .add(ChiseledBlockItemIds.WEATHERED_BRICK_SLAB)
                .add(ChiseledBlockItemIds.MOSSY_BRICK_SLAB);
        builder(BlockTags.WALLS)
                .add(ChiseledBlockItemIds.STONE_WALL)
                .add(ChiseledBlockItemIds.POLISHED_STONE_WALL)
                .add(ChiseledBlockItemIds.STONE_TILE_WALL)
                .add(ChiseledBlockItemIds.POLISHED_GRANITE_WALL)
                .add(ChiseledBlockItemIds.POLISHED_GRANITE_BRICK_WALL)
                .add(ChiseledBlockItemIds.POLISHED_GRANITE_TILE_WALL)
                .add(ChiseledBlockItemIds.POLISHED_DIORITE_WALL)
                .add(ChiseledBlockItemIds.POLISHED_DIORITE_BRICK_WALL)
                .add(ChiseledBlockItemIds.POLISHED_DIORITE_TILE_WALL)
                .add(ChiseledBlockItemIds.POLISHED_ANDESITE_WALL)
                .add(ChiseledBlockItemIds.POLISHED_ANDESITE_BRICK_WALL)
                .add(ChiseledBlockItemIds.POLISHED_ANDESITE_TILE_WALL)
                .add(ChiseledBlockItemIds.MOSSY_STONE_TILE_WALL)
                .add(ChiseledBlockItemIds.TERRACOTTA_BRICK_WALL)
                .add(ChiseledBlockItemIds.TERRACOTTA_WALL)
                .add(ChiseledBlockItemIds.WEATHERED_BRICK_WALL)
                .add(ChiseledBlockItemIds.MOSSY_BRICK_WALL);

        builder(BlockTags.STONE_BRICKS)
                .add(ChiseledBlockItemIds.POLISHED_STONE)
                .add(ChiseledBlockItemIds.CUT_STONE_BRICKS)
                .add(ChiseledBlockItemIds.CRACKED_CUT_STONE_BRICKS)
                .add(ChiseledBlockItemIds.MOSSY_CUT_STONE_BRICKS)
                .add(ChiseledBlockItemIds.STONE_TILES)
                .add(ChiseledBlockItemIds.CRACKED_STONE_TILES)
                .add(ChiseledBlockItemIds.MOSSY_STONE_TILES);

        builder(BlockTags.BLOCKS_MOTION_NO_LEAVES)
                .add(ChiseledBlockItemIds.POLISHED_GRANITE_BRICKS)
                .add(ChiseledBlockItemIds.CUT_POLISHED_GRANITE_BRICKS)
                .add(ChiseledBlockItemIds.POLISHED_GRANITE_TILES)
                .add(ChiseledBlockItemIds.POLISHED_DIORITE_BRICKS)
                .add(ChiseledBlockItemIds.CUT_POLISHED_DIORITE_BRICKS)
                .add(ChiseledBlockItemIds.POLISHED_DIORITE_TILES)
                .add(ChiseledBlockItemIds.POLISHED_ANDESITE_BRICKS)
                .add(ChiseledBlockItemIds.CUT_POLISHED_ANDESITE_BRICKS)
                .add(ChiseledBlockItemIds.POLISHED_ANDESITE_TILES)
                .add(ChiseledBlockItemIds.TERRACOTTA_BRICKS)
                .add(ChiseledBlockItemIds.CUT_DEEPSLATE_BRICKS)
                .add(ChiseledBlockItemIds.CRACKED_CUT_DEEPSLATE_BRICKS)
                .add(ChiseledBlockItemIds.CUT_TUFF_BRICKS)
                .add(ChiseledBlockItemIds.CRACKED_BRICKS)
                .add(ChiseledBlockItemIds.WEATHERED_BRICKS)
                .add(ChiseledBlockItemIds.MOSSY_BRICKS);

        for (DyeColor dyeColor : DyeColor.values()) {
            builder(BlockTags.MINEABLE_WITH_PICKAXE)
                    .add(ChiseledBlockItemIds.DYED_TERRACOTTA_BRICKS.pick(dyeColor))
                    .add(ChiseledBlockItemIds.DYED_TERRACOTTA_BRICK_STAIRS.pick(dyeColor))
                    .add(ChiseledBlockItemIds.DYED_TERRACOTTA_BRICK_SLAB.pick(dyeColor))
                    .add(ChiseledBlockItemIds.DYED_TERRACOTTA_BRICK_WALL.pick(dyeColor))
                    .add(ChiseledBlockItemIds.DYED_TERRACOTTA_STAIRS.pick(dyeColor))
                    .add(ChiseledBlockItemIds.DYED_TERRACOTTA_SLAB.pick(dyeColor))
                    .add(ChiseledBlockItemIds.DYED_TERRACOTTA_WALL.pick(dyeColor))
                    .add(ChiseledBlockItemIds.CONCRETE_WALL.pick(dyeColor));

            builder(BlockTags.STAIRS)
                    .add(ChiseledBlockItemIds.DYED_TERRACOTTA_BRICK_STAIRS.pick(dyeColor))
                    .add(ChiseledBlockItemIds.DYED_TERRACOTTA_STAIRS.pick(dyeColor));
            builder(BlockTags.SLABS)
                    .add(ChiseledBlockItemIds.DYED_TERRACOTTA_BRICK_SLAB.pick(dyeColor))
                    .add(ChiseledBlockItemIds.DYED_TERRACOTTA_SLAB.pick(dyeColor));
            builder(BlockTags.WALLS)
                    .add(ChiseledBlockItemIds.DYED_TERRACOTTA_BRICK_WALL.pick(dyeColor))
                    .add(ChiseledBlockItemIds.DYED_TERRACOTTA_WALL.pick(dyeColor))
                    .add(ChiseledBlockItemIds.CONCRETE_WALL.pick(dyeColor));

            builder(BlockTags.BLOCKS_MOTION_NO_LEAVES)
                    .add(ChiseledBlockItemIds.DYED_TERRACOTTA_BRICKS.pick(dyeColor));
        }*/
    }
}
