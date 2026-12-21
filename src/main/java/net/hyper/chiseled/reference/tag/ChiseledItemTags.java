package net.hyper.chiseled.reference.tag;

import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;

import static net.hyper.silliestlib.utils.SilliestLibTagUtils.createItemTag;

public interface ChiseledItemTags {
    TagKey<Item> TERRACOTTA_STAIRS = createItemTag("terracotta_stairs");
    TagKey<Item> TERRACOTTA_SLABS = createItemTag("terracotta_slabs");
    TagKey<Item> TERRACOTTA_WALLS = createItemTag("terracotta_walls");
}
