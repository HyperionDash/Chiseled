package net.hyper.chiseled.registry;

import net.fabricmc.fabric.api.creativetab.v1.CreativeModeTabEvents;
import net.fabricmc.fabric.api.creativetab.v1.FabricCreativeModeTab;
import net.fabricmc.fabric.api.creativetab.v1.FabricCreativeModeTabOutput;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.*;
import net.minecraft.world.level.ItemLike;
import net.minecraft.world.level.block.ColorCollection;

import java.util.Collection;
import java.util.List;

import static net.hyper.silliestlib.utils.SilliestLibRegUtils.createCreativeModeTabKey;
import static net.hyper.silliestlib.utils.SilliestLibRegUtils.regCreativeModeTab;

public interface ChiseledCreativeModeTabs {
    ResourceKey<CreativeModeTab> CHISELED_KEY = createCreativeModeTabKey("chiseled");
    CreativeModeTab CHISELED = regCreativeModeTab(CHISELED_KEY, FabricCreativeModeTab.builder()
            .icon(() -> new ItemStack(ChiseledItems.POLISHED_STONE)).title(Component.translatable("itemGroup.chiseled.chiseled"))
            .displayItems((parameters, output) -> {
                output.accept(ChiseledItems.STONE_WALL);
                output.accept(ChiseledItems.POLISHED_STONE);
                output.accept(ChiseledItems.POLISHED_STONE_STAIRS);
                output.accept(ChiseledItems.POLISHED_STONE_SLAB);
                output.accept(ChiseledItems.POLISHED_STONE_WALL);
                output.accept(ChiseledItems.CUT_STONE_BRICKS);
                output.accept(ChiseledItems.CRACKED_CUT_STONE_BRICKS);
                output.accept(ChiseledItems.CUT_STONE_BRICK_STAIRS);
                output.accept(ChiseledItems.CUT_STONE_BRICK_SLAB);
                output.accept(ChiseledItems.MOSSY_CUT_STONE_BRICKS);
                output.accept(ChiseledItems.MOSSY_CUT_STONE_BRICK_STAIRS);
                output.accept(ChiseledItems.MOSSY_CUT_STONE_BRICK_SLAB);
                output.accept(ChiseledItems.STONE_TILES);
                output.accept(ChiseledItems.CRACKED_STONE_TILES);
                output.accept(ChiseledItems.STONE_TILE_STAIRS);
                output.accept(ChiseledItems.STONE_TILE_SLAB);
                output.accept(ChiseledItems.STONE_TILE_WALL);
                output.accept(ChiseledItems.MOSSY_STONE_TILES);
                output.accept(ChiseledItems.MOSSY_STONE_TILE_STAIRS);
                output.accept(ChiseledItems.MOSSY_STONE_TILE_SLAB);
                output.accept(ChiseledItems.MOSSY_STONE_TILE_WALL);

                output.accept(ChiseledItems.POLISHED_GRANITE_WALL);
                output.accept(ChiseledItems.POLISHED_GRANITE_BRICKS);
                output.accept(ChiseledItems.POLISHED_GRANITE_BRICK_STAIRS);
                output.accept(ChiseledItems.POLISHED_GRANITE_BRICK_SLAB);
                output.accept(ChiseledItems.POLISHED_GRANITE_BRICK_WALL);
                output.accept(ChiseledItems.CUT_POLISHED_GRANITE_BRICKS);
                output.accept(ChiseledItems.CUT_POLISHED_GRANITE_BRICK_STAIRS);
                output.accept(ChiseledItems.CUT_POLISHED_GRANITE_BRICK_SLAB);
                output.accept(ChiseledItems.POLISHED_GRANITE_TILES);
                output.accept(ChiseledItems.POLISHED_GRANITE_TILE_STAIRS);
                output.accept(ChiseledItems.POLISHED_GRANITE_TILE_SLAB);
                output.accept(ChiseledItems.POLISHED_GRANITE_TILE_WALL);

                output.accept(ChiseledItems.POLISHED_DIORITE_WALL);
                output.accept(ChiseledItems.POLISHED_DIORITE_BRICKS);
                output.accept(ChiseledItems.POLISHED_DIORITE_BRICK_STAIRS);
                output.accept(ChiseledItems.POLISHED_DIORITE_BRICK_SLAB);
                output.accept(ChiseledItems.POLISHED_DIORITE_BRICK_WALL);
                output.accept(ChiseledItems.CUT_POLISHED_DIORITE_BRICKS);
                output.accept(ChiseledItems.CUT_POLISHED_DIORITE_BRICK_STAIRS);
                output.accept(ChiseledItems.CUT_POLISHED_DIORITE_BRICK_SLAB);
                output.accept(ChiseledItems.POLISHED_DIORITE_TILES);
                output.accept(ChiseledItems.POLISHED_DIORITE_TILE_STAIRS);
                output.accept(ChiseledItems.POLISHED_DIORITE_TILE_SLAB);
                output.accept(ChiseledItems.POLISHED_DIORITE_TILE_WALL);

                output.accept(ChiseledItems.POLISHED_ANDESITE_WALL);
                output.accept(ChiseledItems.POLISHED_ANDESITE_BRICKS);
                output.accept(ChiseledItems.POLISHED_ANDESITE_BRICK_STAIRS);
                output.accept(ChiseledItems.POLISHED_ANDESITE_BRICK_SLAB);
                output.accept(ChiseledItems.POLISHED_ANDESITE_BRICK_WALL);
                output.accept(ChiseledItems.CUT_POLISHED_ANDESITE_BRICKS);
                output.accept(ChiseledItems.CUT_POLISHED_ANDESITE_BRICK_STAIRS);
                output.accept(ChiseledItems.CUT_POLISHED_ANDESITE_BRICK_SLAB);
                output.accept(ChiseledItems.POLISHED_ANDESITE_TILES);
                output.accept(ChiseledItems.POLISHED_ANDESITE_TILE_STAIRS);
                output.accept(ChiseledItems.POLISHED_ANDESITE_TILE_SLAB);
                output.accept(ChiseledItems.POLISHED_ANDESITE_TILE_WALL);

                output.accept(ChiseledItems.CUT_DEEPSLATE_BRICKS);
                output.accept(ChiseledItems.CRACKED_CUT_DEEPSLATE_BRICKS);
                output.accept(ChiseledItems.CUT_DEEPSLATE_BRICK_STAIRS);
                output.accept(ChiseledItems.CUT_DEEPSLATE_BRICK_SLAB);
                
                output.accept(ChiseledItems.CUT_TUFF_BRICKS);
                output.accept(ChiseledItems.CUT_TUFF_BRICK_STAIRS);
                output.accept(ChiseledItems.CUT_TUFF_BRICK_SLAB);

                output.accept(ChiseledItems.CRACKED_BRICKS);
                output.accept(ChiseledItems.WEATHERED_BRICKS);
                output.accept(ChiseledItems.WEATHERED_BRICK_STAIRS);
                output.accept(ChiseledItems.WEATHERED_BRICK_SLAB);
                output.accept(ChiseledItems.WEATHERED_BRICK_WALL);
                output.accept(ChiseledItems.MOSSY_BRICKS);
                output.accept(ChiseledItems.MOSSY_BRICK_STAIRS);
                output.accept(ChiseledItems.MOSSY_BRICK_SLAB);
                output.accept(ChiseledItems.MOSSY_BRICK_WALL);

                output.accept(ChiseledItems.PACKED_MUD_STAIRS);
                output.accept(ChiseledItems.PACKED_MUD_SLAB);
                output.accept(ChiseledItems.PACKED_MUD_WALL);
                output.accept(ChiseledItems.CUT_MUD_BRICKS);
                output.accept(ChiseledItems.CUT_MUD_BRICK_STAIRS);
                output.accept(ChiseledItems.CUT_MUD_BRICK_SLAB);
                output.accept(ChiseledItems.MUD_TILES);
                output.accept(ChiseledItems.MUD_TILE_STAIRS);
                output.accept(ChiseledItems.MUD_TILE_SLAB);
                output.accept(ChiseledItems.MUD_TILE_WALL);

                output.accept(ChiseledItems.TERRACOTTA_STAIRS);
                acceptColoredItems(output, ChiseledItems.DYED_TERRACOTTA_STAIRS);
                output.accept(ChiseledItems.TERRACOTTA_SLAB);
                acceptColoredItems(output, ChiseledItems.DYED_TERRACOTTA_SLAB);
                output.accept(ChiseledItems.TERRACOTTA_WALL);
                acceptColoredItems(output, ChiseledItems.DYED_TERRACOTTA_WALL);
                output.accept(ChiseledItems.TERRACOTTA_BRICKS);
                acceptColoredItems(output, ChiseledItems.DYED_TERRACOTTA_BRICKS);
                output.accept(ChiseledItems.TERRACOTTA_BRICK_STAIRS);
                acceptColoredItems(output, ChiseledItems.DYED_TERRACOTTA_BRICK_STAIRS);
                output.accept(ChiseledItems.TERRACOTTA_BRICK_SLAB);
                acceptColoredItems(output, ChiseledItems.DYED_TERRACOTTA_BRICK_SLAB);
                output.accept(ChiseledItems.TERRACOTTA_BRICK_WALL);
                acceptColoredItems(output, ChiseledItems.DYED_TERRACOTTA_BRICK_WALL);
                acceptColoredItems(output, ChiseledItems.CONCRETE_WALL);
            }).build());

