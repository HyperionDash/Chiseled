package net.hyper.chiseled.datagen;

import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricLanguageProvider;
import net.hyper.chiseled.registry.ChiseledBlocks;
import net.hyper.chiseled.registry.ChiseledCreativeModeTabs;
import net.hyper.silliestlib.utils.SilliestLibRegUtils;
import net.minecraft.core.HolderLookup;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.level.block.Block;
import org.jspecify.annotations.NonNull;

import java.util.Arrays;
import java.util.concurrent.CompletableFuture;
import java.util.stream.Collectors;

public class ChiseledLangGen extends FabricLanguageProvider {
    private static TranslationBuilder translationBuilder;
    public ChiseledLangGen(FabricPackOutput packOutput, CompletableFuture<HolderLookup.Provider> registryLookup) {
        super(packOutput, registryLookup);
    }

    @Override
    public void generateTranslations(HolderLookup.@NonNull Provider registryLookup, TranslationBuilder translationBuilder) {
        ChiseledLangGen.translationBuilder = translationBuilder;
        translationBuilder.addCreativeModeTab(ChiseledCreativeModeTabs.CHISELED_KEY, "Chiseled");

        translationBuilder.add("dataPack.chiseled.sandstone_fixes.description", "Fixes sandstone walls and slabs");
        translationBuilder.add("dataPack.chiseled.recipe_fixes.description", "Fixes recipe conflicts between Vanilla and Chiseled");

        translationBuilder.add("advancements.chiseled.obtain_netherite_stairs.title", "The Swaggiest Stairs Ever");
        translationBuilder.add("advancements.chiseled.obtain_netherite_stairs.description", "Obtain Netherite Stairs");

        translationBuilder.add("tag.item.chiseled.terracotta_stairs", "Terracotta Stairs");
        translationBuilder.add("tag.item.chiseled.terracotta_slabs", "Terracotta Slabs");
        translationBuilder.add("tag.item.chiseled.terracotta_walls", "Terracotta Walls");
        translationBuilder.add("tag.block.chiseled.terracotta_stairs", "Terracotta Stairs");
        translationBuilder.add("tag.block.chiseled.terracotta_slabs", "Terracotta Slabs");
        translationBuilder.add("tag.block.chiseled.terracotta_walls", "Terracotta Walls");
        translationBuilder.add("tag.block.chiseled.bars", "Bars");
        translationBuilder.add("tag.block.chiseled.fences", "Fences");
        translationBuilder.add("tag.block.chiseled.walls", "Walls");
        translationBuilder.add("tag.block.chiseled.chains", "Chains");
        translationBuilder.add("tag.block.chiseled.rods", "Rods");

        translationBuilder.add("chiseled.midnightconfig.title", "Chiseled");
        translationBuilder.add("chiseled.midnightconfig.crackableBlocks", "Crackable Blocks");
        translationBuilder.add("chiseled.midnightconfig.crackableBlocks.tooltip", "§cRequires Reload.");
        translationBuilder.add("chiseled.midnightconfig.crackableBricks", "§7→ Crackable Bricks");
        translationBuilder.add("chiseled.midnightconfig.crackableBricks.tooltip", "§cRequires Reload.");
        translationBuilder.add("chiseled.midnightconfig.crackableAmethyst", "§7→ Crackable Amethyst");
        translationBuilder.add("chiseled.midnightconfig.crackableAmethyst.tooltip", "§cRequires Reload.");
        translationBuilder.add("chiseled.midnightconfig.crackableIce", "§7→ Crackable Ice");
        translationBuilder.add("chiseled.midnightconfig.crackableIce.tooltip", "§cRequires Reload.");
        translationBuilder.add("chiseled.midnightconfig.improvedBlockConnections", "Improved Block Connections");
        translationBuilder.add("chiseled.midnightconfig.improvedFenceConnections", "§7→ Improved Fence Connections");
        translationBuilder.add("chiseled.midnightconfig.improvedWallConnections", "§7→ Improved Wall Connections");
        translationBuilder.add("chiseled.midnightconfig.improvedBarConnections", "§7→ Improved Bar Connections");
        translationBuilder.add("chiseled.midnightconfig.improvedChainConnections", "§7→ Improved Chain Connections");
        translationBuilder.add("chiseled.midnightconfig.improvedRodConnections", "§7→ Improved Rod Connections");
        translationBuilder.add("chiseled.midnightconfig.improvedSignConnections", "§7→ Improved Sign Connections");

        addSimpleTranslation(ChiseledBlocks.STONE_WALL);
        addSimpleTranslation(ChiseledBlocks.POLISHED_STONE);
        addSimpleTranslation(ChiseledBlocks.POLISHED_STONE_STAIRS);
        addSimpleTranslation(ChiseledBlocks.POLISHED_STONE_SLAB);
        addSimpleTranslation(ChiseledBlocks.POLISHED_STONE_WALL);
        addSimpleTranslation(ChiseledBlocks.CUT_STONE_BRICKS);
        addSimpleTranslation(ChiseledBlocks.CRACKED_CUT_STONE_BRICKS);
        addSimpleTranslation(ChiseledBlocks.CUT_STONE_BRICK_STAIRS);
        addSimpleTranslation(ChiseledBlocks.CUT_STONE_BRICK_SLAB);
        addSimpleTranslation(ChiseledBlocks.MOSSY_CUT_STONE_BRICKS);
        addSimpleTranslation(ChiseledBlocks.MOSSY_CUT_STONE_BRICK_STAIRS);
        addSimpleTranslation(ChiseledBlocks.MOSSY_CUT_STONE_BRICK_SLAB);
        addSimpleTranslation(ChiseledBlocks.STONE_TILES);
        addSimpleTranslation(ChiseledBlocks.CRACKED_STONE_TILES);
        addSimpleTranslation(ChiseledBlocks.STONE_TILE_STAIRS);
        addSimpleTranslation(ChiseledBlocks.STONE_TILE_SLAB);
        addSimpleTranslation(ChiseledBlocks.STONE_TILE_WALL);
        addSimpleTranslation(ChiseledBlocks.MOSSY_STONE_TILES);
        addSimpleTranslation(ChiseledBlocks.MOSSY_STONE_TILE_STAIRS);
        addSimpleTranslation(ChiseledBlocks.MOSSY_STONE_TILE_SLAB);
        addSimpleTranslation(ChiseledBlocks.MOSSY_STONE_TILE_WALL);

        addSimpleTranslation(ChiseledBlocks.POLISHED_GRANITE_WALL);
        addSimpleTranslation(ChiseledBlocks.POLISHED_GRANITE_BRICKS);
        addSimpleTranslation(ChiseledBlocks.POLISHED_GRANITE_BRICK_STAIRS);
        addSimpleTranslation(ChiseledBlocks.POLISHED_GRANITE_BRICK_SLAB);
        addSimpleTranslation(ChiseledBlocks.POLISHED_GRANITE_BRICK_WALL);
        addSimpleTranslation(ChiseledBlocks.CUT_POLISHED_GRANITE_BRICKS);
        addSimpleTranslation(ChiseledBlocks.CUT_POLISHED_GRANITE_BRICK_STAIRS);
        addSimpleTranslation(ChiseledBlocks.CUT_POLISHED_GRANITE_BRICK_SLAB);
        addSimpleTranslation(ChiseledBlocks.POLISHED_GRANITE_TILES);
        addSimpleTranslation(ChiseledBlocks.POLISHED_GRANITE_TILE_STAIRS);
        addSimpleTranslation(ChiseledBlocks.POLISHED_GRANITE_TILE_SLAB);
        addSimpleTranslation(ChiseledBlocks.POLISHED_GRANITE_TILE_WALL);

        addSimpleTranslation(ChiseledBlocks.POLISHED_DIORITE_WALL);
        addSimpleTranslation(ChiseledBlocks.POLISHED_DIORITE_BRICKS);
        addSimpleTranslation(ChiseledBlocks.POLISHED_DIORITE_BRICK_STAIRS);
        addSimpleTranslation(ChiseledBlocks.POLISHED_DIORITE_BRICK_SLAB);
        addSimpleTranslation(ChiseledBlocks.POLISHED_DIORITE_BRICK_WALL);
        addSimpleTranslation(ChiseledBlocks.CUT_POLISHED_DIORITE_BRICKS);
        addSimpleTranslation(ChiseledBlocks.CUT_POLISHED_DIORITE_BRICK_STAIRS);
        addSimpleTranslation(ChiseledBlocks.CUT_POLISHED_DIORITE_BRICK_SLAB);
        addSimpleTranslation(ChiseledBlocks.POLISHED_DIORITE_TILES);
        addSimpleTranslation(ChiseledBlocks.POLISHED_DIORITE_TILE_STAIRS);
        addSimpleTranslation(ChiseledBlocks.POLISHED_DIORITE_TILE_SLAB);
        addSimpleTranslation(ChiseledBlocks.POLISHED_DIORITE_TILE_WALL);

        addSimpleTranslation(ChiseledBlocks.POLISHED_ANDESITE_WALL);
        addSimpleTranslation(ChiseledBlocks.POLISHED_ANDESITE_BRICKS);
        addSimpleTranslation(ChiseledBlocks.POLISHED_ANDESITE_BRICK_STAIRS);
        addSimpleTranslation(ChiseledBlocks.POLISHED_ANDESITE_BRICK_SLAB);
        addSimpleTranslation(ChiseledBlocks.POLISHED_ANDESITE_BRICK_WALL);
        addSimpleTranslation(ChiseledBlocks.CUT_POLISHED_ANDESITE_BRICKS);
        addSimpleTranslation(ChiseledBlocks.CUT_POLISHED_ANDESITE_BRICK_STAIRS);
        addSimpleTranslation(ChiseledBlocks.CUT_POLISHED_ANDESITE_BRICK_SLAB);
        addSimpleTranslation(ChiseledBlocks.POLISHED_ANDESITE_TILES);
        addSimpleTranslation(ChiseledBlocks.POLISHED_ANDESITE_TILE_STAIRS);
        addSimpleTranslation(ChiseledBlocks.POLISHED_ANDESITE_TILE_SLAB);
        addSimpleTranslation(ChiseledBlocks.POLISHED_ANDESITE_TILE_WALL);

        addSimpleTranslation(ChiseledBlocks.CUT_DEEPSLATE_BRICKS);
        addSimpleTranslation(ChiseledBlocks.CRACKED_CUT_DEEPSLATE_BRICKS);
        addSimpleTranslation(ChiseledBlocks.CUT_DEEPSLATE_BRICK_STAIRS);
        addSimpleTranslation(ChiseledBlocks.CUT_DEEPSLATE_BRICK_SLAB);

        addSimpleTranslation(ChiseledBlocks.CUT_TUFF_BRICKS);
        addSimpleTranslation(ChiseledBlocks.CUT_TUFF_BRICK_STAIRS);
        addSimpleTranslation(ChiseledBlocks.CUT_TUFF_BRICK_SLAB);

        addSimpleTranslation(ChiseledBlocks.CRACKED_BRICKS);
        addSimpleTranslation(ChiseledBlocks.WEATHERED_BRICKS);
        addSimpleTranslation(ChiseledBlocks.WEATHERED_BRICK_STAIRS);
        addSimpleTranslation(ChiseledBlocks.WEATHERED_BRICK_SLAB);
        addSimpleTranslation(ChiseledBlocks.WEATHERED_BRICK_WALL);
        addSimpleTranslation(ChiseledBlocks.MOSSY_BRICKS);
        addSimpleTranslation(ChiseledBlocks.MOSSY_BRICK_STAIRS);
        addSimpleTranslation(ChiseledBlocks.MOSSY_BRICK_SLAB);
        addSimpleTranslation(ChiseledBlocks.MOSSY_BRICK_WALL);

        addSimpleTranslation(ChiseledBlocks.PACKED_MUD_STAIRS);
        addSimpleTranslation(ChiseledBlocks.PACKED_MUD_SLAB);
        addSimpleTranslation(ChiseledBlocks.PACKED_MUD_WALL);
        addSimpleTranslation(ChiseledBlocks.CUT_MUD_BRICKS);
        addSimpleTranslation(ChiseledBlocks.CUT_MUD_BRICK_STAIRS);
        addSimpleTranslation(ChiseledBlocks.CUT_MUD_BRICK_SLAB);
        addSimpleTranslation(ChiseledBlocks.MUD_TILES);
        addSimpleTranslation(ChiseledBlocks.MUD_TILE_STAIRS);
        addSimpleTranslation(ChiseledBlocks.MUD_TILE_SLAB);
        addSimpleTranslation(ChiseledBlocks.MUD_TILE_WALL);

        addSimpleTranslation(ChiseledBlocks.SMOOTH_SANDSTONE_WALL);
        addSimpleTranslation(ChiseledBlocks.SMOOTH_SANDSTONE_BRICKS);
        addSimpleTranslation(ChiseledBlocks.SMOOTH_SANDSTONE_BRICK_STAIRS);
        addSimpleTranslation(ChiseledBlocks.SMOOTH_SANDSTONE_BRICK_SLAB);
        addSimpleTranslation(ChiseledBlocks.SMOOTH_SANDSTONE_BRICK_WALL);
        addSimpleTranslation(ChiseledBlocks.CUT_SMOOTH_SANDSTONE_BRICKS);
        addSimpleTranslation(ChiseledBlocks.CUT_SMOOTH_SANDSTONE_BRICK_STAIRS);
        addSimpleTranslation(ChiseledBlocks.CUT_SMOOTH_SANDSTONE_BRICK_SLAB);
        addSimpleTranslation(ChiseledBlocks.SMOOTH_SANDSTONE_TILES);
        addSimpleTranslation(ChiseledBlocks.SMOOTH_SANDSTONE_TILE_STAIRS);
        addSimpleTranslation(ChiseledBlocks.SMOOTH_SANDSTONE_TILE_SLAB);
        addSimpleTranslation(ChiseledBlocks.SMOOTH_SANDSTONE_TILE_WALL);

        addSimpleTranslation(ChiseledBlocks.SMOOTH_RED_SANDSTONE_WALL);
        addSimpleTranslation(ChiseledBlocks.SMOOTH_RED_SANDSTONE_BRICKS);
        addSimpleTranslation(ChiseledBlocks.SMOOTH_RED_SANDSTONE_BRICK_STAIRS);
        addSimpleTranslation(ChiseledBlocks.SMOOTH_RED_SANDSTONE_BRICK_SLAB);
        addSimpleTranslation(ChiseledBlocks.SMOOTH_RED_SANDSTONE_BRICK_WALL);
        addSimpleTranslation(ChiseledBlocks.CUT_SMOOTH_RED_SANDSTONE_BRICKS);
        addSimpleTranslation(ChiseledBlocks.CUT_SMOOTH_RED_SANDSTONE_BRICK_STAIRS);
        addSimpleTranslation(ChiseledBlocks.CUT_SMOOTH_RED_SANDSTONE_BRICK_SLAB);
        addSimpleTranslation(ChiseledBlocks.SMOOTH_RED_SANDSTONE_TILES);
        addSimpleTranslation(ChiseledBlocks.SMOOTH_RED_SANDSTONE_TILE_STAIRS);
        addSimpleTranslation(ChiseledBlocks.SMOOTH_RED_SANDSTONE_TILE_SLAB);
        addSimpleTranslation(ChiseledBlocks.SMOOTH_RED_SANDSTONE_TILE_WALL);

        addSimpleTranslation(ChiseledBlocks.CUT_CINNABAR_BRICKS);
        addSimpleTranslation(ChiseledBlocks.CUT_CINNABAR_BRICK_STAIRS);
        addSimpleTranslation(ChiseledBlocks.CUT_CINNABAR_BRICK_SLAB);
        addSimpleTranslation(ChiseledBlocks.CINNABAR_TILES);
        addSimpleTranslation(ChiseledBlocks.CINNABAR_TILE_STAIRS);
        addSimpleTranslation(ChiseledBlocks.CINNABAR_TILE_SLAB);
        addSimpleTranslation(ChiseledBlocks.CINNABAR_TILE_WALL);

        addSimpleTranslation(ChiseledBlocks.CUT_SULFUR_BRICKS);
        addSimpleTranslation(ChiseledBlocks.CUT_SULFUR_BRICK_STAIRS);
        addSimpleTranslation(ChiseledBlocks.CUT_SULFUR_BRICK_SLAB);
        addSimpleTranslation(ChiseledBlocks.SULFUR_TILES);
        addSimpleTranslation(ChiseledBlocks.SULFUR_TILE_STAIRS);
        addSimpleTranslation(ChiseledBlocks.SULFUR_TILE_SLAB);
        addSimpleTranslation(ChiseledBlocks.SULFUR_TILE_WALL);

        addSimpleTranslation(ChiseledBlocks.POLISHED_PACKED_ICE);
        addSimpleTranslation(ChiseledBlocks.POLISHED_PACKED_ICE_STAIRS);
        addSimpleTranslation(ChiseledBlocks.POLISHED_PACKED_ICE_SLAB);
        addSimpleTranslation(ChiseledBlocks.POLISHED_PACKED_ICE_WALL);
        addSimpleTranslation(ChiseledBlocks.CUT_PACKED_ICE_BRICKS);
        addSimpleTranslation(ChiseledBlocks.CUT_PACKED_ICE_BRICK_STAIRS);
        addSimpleTranslation(ChiseledBlocks.CUT_PACKED_ICE_BRICK_SLAB);

        addSimpleTranslation(ChiseledBlocks.SNOW_STAIRS);
        addSimpleTranslation(ChiseledBlocks.SNOW_SLAB);
        addSimpleTranslation(ChiseledBlocks.SNOW_WALL);
        addSimpleTranslation(ChiseledBlocks.CUT_SNOW_BRICKS);
        addSimpleTranslation(ChiseledBlocks.CUT_SNOW_BRICK_STAIRS);
        addSimpleTranslation(ChiseledBlocks.CUT_SNOW_BRICK_SLAB);
        addSimpleTranslation(ChiseledBlocks.SNOW_TILES);
        addSimpleTranslation(ChiseledBlocks.SNOW_TILE_STAIRS);
        addSimpleTranslation(ChiseledBlocks.SNOW_TILE_SLAB);
        addSimpleTranslation(ChiseledBlocks.SNOW_TILE_WALL);

        addSimpleTranslation(ChiseledBlocks.CUT_POLISHED_CALCITE_BRICKS);
        addSimpleTranslation(ChiseledBlocks.CUT_POLISHED_CALCITE_BRICK_STAIRS);
        addSimpleTranslation(ChiseledBlocks.CUT_POLISHED_CALCITE_BRICK_SLAB);

        addSimpleTranslation(ChiseledBlocks.PRISMARINE_BRICK_WALL);
        addSimpleTranslation(ChiseledBlocks.CUT_PRISMARINE_BRICKS);
        addSimpleTranslation(ChiseledBlocks.CUT_PRISMARINE_BRICK_STAIRS);
        addSimpleTranslation(ChiseledBlocks.CUT_PRISMARINE_BRICK_SLAB);
        addSimpleTranslation(ChiseledBlocks.PRISMARINE_TILES);
        addSimpleTranslation(ChiseledBlocks.PRISMARINE_TILE_STAIRS);
        addSimpleTranslation(ChiseledBlocks.PRISMARINE_TILE_SLAB);
        addSimpleTranslation(ChiseledBlocks.PRISMARINE_TILE_WALL);

        addSimpleTranslation(ChiseledBlocks.DARK_PRISMARINE_WALL);
        addSimpleTranslation(ChiseledBlocks.DARK_PRISMARINE_BRICKS);
        addSimpleTranslation(ChiseledBlocks.DARK_PRISMARINE_BRICK_STAIRS);
        addSimpleTranslation(ChiseledBlocks.DARK_PRISMARINE_BRICK_SLAB);
        addSimpleTranslation(ChiseledBlocks.DARK_PRISMARINE_BRICK_WALL);
        addSimpleTranslation(ChiseledBlocks.CUT_DARK_PRISMARINE_BRICKS);
        addSimpleTranslation(ChiseledBlocks.CUT_DARK_PRISMARINE_BRICK_STAIRS);
        addSimpleTranslation(ChiseledBlocks.CUT_DARK_PRISMARINE_BRICK_SLAB);
        addSimpleTranslation(ChiseledBlocks.DARK_PRISMARINE_TILES);
        addSimpleTranslation(ChiseledBlocks.DARK_PRISMARINE_TILE_STAIRS);
        addSimpleTranslation(ChiseledBlocks.DARK_PRISMARINE_TILE_SLAB);
        addSimpleTranslation(ChiseledBlocks.DARK_PRISMARINE_TILE_WALL);

        addSimpleTranslation(ChiseledBlocks.CRACKED_RED_NETHER_BRICKS);
        addSimpleTranslation(ChiseledBlocks.RED_NETHER_BRICK_FENCE);
        addSimpleTranslation(ChiseledBlocks.CHISELED_RED_NETHER_BRICKS);

        addSimpleTranslation(ChiseledBlocks.CUT_POLISHED_BLACKSTONE_BRICKS);
        addSimpleTranslation(ChiseledBlocks.CRACKED_CUT_POLISHED_BLACKSTONE_BRICKS);
        addSimpleTranslation(ChiseledBlocks.CUT_POLISHED_BLACKSTONE_BRICK_STAIRS);
        addSimpleTranslation(ChiseledBlocks.CUT_POLISHED_BLACKSTONE_BRICK_SLAB);
        addSimpleTranslation(ChiseledBlocks.POLISHED_BLACKSTONE_TILES);
        addSimpleTranslation(ChiseledBlocks.CRACKED_POLISHED_BLACKSTONE_TILES);
        addSimpleTranslation(ChiseledBlocks.POLISHED_BLACKSTONE_TILE_STAIRS);
        addSimpleTranslation(ChiseledBlocks.POLISHED_BLACKSTONE_TILE_SLAB);
        addSimpleTranslation(ChiseledBlocks.POLISHED_BLACKSTONE_TILE_WALL);

        addSimpleTranslation(ChiseledBlocks.END_STONE_STAIRS);
        addSimpleTranslation(ChiseledBlocks.END_STONE_SLAB);
        addSimpleTranslation(ChiseledBlocks.END_STONE_WALL);
        addSimpleTranslation(ChiseledBlocks.POLISHED_END_STONE);
        addSimpleTranslation(ChiseledBlocks.POLISHED_END_STONE_STAIRS);
        addSimpleTranslation(ChiseledBlocks.POLISHED_END_STONE_SLAB);
        addSimpleTranslation(ChiseledBlocks.POLISHED_END_STONE_WALL);
        addSimpleTranslation(ChiseledBlocks.CRACKED_END_STONE_BRICKS);
        addSimpleTranslation(ChiseledBlocks.CUT_END_STONE_BRICKS);
        addSimpleTranslation(ChiseledBlocks.CRACKED_CUT_END_STONE_BRICKS);
        addSimpleTranslation(ChiseledBlocks.CUT_END_STONE_BRICK_STAIRS);
        addSimpleTranslation(ChiseledBlocks.CUT_END_STONE_BRICK_SLAB);
        addSimpleTranslation(ChiseledBlocks.END_STONE_TILES);
        addSimpleTranslation(ChiseledBlocks.CRACKED_END_STONE_TILES);
        addSimpleTranslation(ChiseledBlocks.END_STONE_TILE_STAIRS);
        addSimpleTranslation(ChiseledBlocks.END_STONE_TILE_SLAB);
        addSimpleTranslation(ChiseledBlocks.END_STONE_TILE_WALL);

        addSimpleTranslation(ChiseledBlocks.POLISHED_AMETHYST);
        addSimpleTranslation(ChiseledBlocks.POLISHED_AMETHYST_STAIRS);
        addSimpleTranslation(ChiseledBlocks.POLISHED_AMETHYST_SLAB);
        addSimpleTranslation(ChiseledBlocks.POLISHED_AMETHYST_WALL);
        addSimpleTranslation(ChiseledBlocks.AMETHYST_BRICKS);
        addSimpleTranslation(ChiseledBlocks.AMETHYST_BRICK_STAIRS);
        addSimpleTranslation(ChiseledBlocks.AMETHYST_BRICK_SLAB);
        addSimpleTranslation(ChiseledBlocks.AMETHYST_BRICK_WALL);
        addSimpleTranslation(ChiseledBlocks.CUT_AMETHYST_BRICKS);
        addSimpleTranslation(ChiseledBlocks.CUT_AMETHYST_BRICK_STAIRS);
        addSimpleTranslation(ChiseledBlocks.CUT_AMETHYST_BRICK_SLAB);

        addSimpleTranslation(ChiseledBlocks.QUARTZ_WALL);
        addSimpleTranslation(ChiseledBlocks.SMOOTH_QUARTZ_WALL);
        addSimpleTranslation(ChiseledBlocks.QUARTZ_BRICK_STAIRS);
        addSimpleTranslation(ChiseledBlocks.QUARTZ_BRICK_SLAB);
        addSimpleTranslation(ChiseledBlocks.QUARTZ_BRICK_WALL);
        addSimpleTranslation(ChiseledBlocks.CUT_QUARTZ_BRICKS);
        addSimpleTranslation(ChiseledBlocks.CUT_QUARTZ_BRICK_STAIRS);
        addSimpleTranslation(ChiseledBlocks.CUT_QUARTZ_BRICK_SLAB);
        addSimpleTranslation(ChiseledBlocks.QUARTZ_TILES);
        addSimpleTranslation(ChiseledBlocks.QUARTZ_TILE_STAIRS);
        addSimpleTranslation(ChiseledBlocks.QUARTZ_TILE_SLAB);
        addSimpleTranslation(ChiseledBlocks.QUARTZ_TILE_WALL);

        addSimpleTranslation(ChiseledBlocks.NETHERITE_STAIRS);

        addSimpleTranslation(ChiseledBlocks.TERRACOTTA_STAIRS);
        addSimpleTranslation(ChiseledBlocks.TERRACOTTA_SLAB);
        addSimpleTranslation(ChiseledBlocks.TERRACOTTA_WALL);
        addSimpleTranslation(ChiseledBlocks.TERRACOTTA_BRICKS);
        addSimpleTranslation(ChiseledBlocks.TERRACOTTA_BRICK_STAIRS);
        addSimpleTranslation(ChiseledBlocks.TERRACOTTA_BRICK_SLAB);
        addSimpleTranslation(ChiseledBlocks.TERRACOTTA_BRICK_WALL);
        for (DyeColor dyeColor : DyeColor.values()) {
            addSimpleTranslation(ChiseledBlocks.DYED_TERRACOTTA_STAIRS.pick(dyeColor));
            addSimpleTranslation(ChiseledBlocks.DYED_TERRACOTTA_SLAB.pick(dyeColor));
            addSimpleTranslation(ChiseledBlocks.DYED_TERRACOTTA_WALL.pick(dyeColor));
            addSimpleTranslation(ChiseledBlocks.DYED_TERRACOTTA_BRICKS.pick(dyeColor));
            addSimpleTranslation(ChiseledBlocks.DYED_TERRACOTTA_BRICK_STAIRS.pick(dyeColor));
            addSimpleTranslation(ChiseledBlocks.DYED_TERRACOTTA_BRICK_SLAB.pick(dyeColor));
            addSimpleTranslation(ChiseledBlocks.DYED_TERRACOTTA_BRICK_WALL.pick(dyeColor));
            addSimpleTranslation(ChiseledBlocks.CONCRETE_WALL.pick(dyeColor));
        }
    }
    private static void addSimpleTranslation(Block block) {
        translationBuilder.add(block, convertToTranslatedName(SilliestLibRegUtils.getItemName(block)));
    }
    private static String convertToTranslatedName(String input) {
        return Arrays.stream(input.trim().split("_")).filter(word -> !word.isEmpty()).map(word -> Character.toUpperCase(word.charAt(0)) + word.substring(1)).collect(Collectors.joining(" "));
    }
}
