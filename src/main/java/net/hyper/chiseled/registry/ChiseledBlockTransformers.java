package net.hyper.chiseled.registry;

import net.fabricmc.fabric.api.item.v1.BlockTransformerEvents;
import net.hyper.chiseled.Chiseled;
import net.hyper.chiseled.ChiseledConfig;
import net.minecraft.core.Holder;
import net.minecraft.core.component.BlockTransformer;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.sounds.BlockSoundCollection;
import net.minecraft.world.level.levelgen.blockpredicates.BlockPredicate;

import java.util.Optional;

public interface ChiseledBlockTransformers {
    ResourceKey<BlockTransformer> CRACKING = ResourceKey.create(Registries.BLOCK_TRANSFORMER, Chiseled.id("cracking"));

    static void addCrackingTransformer(Block block, Block crackedBlock, BlockSoundCollection<Optional<Holder<SoundEvent>>> soundCollection) {
        addCrackingTransformer(block, crackedBlock, soundCollection, ChiseledConfig.crackableBricks);
    }
    static void addCrackingTransformer(Block block, Block crackedBlock, BlockSoundCollection<Optional<Holder<SoundEvent>>> soundCollection, boolean configOption) {
        if (ChiseledConfig.crackableBlocks && configOption) {
            BlockTransformerEvents.MODIFY.register((key, transforms, _, _) -> {
                if (key == CRACKING) {
                    transforms.add(BlockTransformer.BlockTransformData.builder(BlockPredicate.matchesBlocks(block), crackedBlock).sound(soundCollection.breakSound().get()).build());
                }
            });
        }
    }

    static void init() {
        addCrackingTransformer(Blocks.STONE_BRICKS, Blocks.CRACKED_STONE_BRICKS, SoundEvents.STONE);
        addCrackingTransformer(Blocks.INFESTED_STONE_BRICKS, Blocks.INFESTED_CRACKED_STONE_BRICKS, SoundEvents.STONE);
        addCrackingTransformer(ChiseledBlocks.CUT_STONE_BRICKS, ChiseledBlocks.CRACKED_CUT_STONE_BRICKS, SoundEvents.STONE);
        addCrackingTransformer(ChiseledBlocks.STONE_TILES, ChiseledBlocks.CRACKED_STONE_TILES, SoundEvents.STONE);
        addCrackingTransformer(Blocks.DEEPSLATE_BRICKS, Blocks.CRACKED_DEEPSLATE_BRICKS, SoundEvents.DEEPSLATE_BRICKS);
        addCrackingTransformer(ChiseledBlocks.CUT_DEEPSLATE_BRICKS, ChiseledBlocks.CRACKED_CUT_DEEPSLATE_BRICKS, SoundEvents.DEEPSLATE_BRICKS);
        addCrackingTransformer(Blocks.DEEPSLATE_TILES, Blocks.CRACKED_DEEPSLATE_TILES, SoundEvents.DEEPSLATE_BRICKS);
        addCrackingTransformer(Blocks.BRICKS, ChiseledBlocks.CRACKED_BRICKS, SoundEvents.STONE);
        addCrackingTransformer(Blocks.NETHER_BRICKS, Blocks.CRACKED_NETHER_BRICKS, SoundEvents.NETHER_BRICKS);
        addCrackingTransformer(Blocks.RED_NETHER_BRICKS, ChiseledBlocks.CRACKED_RED_NETHER_BRICKS, SoundEvents.NETHER_BRICKS);
        addCrackingTransformer(Blocks.POLISHED_BLACKSTONE_BRICKS, Blocks.CRACKED_POLISHED_BLACKSTONE_BRICKS, SoundEvents.STONE);
        addCrackingTransformer(ChiseledBlocks.CUT_POLISHED_BLACKSTONE_BRICKS, ChiseledBlocks.CRACKED_CUT_POLISHED_BLACKSTONE_BRICKS, SoundEvents.STONE);
        addCrackingTransformer(ChiseledBlocks.POLISHED_BLACKSTONE_TILES, ChiseledBlocks.CRACKED_POLISHED_BLACKSTONE_TILES, SoundEvents.STONE);
        addCrackingTransformer(Blocks.END_STONE_BRICKS, ChiseledBlocks.CRACKED_END_STONE_BRICKS, SoundEvents.STONE);
        addCrackingTransformer(ChiseledBlocks.CUT_END_STONE_BRICKS, ChiseledBlocks.CRACKED_CUT_END_STONE_BRICKS, SoundEvents.STONE);
        addCrackingTransformer(ChiseledBlocks.END_STONE_TILES, ChiseledBlocks.CRACKED_END_STONE_TILES, SoundEvents.STONE);
        addCrackingTransformer(Blocks.AMETHYST_BLOCK, Blocks.BUDDING_AMETHYST, SoundEvents.AMETHYST_BLOCK, ChiseledConfig.crackableAmethyst);
        addCrackingTransformer(Blocks.ICE, Blocks.BRITTLE_ICE, SoundEvents.ICE, ChiseledConfig.crackableIce);
    }
}