    private static void acceptColoredItems(CreativeModeTab.Output output, ColorCollection<Item> items) {
        List<DyeColor> ORDERED_DYE_COLOR = List.of(DyeColor.WHITE, DyeColor.LIGHT_GRAY, DyeColor.GRAY, DyeColor.BLACK, DyeColor.BROWN, DyeColor.RED, DyeColor.ORANGE, DyeColor.YELLOW, DyeColor.LIME, DyeColor.GREEN, DyeColor.CYAN, DyeColor.LIGHT_BLUE, DyeColor.BLUE, DyeColor.PURPLE, DyeColor.MAGENTA, DyeColor.PINK);
        ORDERED_DYE_COLOR.forEach((color) -> output.accept(items.pick(color)));
    }
    private static void acceptColoredItems(FabricCreativeModeTabOutput output, ItemLike insertAfter, ColorCollection<Item> item) {
        Collection<ItemStack> COLORED_ITEMS = List.of(item.white().getDefaultInstance(), item.lightGray().getDefaultInstance(), item.gray().getDefaultInstance(), item.black().getDefaultInstance(), item.brown().getDefaultInstance(), item.red().getDefaultInstance(), item.orange().getDefaultInstance(), item.yellow().getDefaultInstance(), item.lime().getDefaultInstance(), item.green().getDefaultInstance(), item.cyan().getDefaultInstance(), item.lightBlue().getDefaultInstance(), item.blue().getDefaultInstance(), item.purple().getDefaultInstance(), item.magenta().getDefaultInstance(), item.pink().getDefaultInstance());
        output.insertAfter(insertAfter, COLORED_ITEMS);
    }
    static void init() {
        CreativeModeTabEvents.modifyOutputEvent(CreativeModeTabs.BUILDING_BLOCKS).register(output -> {
            output.insertAfter(Items.STONE_SLAB, ChiseledItems.STONE_WALL);
            output.insertAfter(Items.SMOOTH_STONE_SLAB,
                    ChiseledItems.POLISHED_STONE,
                    ChiseledItems.POLISHED_STONE_STAIRS,
                    ChiseledItems.POLISHED_STONE_SLAB,
                    ChiseledItems.POLISHED_STONE_WALL);
            output.insertAfter(Items.MOSSY_STONE_BRICK_WALL,
                    ChiseledItems.CUT_STONE_BRICKS,
                    ChiseledItems.CRACKED_CUT_STONE_BRICKS,
                    ChiseledItems.CUT_STONE_BRICK_STAIRS,
                    ChiseledItems.CUT_STONE_BRICK_SLAB,
                    ChiseledItems.MOSSY_CUT_STONE_BRICKS,
                    ChiseledItems.MOSSY_CUT_STONE_BRICK_STAIRS,
                    ChiseledItems.MOSSY_CUT_STONE_BRICK_SLAB,
                    ChiseledItems.STONE_TILES,
                    ChiseledItems.CRACKED_STONE_TILES,
                    ChiseledItems.STONE_TILE_STAIRS,
                    ChiseledItems.STONE_TILE_SLAB,
                    ChiseledItems.STONE_TILE_WALL,
                    ChiseledItems.MOSSY_STONE_TILES,
                    ChiseledItems.MOSSY_STONE_TILE_STAIRS,
                    ChiseledItems.MOSSY_STONE_TILE_SLAB,
                    ChiseledItems.MOSSY_STONE_TILE_WALL);

            output.insertAfter(Items.POLISHED_GRANITE_SLAB,
                    ChiseledItems.POLISHED_GRANITE_WALL,
                    ChiseledItems.POLISHED_GRANITE_BRICKS,
                    ChiseledItems.POLISHED_GRANITE_BRICK_STAIRS,
                    ChiseledItems.POLISHED_GRANITE_BRICK_SLAB,
                    ChiseledItems.POLISHED_GRANITE_BRICK_WALL,
                    ChiseledItems.CUT_POLISHED_GRANITE_BRICKS,
                    ChiseledItems.CUT_POLISHED_GRANITE_BRICK_STAIRS,
                    ChiseledItems.CUT_POLISHED_GRANITE_BRICK_SLAB,
                    ChiseledItems.POLISHED_GRANITE_TILES,
                    ChiseledItems.POLISHED_GRANITE_TILE_STAIRS,
                    ChiseledItems.POLISHED_GRANITE_TILE_SLAB,
                    ChiseledItems.POLISHED_GRANITE_TILE_WALL);

            output.insertAfter(Items.POLISHED_DIORITE_SLAB,
                    ChiseledItems.POLISHED_DIORITE_WALL,
                    ChiseledItems.POLISHED_DIORITE_BRICKS,
                    ChiseledItems.POLISHED_DIORITE_BRICK_STAIRS,
                    ChiseledItems.POLISHED_DIORITE_BRICK_SLAB,
                    ChiseledItems.POLISHED_DIORITE_BRICK_WALL,
                    ChiseledItems.CUT_POLISHED_DIORITE_BRICKS,
                    ChiseledItems.CUT_POLISHED_DIORITE_BRICK_STAIRS,
                    ChiseledItems.CUT_POLISHED_DIORITE_BRICK_SLAB,
                    ChiseledItems.POLISHED_DIORITE_TILES,
                    ChiseledItems.POLISHED_DIORITE_TILE_STAIRS,
                    ChiseledItems.POLISHED_DIORITE_TILE_SLAB,
                    ChiseledItems.POLISHED_DIORITE_TILE_WALL);

            output.insertAfter(Items.POLISHED_ANDESITE_SLAB,
                    ChiseledItems.POLISHED_ANDESITE_WALL,
                    ChiseledItems.POLISHED_ANDESITE_BRICKS,
                    ChiseledItems.POLISHED_ANDESITE_BRICK_STAIRS,
                    ChiseledItems.POLISHED_ANDESITE_BRICK_SLAB,
                    ChiseledItems.POLISHED_ANDESITE_BRICK_WALL,
                    ChiseledItems.CUT_POLISHED_ANDESITE_BRICKS,
                    ChiseledItems.CUT_POLISHED_ANDESITE_BRICK_STAIRS,
                    ChiseledItems.CUT_POLISHED_ANDESITE_BRICK_SLAB,
                    ChiseledItems.POLISHED_ANDESITE_TILES,
                    ChiseledItems.POLISHED_ANDESITE_TILE_STAIRS,
                    ChiseledItems.POLISHED_ANDESITE_TILE_SLAB,
                    ChiseledItems.POLISHED_ANDESITE_TILE_WALL);

            output.insertAfter(Items.DEEPSLATE_BRICK_WALL,
                    ChiseledItems.CUT_DEEPSLATE_BRICKS,
                    ChiseledItems.CRACKED_CUT_DEEPSLATE_BRICKS,
                    ChiseledItems.CUT_DEEPSLATE_BRICK_STAIRS,
                    ChiseledItems.CUT_DEEPSLATE_BRICK_SLAB);

            output.insertAfter(Items.CHISELED_TUFF_BRICKS,
                    ChiseledItems.CUT_TUFF_BRICKS,
                    ChiseledItems.CUT_TUFF_BRICK_STAIRS,
                    ChiseledItems.CUT_TUFF_BRICK_SLAB);

            output.insertAfter(Items.BRICKS, ChiseledItems.CRACKED_BRICKS);
            output.insertAfter(Items.BRICK_WALL,
                    ChiseledItems.WEATHERED_BRICKS,
                    ChiseledItems.WEATHERED_BRICK_STAIRS,
                    ChiseledItems.WEATHERED_BRICK_SLAB,
                    ChiseledItems.WEATHERED_BRICK_WALL,
                    ChiseledItems.MOSSY_BRICKS,
                    ChiseledItems.MOSSY_BRICK_STAIRS,
                    ChiseledItems.MOSSY_BRICK_SLAB,
                    ChiseledItems.MOSSY_BRICK_WALL);

            output.insertAfter(Items.PACKED_MUD,
                    ChiseledItems.PACKED_MUD_STAIRS,
                    ChiseledItems.PACKED_MUD_SLAB,
                    ChiseledItems.PACKED_MUD_WALL);
            output.insertAfter(Items.MUD_BRICK_WALL,
                    ChiseledItems.CUT_MUD_BRICKS,
                    ChiseledItems.CUT_MUD_BRICK_STAIRS,
                    ChiseledItems.CUT_MUD_BRICK_SLAB,
                    ChiseledItems.MUD_TILES,
                    ChiseledItems.MUD_TILE_STAIRS,
                    ChiseledItems.MUD_TILE_SLAB,
                    ChiseledItems.MUD_TILE_WALL);
        });
        CreativeModeTabEvents.modifyOutputEvent(CreativeModeTabs.COLORED_BLOCKS).register(output -> {
            output.insertAfter(Items.DYED_TERRACOTTA.pink(), ChiseledItems.TERRACOTTA_STAIRS);
            acceptColoredItems(output, ChiseledItems.TERRACOTTA_STAIRS, ChiseledItems.DYED_TERRACOTTA_STAIRS);
            output.insertAfter(ChiseledItems.DYED_TERRACOTTA_STAIRS.pink(), ChiseledItems.TERRACOTTA_SLAB);
            acceptColoredItems(output, ChiseledItems.TERRACOTTA_SLAB, ChiseledItems.DYED_TERRACOTTA_SLAB);
            output.insertAfter(ChiseledItems.DYED_TERRACOTTA_SLAB.pink(), ChiseledItems.TERRACOTTA_WALL);
            acceptColoredItems(output, ChiseledItems.TERRACOTTA_WALL, ChiseledItems.DYED_TERRACOTTA_WALL);
            output.insertAfter(ChiseledItems.DYED_TERRACOTTA_WALL.pink(), ChiseledItems.TERRACOTTA_BRICKS);
            acceptColoredItems(output, ChiseledItems.TERRACOTTA_BRICKS, ChiseledItems.DYED_TERRACOTTA_BRICKS);
            output.insertAfter(ChiseledItems.DYED_TERRACOTTA_BRICKS.pink(), ChiseledItems.TERRACOTTA_BRICK_STAIRS);
            acceptColoredItems(output, ChiseledItems.TERRACOTTA_BRICK_STAIRS, ChiseledItems.DYED_TERRACOTTA_BRICK_STAIRS);
            output.insertAfter(ChiseledItems.DYED_TERRACOTTA_BRICK_STAIRS.pink(), ChiseledItems.TERRACOTTA_BRICK_SLAB);
            acceptColoredItems(output, ChiseledItems.TERRACOTTA_BRICK_SLAB, ChiseledItems.DYED_TERRACOTTA_BRICK_SLAB);
            output.insertAfter(ChiseledItems.DYED_TERRACOTTA_BRICK_SLAB.pink(), ChiseledItems.TERRACOTTA_BRICK_WALL);
            acceptColoredItems(output, ChiseledItems.TERRACOTTA_BRICK_WALL, ChiseledItems.DYED_TERRACOTTA_BRICK_WALL);
            acceptColoredItems(output, Items.CONCRETE_SLAB.pink(), ChiseledItems.CONCRETE_WALL);
        });
    }
}
