package net.hyper.chiseled.reference.tag;

import net.minecraft.tags.TagKey;
import net.minecraft.world.level.block.Block;

import static net.hyper.silliestlib.utils.SilliestLibTagUtils.createBlockTag;

public interface ChiseledBlockTags {
    TagKey<Block> BARS = createBlockTag("bars");
    TagKey<Block> FENCES = createBlockTag("fences");
    TagKey<Block> WALLS = createBlockTag("walls");
    TagKey<Block> CHAINS = createBlockTag("chains");
    TagKey<Block> RODS = createBlockTag("rods");

    TagKey<Block> TERRACOTTA_STAIRS = createBlockTag("terracotta_stairs");
    TagKey<Block> TERRACOTTA_SLABS = createBlockTag("terracotta_slabs");
    TagKey<Block> TERRACOTTA_WALLS = createBlockTag("terracotta_walls");
}
