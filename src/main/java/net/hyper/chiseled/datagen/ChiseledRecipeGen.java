package net.hyper.chiseled.datagen;

import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricRecipeProvider;
import net.hyper.chiseled.registry.ChiseledItems;
import net.minecraft.advancements.Advancement;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.recipes.RecipeCategory;
import net.minecraft.data.recipes.RecipeProvider;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.item.crafting.Recipe;
import net.minecraft.world.level.ItemLike;
import org.jspecify.annotations.NonNull;

import java.util.concurrent.CompletableFuture;

@SuppressWarnings("SameParameterValue")
public class ChiseledRecipeGen extends FabricRecipeProvider {
    public ChiseledRecipeGen(FabricPackOutput output, CompletableFuture<HolderLookup.Provider> registriesFuture) {
        super(output, registriesFuture);
    }

    @Override
    protected @NonNull RecipeProvider createRecipeProvider(HolderLookup.@NonNull Provider registries, @NonNull BootstrapContext<Recipe<?>> recipes, @NonNull BootstrapContext<Advancement> advancements) {
        return new RecipeProvider(recipes, advancements) {
            void brickRecipes(Item craftingOutput, Item craftingInput, Item... stonecutterInputs) {
                shaped(RecipeCategory.BUILDING_BLOCKS, craftingOutput,4).pattern("##").pattern("##").define('#', craftingInput).unlockedBy(getHasName(craftingInput), has(craftingInput)).save(output);
                stonecuttingRecipes(craftingOutput, stonecutterInputs);
            }
            void cutBrickRecipes(Item craftingOutput, Item craftingInput, Item... stonecutterInputs) {
                pillarLikeRecipes(1, craftingOutput, craftingInput, stonecutterInputs);
            }
            void stairRecipes(Item craftingOutput, Item craftingInput, Item... stonecutterInputs) {
                stairBuilder(craftingOutput, Ingredient.of(craftingInput)).unlockedBy(getHasName(craftingInput), has(craftingInput)).save(output);
                stonecuttingRecipes(craftingOutput, stonecutterInputs);
            }
            void slabRecipes(Item craftingOutput, Item craftingInput, Item... stonecutterInputs) {
                slab(RecipeCategory.BUILDING_BLOCKS, craftingOutput, craftingInput);
                stonecuttingRecipes(2, craftingOutput, stonecutterInputs);
            }
            void wallRecipes(Item craftingOutput, Item craftingInput, Item... stonecutterInputs) {
                wall(RecipeCategory.BUILDING_BLOCKS, craftingOutput, craftingInput);
                stonecuttingRecipes(craftingOutput, stonecutterInputs);
            }
            void chiseledRecipes(Item craftingOutput, Item craftingInput, Item... stonecutterInputs) {
                pillarLikeRecipes(2, craftingOutput, craftingInput, stonecutterInputs);
            }
            void pillarLikeRecipes(int count, Item craftingOutput, Item craftingInput, Item... stonecutterInputs) {
                shaped(RecipeCategory.BUILDING_BLOCKS, craftingOutput, count).pattern("#").pattern("#").define('#', craftingInput).unlockedBy(getHasName(craftingInput), has(craftingInput)).save(output);
                stonecuttingRecipes(craftingOutput, stonecutterInputs);
            }
            void mossyRecipes(Item craftingOutput, Item craftingInput) {
                shapeless(RecipeCategory.BUILDING_BLOCKS, craftingOutput).requires(craftingInput).requires(Items.MOSS_BLOCK).unlockedBy(getHasName(craftingInput), has(craftingInput)).save(output, getItemName(craftingOutput)+"_from_moss");
                shapeless(RecipeCategory.BUILDING_BLOCKS, craftingOutput).requires(craftingInput).requires(Items.VINE).unlockedBy(getHasName(craftingInput), has(craftingInput)).save(output, getItemName(craftingOutput)+"_from_vine");
            }
            void stonecuttingRecipes(int count, Item output, Item... inputs) {
                for (Item input : inputs) stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, output, input, count);
            }
            void stonecuttingRecipes(Item output, Item... inputs) {
                stonecuttingRecipes(1, output, inputs);
            }
            public void coloredTerracottaBricksFromTerracottaBricksAndDye(final ItemLike result, final ItemLike dye) {
                this.shaped(RecipeCategory.BUILDING_BLOCKS, result, 8).define('#', ChiseledItems.TERRACOTTA_BRICKS).define('X', dye).pattern("###").pattern("#X#").pattern("###").group("stained_terracotta").unlockedBy(getHasName(ChiseledItems.TERRACOTTA_BRICKS), has(ChiseledItems.TERRACOTTA_BRICKS)).save(output, getItemName(result) + "_from_" + getItemName(ChiseledItems.TERRACOTTA_BRICKS));
            }

            @Override
            public void buildRecipes() {
                wallRecipes(ChiseledItems.STONE_WALL, Items.STONE, Items.STONE);
                brickRecipes(ChiseledItems.POLISHED_STONE, Items.STONE, Items.STONE);
                stairRecipes(ChiseledItems.POLISHED_STONE_STAIRS, ChiseledItems.POLISHED_STONE, Items.STONE, ChiseledItems.POLISHED_STONE);
                slabRecipes(ChiseledItems.POLISHED_STONE_SLAB, ChiseledItems.POLISHED_STONE, Items.STONE, ChiseledItems.POLISHED_STONE);
                wallRecipes(ChiseledItems.POLISHED_STONE_WALL, ChiseledItems.POLISHED_STONE, Items.STONE, ChiseledItems.POLISHED_STONE);
                cutBrickRecipes(ChiseledItems.CUT_STONE_BRICKS, ChiseledItems.POLISHED_STONE_SLAB, Items.STONE, ChiseledItems.POLISHED_STONE);
                smeltingResultFromBase(ChiseledItems.CRACKED_CUT_STONE_BRICKS, ChiseledItems.CUT_STONE_BRICKS);
                stairRecipes(ChiseledItems.CUT_STONE_BRICK_STAIRS, ChiseledItems.CUT_STONE_BRICKS, Items.STONE, ChiseledItems.POLISHED_STONE, ChiseledItems.CUT_STONE_BRICKS);
                slabRecipes(ChiseledItems.CUT_STONE_BRICK_SLAB, ChiseledItems.CUT_STONE_BRICKS, Items.STONE, ChiseledItems.POLISHED_STONE, ChiseledItems.CUT_STONE_BRICKS);
                mossyRecipes(ChiseledItems.MOSSY_CUT_STONE_BRICKS, ChiseledItems.CUT_STONE_BRICKS);
                stairRecipes(ChiseledItems.MOSSY_CUT_STONE_BRICK_STAIRS, ChiseledItems.MOSSY_CUT_STONE_BRICKS, ChiseledItems.MOSSY_CUT_STONE_BRICKS);
                slabRecipes(ChiseledItems.MOSSY_CUT_STONE_BRICK_SLAB, ChiseledItems.MOSSY_CUT_STONE_BRICKS, ChiseledItems.MOSSY_CUT_STONE_BRICKS);
                brickRecipes(ChiseledItems.STONE_TILES, Items.STONE_BRICKS, Items.STONE, ChiseledItems.POLISHED_STONE, Items.STONE_BRICKS);
                smeltingResultFromBase(ChiseledItems.CRACKED_STONE_TILES, ChiseledItems.STONE_TILES);
                stairRecipes(ChiseledItems.STONE_TILE_STAIRS, ChiseledItems.STONE_TILES, Items.STONE, ChiseledItems.POLISHED_STONE, Items.STONE_BRICKS, ChiseledItems.STONE_TILES);
                slabRecipes(ChiseledItems.STONE_TILE_SLAB, ChiseledItems.STONE_TILES, Items.STONE, ChiseledItems.POLISHED_STONE, Items.STONE_BRICKS, ChiseledItems.STONE_TILES);
                wallRecipes(ChiseledItems.STONE_TILE_WALL, ChiseledItems.STONE_TILES, Items.STONE, ChiseledItems.POLISHED_STONE, Items.STONE_BRICKS, ChiseledItems.STONE_TILES);
                mossyRecipes(ChiseledItems.MOSSY_STONE_TILES, ChiseledItems.STONE_TILES);
                stairRecipes(ChiseledItems.MOSSY_STONE_TILE_STAIRS, ChiseledItems.MOSSY_STONE_TILES, ChiseledItems.MOSSY_STONE_TILES);
                slabRecipes(ChiseledItems.MOSSY_STONE_TILE_SLAB, ChiseledItems.MOSSY_STONE_TILES, ChiseledItems.MOSSY_STONE_TILES);
                wallRecipes(ChiseledItems.MOSSY_STONE_TILE_WALL, ChiseledItems.MOSSY_STONE_TILES, ChiseledItems.MOSSY_STONE_TILES);

                wallRecipes(ChiseledItems.POLISHED_GRANITE_WALL, Items.POLISHED_GRANITE, Items.GRANITE, Items.POLISHED_GRANITE);
                brickRecipes(ChiseledItems.POLISHED_GRANITE_BRICKS, Items.POLISHED_GRANITE, Items.GRANITE, Items.POLISHED_GRANITE);
                stairRecipes(ChiseledItems.POLISHED_GRANITE_BRICK_STAIRS, ChiseledItems.POLISHED_GRANITE_BRICKS, Items.GRANITE, Items.POLISHED_GRANITE, ChiseledItems.POLISHED_GRANITE_BRICKS);
                slabRecipes(ChiseledItems.POLISHED_GRANITE_BRICK_SLAB, ChiseledItems.POLISHED_GRANITE_BRICKS, Items.GRANITE, Items.POLISHED_GRANITE, ChiseledItems.POLISHED_GRANITE_BRICKS);
                wallRecipes(ChiseledItems.POLISHED_GRANITE_BRICK_WALL, ChiseledItems.POLISHED_GRANITE_BRICKS, Items.GRANITE, Items.POLISHED_GRANITE, ChiseledItems.POLISHED_GRANITE_BRICKS);
                cutBrickRecipes(ChiseledItems.CUT_POLISHED_GRANITE_BRICKS, Items.POLISHED_GRANITE_SLAB, Items.GRANITE, Items.POLISHED_GRANITE);
                stairRecipes(ChiseledItems.CUT_POLISHED_GRANITE_BRICK_STAIRS, ChiseledItems.CUT_POLISHED_GRANITE_BRICKS, Items.GRANITE, Items.POLISHED_GRANITE, ChiseledItems.CUT_POLISHED_GRANITE_BRICKS);
                slabRecipes(ChiseledItems.CUT_POLISHED_GRANITE_BRICK_SLAB, ChiseledItems.CUT_POLISHED_GRANITE_BRICKS, Items.GRANITE, Items.POLISHED_GRANITE, ChiseledItems.CUT_POLISHED_GRANITE_BRICKS);
                brickRecipes(ChiseledItems.POLISHED_GRANITE_TILES, ChiseledItems.POLISHED_GRANITE_BRICKS, Items.GRANITE, Items.POLISHED_GRANITE, ChiseledItems.POLISHED_GRANITE_BRICKS);
                stairRecipes(ChiseledItems.POLISHED_GRANITE_TILE_STAIRS, ChiseledItems.POLISHED_GRANITE_TILES, Items.GRANITE, Items.POLISHED_GRANITE, ChiseledItems.POLISHED_GRANITE_BRICKS, ChiseledItems.POLISHED_GRANITE_TILES);
                slabRecipes(ChiseledItems.POLISHED_GRANITE_TILE_SLAB, ChiseledItems.POLISHED_GRANITE_TILES, Items.GRANITE, Items.POLISHED_GRANITE, ChiseledItems.POLISHED_GRANITE_BRICKS, ChiseledItems.POLISHED_GRANITE_TILES);
                wallRecipes(ChiseledItems.POLISHED_GRANITE_TILE_WALL, ChiseledItems.POLISHED_GRANITE_TILES, Items.GRANITE, Items.POLISHED_GRANITE, ChiseledItems.POLISHED_GRANITE_BRICKS, ChiseledItems.POLISHED_GRANITE_TILES);
                
                wallRecipes(ChiseledItems.POLISHED_DIORITE_WALL, Items.POLISHED_DIORITE, Items.DIORITE, Items.POLISHED_DIORITE);
                brickRecipes(ChiseledItems.POLISHED_DIORITE_BRICKS, Items.POLISHED_DIORITE, Items.DIORITE, Items.POLISHED_DIORITE);
                stairRecipes(ChiseledItems.POLISHED_DIORITE_BRICK_STAIRS, ChiseledItems.POLISHED_DIORITE_BRICKS, Items.DIORITE, Items.POLISHED_DIORITE, ChiseledItems.POLISHED_DIORITE_BRICKS);
                slabRecipes(ChiseledItems.POLISHED_DIORITE_BRICK_SLAB, ChiseledItems.POLISHED_DIORITE_BRICKS, Items.DIORITE, Items.POLISHED_DIORITE, ChiseledItems.POLISHED_DIORITE_BRICKS);
                wallRecipes(ChiseledItems.POLISHED_DIORITE_BRICK_WALL, ChiseledItems.POLISHED_DIORITE_BRICKS, Items.DIORITE, Items.POLISHED_DIORITE, ChiseledItems.POLISHED_DIORITE_BRICKS);
                cutBrickRecipes(ChiseledItems.CUT_POLISHED_DIORITE_BRICKS, Items.POLISHED_DIORITE_SLAB, Items.DIORITE, Items.POLISHED_DIORITE);
                stairRecipes(ChiseledItems.CUT_POLISHED_DIORITE_BRICK_STAIRS, ChiseledItems.CUT_POLISHED_DIORITE_BRICKS, Items.DIORITE, Items.POLISHED_DIORITE, ChiseledItems.CUT_POLISHED_DIORITE_BRICKS);
                slabRecipes(ChiseledItems.CUT_POLISHED_DIORITE_BRICK_SLAB, ChiseledItems.CUT_POLISHED_DIORITE_BRICKS, Items.DIORITE, Items.POLISHED_DIORITE, ChiseledItems.CUT_POLISHED_DIORITE_BRICKS);
                brickRecipes(ChiseledItems.POLISHED_DIORITE_TILES, ChiseledItems.POLISHED_DIORITE_BRICKS, Items.DIORITE, Items.POLISHED_DIORITE, ChiseledItems.POLISHED_DIORITE_BRICKS);
                stairRecipes(ChiseledItems.POLISHED_DIORITE_TILE_STAIRS, ChiseledItems.POLISHED_DIORITE_TILES, Items.DIORITE, Items.POLISHED_DIORITE, ChiseledItems.POLISHED_DIORITE_BRICKS, ChiseledItems.POLISHED_DIORITE_TILES);
                slabRecipes(ChiseledItems.POLISHED_DIORITE_TILE_SLAB, ChiseledItems.POLISHED_DIORITE_TILES, Items.DIORITE, Items.POLISHED_DIORITE, ChiseledItems.POLISHED_DIORITE_BRICKS, ChiseledItems.POLISHED_DIORITE_TILES);
                wallRecipes(ChiseledItems.POLISHED_DIORITE_TILE_WALL, ChiseledItems.POLISHED_DIORITE_TILES, Items.DIORITE, Items.POLISHED_DIORITE, ChiseledItems.POLISHED_DIORITE_BRICKS, ChiseledItems.POLISHED_DIORITE_TILES);

                wallRecipes(ChiseledItems.POLISHED_ANDESITE_WALL, Items.POLISHED_ANDESITE, Items.ANDESITE, Items.POLISHED_ANDESITE);
                brickRecipes(ChiseledItems.POLISHED_ANDESITE_BRICKS, Items.POLISHED_ANDESITE, Items.ANDESITE, Items.POLISHED_ANDESITE);
                stairRecipes(ChiseledItems.POLISHED_ANDESITE_BRICK_STAIRS, ChiseledItems.POLISHED_ANDESITE_BRICKS, Items.ANDESITE, Items.POLISHED_ANDESITE, ChiseledItems.POLISHED_ANDESITE_BRICKS);
                slabRecipes(ChiseledItems.POLISHED_ANDESITE_BRICK_SLAB, ChiseledItems.POLISHED_ANDESITE_BRICKS, Items.ANDESITE, Items.POLISHED_ANDESITE, ChiseledItems.POLISHED_ANDESITE_BRICKS);
                wallRecipes(ChiseledItems.POLISHED_ANDESITE_BRICK_WALL, ChiseledItems.POLISHED_ANDESITE_BRICKS, Items.ANDESITE, Items.POLISHED_ANDESITE, ChiseledItems.POLISHED_ANDESITE_BRICKS);
                cutBrickRecipes(ChiseledItems.CUT_POLISHED_ANDESITE_BRICKS, Items.POLISHED_ANDESITE_SLAB, Items.ANDESITE, Items.POLISHED_ANDESITE);
                stairRecipes(ChiseledItems.CUT_POLISHED_ANDESITE_BRICK_STAIRS, ChiseledItems.CUT_POLISHED_ANDESITE_BRICKS, Items.ANDESITE, Items.POLISHED_ANDESITE, ChiseledItems.CUT_POLISHED_ANDESITE_BRICKS);
                slabRecipes(ChiseledItems.CUT_POLISHED_ANDESITE_BRICK_SLAB, ChiseledItems.CUT_POLISHED_ANDESITE_BRICKS, Items.ANDESITE, Items.POLISHED_ANDESITE, ChiseledItems.CUT_POLISHED_ANDESITE_BRICKS);
                brickRecipes(ChiseledItems.POLISHED_ANDESITE_TILES, ChiseledItems.POLISHED_ANDESITE_BRICKS, Items.ANDESITE, Items.POLISHED_ANDESITE, ChiseledItems.POLISHED_ANDESITE_BRICKS);
                stairRecipes(ChiseledItems.POLISHED_ANDESITE_TILE_STAIRS, ChiseledItems.POLISHED_ANDESITE_TILES, Items.ANDESITE, Items.POLISHED_ANDESITE, ChiseledItems.POLISHED_ANDESITE_BRICKS, ChiseledItems.POLISHED_ANDESITE_TILES);
                slabRecipes(ChiseledItems.POLISHED_ANDESITE_TILE_SLAB, ChiseledItems.POLISHED_ANDESITE_TILES, Items.ANDESITE, Items.POLISHED_ANDESITE, ChiseledItems.POLISHED_ANDESITE_BRICKS, ChiseledItems.POLISHED_ANDESITE_TILES);
                wallRecipes(ChiseledItems.POLISHED_ANDESITE_TILE_WALL, ChiseledItems.POLISHED_ANDESITE_TILES, Items.ANDESITE, Items.POLISHED_ANDESITE, ChiseledItems.POLISHED_ANDESITE_BRICKS, ChiseledItems.POLISHED_ANDESITE_TILES);

                cutBrickRecipes(ChiseledItems.CUT_DEEPSLATE_BRICKS, Items.POLISHED_DEEPSLATE_SLAB, Items.DEEPSLATE, Items.COBBLED_DEEPSLATE, Items.POLISHED_DEEPSLATE);
                smeltingResultFromBase(ChiseledItems.CRACKED_CUT_DEEPSLATE_BRICKS, ChiseledItems.CUT_DEEPSLATE_BRICKS);
                stairRecipes(ChiseledItems.CUT_DEEPSLATE_BRICK_STAIRS, ChiseledItems.CUT_DEEPSLATE_BRICKS, Items.DEEPSLATE, Items.COBBLED_DEEPSLATE, Items.POLISHED_DEEPSLATE, ChiseledItems.CUT_DEEPSLATE_BRICKS);
                slabRecipes(ChiseledItems.CUT_DEEPSLATE_BRICK_SLAB, ChiseledItems.CUT_DEEPSLATE_BRICKS, Items.DEEPSLATE, Items.COBBLED_DEEPSLATE, Items.POLISHED_DEEPSLATE, ChiseledItems.CUT_DEEPSLATE_BRICKS);
                
                cutBrickRecipes(ChiseledItems.CUT_TUFF_BRICKS, Items.POLISHED_TUFF_SLAB, Items.TUFF, Items.POLISHED_TUFF);
                stairRecipes(ChiseledItems.CUT_TUFF_BRICK_STAIRS, ChiseledItems.CUT_TUFF_BRICKS, Items.TUFF, Items.POLISHED_TUFF, ChiseledItems.CUT_TUFF_BRICKS);
                slabRecipes(ChiseledItems.CUT_TUFF_BRICK_SLAB, ChiseledItems.CUT_TUFF_BRICKS, Items.TUFF, Items.POLISHED_TUFF, ChiseledItems.CUT_TUFF_BRICKS);

                smeltingResultFromBase(ChiseledItems.CRACKED_BRICKS, Items.BRICKS);
                brickRecipes(ChiseledItems.WEATHERED_BRICKS, Items.BRICKS, Items.BRICKS);
                stairRecipes(ChiseledItems.WEATHERED_BRICK_STAIRS, ChiseledItems.WEATHERED_BRICKS, ChiseledItems.WEATHERED_BRICKS, Items.BRICKS);
                slabRecipes(ChiseledItems.WEATHERED_BRICK_SLAB, ChiseledItems.WEATHERED_BRICKS, ChiseledItems.WEATHERED_BRICKS, Items.BRICKS);
                wallRecipes(ChiseledItems.WEATHERED_BRICK_WALL, ChiseledItems.WEATHERED_BRICKS, ChiseledItems.WEATHERED_BRICKS, Items.BRICKS);
                mossyRecipes(ChiseledItems.MOSSY_BRICKS, Items.BRICKS);
                stairRecipes(ChiseledItems.MOSSY_BRICK_STAIRS, ChiseledItems.MOSSY_BRICKS, ChiseledItems.MOSSY_BRICKS);
                slabRecipes(ChiseledItems.MOSSY_BRICK_SLAB, ChiseledItems.MOSSY_BRICKS, ChiseledItems.MOSSY_BRICKS);
                wallRecipes(ChiseledItems.MOSSY_BRICK_WALL, ChiseledItems.MOSSY_BRICKS, ChiseledItems.MOSSY_BRICKS);

                stairRecipes(ChiseledItems.PACKED_MUD_STAIRS, Items.PACKED_MUD);
                slabRecipes(ChiseledItems.PACKED_MUD_SLAB, Items.PACKED_MUD);
                wallRecipes(ChiseledItems.PACKED_MUD_WALL, Items.PACKED_MUD);
                cutBrickRecipes(ChiseledItems.CUT_MUD_BRICKS, ChiseledItems.PACKED_MUD_SLAB);
                stairRecipes(ChiseledItems.CUT_MUD_BRICK_STAIRS, ChiseledItems.CUT_MUD_BRICKS, ChiseledItems.CUT_MUD_BRICKS);
                slabRecipes(ChiseledItems.CUT_MUD_BRICK_SLAB, ChiseledItems.CUT_MUD_BRICKS, ChiseledItems.CUT_MUD_BRICKS);
                brickRecipes(ChiseledItems.MUD_TILES, Items.MUD_BRICKS, Items.MUD_BRICKS);
                stairRecipes(ChiseledItems.MUD_TILE_STAIRS, ChiseledItems.MUD_TILES, Items.MUD_BRICKS, ChiseledItems.MUD_TILES);
                slabRecipes(ChiseledItems.MUD_TILE_SLAB, ChiseledItems.MUD_TILES, Items.MUD_BRICKS, ChiseledItems.MUD_TILES);
                wallRecipes(ChiseledItems.MUD_TILE_WALL, ChiseledItems.MUD_TILES, Items.MUD_BRICKS, ChiseledItems.MUD_TILES);

                wallRecipes(ChiseledItems.SMOOTH_SANDSTONE_WALL, Items.SMOOTH_SANDSTONE, Items.SMOOTH_SANDSTONE);
                brickRecipes(ChiseledItems.SMOOTH_SANDSTONE_BRICKS, Items.SMOOTH_SANDSTONE, Items.SMOOTH_SANDSTONE);
                stairRecipes(ChiseledItems.SMOOTH_SANDSTONE_BRICK_STAIRS, ChiseledItems.SMOOTH_SANDSTONE_BRICKS, Items.SMOOTH_SANDSTONE, ChiseledItems.SMOOTH_SANDSTONE_BRICKS);
                slabRecipes(ChiseledItems.SMOOTH_SANDSTONE_BRICK_SLAB, ChiseledItems.SMOOTH_SANDSTONE_BRICKS, Items.SMOOTH_SANDSTONE, ChiseledItems.SMOOTH_SANDSTONE_BRICKS);
                wallRecipes(ChiseledItems.SMOOTH_SANDSTONE_BRICK_WALL, ChiseledItems.SMOOTH_SANDSTONE_BRICKS, Items.SMOOTH_SANDSTONE, ChiseledItems.SMOOTH_SANDSTONE_BRICKS);
                cutBrickRecipes(ChiseledItems.CUT_SMOOTH_SANDSTONE_BRICKS, Items.SMOOTH_SANDSTONE_SLAB, Items.SMOOTH_SANDSTONE);
                stairRecipes(ChiseledItems.CUT_SMOOTH_SANDSTONE_BRICK_STAIRS, ChiseledItems.CUT_SMOOTH_SANDSTONE_BRICKS, Items.SMOOTH_SANDSTONE, ChiseledItems.CUT_SMOOTH_SANDSTONE_BRICKS);
                slabRecipes(ChiseledItems.CUT_SMOOTH_SANDSTONE_BRICK_SLAB, ChiseledItems.CUT_SMOOTH_SANDSTONE_BRICKS, Items.SMOOTH_SANDSTONE, ChiseledItems.CUT_SMOOTH_SANDSTONE_BRICKS);
                brickRecipes(ChiseledItems.SMOOTH_SANDSTONE_TILES, ChiseledItems.SMOOTH_SANDSTONE_BRICKS, Items.SMOOTH_SANDSTONE, ChiseledItems.SMOOTH_SANDSTONE_BRICKS);
                stairRecipes(ChiseledItems.SMOOTH_SANDSTONE_TILE_STAIRS, ChiseledItems.SMOOTH_SANDSTONE_TILES, Items.SMOOTH_SANDSTONE, ChiseledItems.SMOOTH_SANDSTONE_BRICKS, ChiseledItems.SMOOTH_SANDSTONE_TILES);
                slabRecipes(ChiseledItems.SMOOTH_SANDSTONE_TILE_SLAB, ChiseledItems.SMOOTH_SANDSTONE_TILES, Items.SMOOTH_SANDSTONE, ChiseledItems.SMOOTH_SANDSTONE_BRICKS, ChiseledItems.SMOOTH_SANDSTONE_TILES);
                wallRecipes(ChiseledItems.SMOOTH_SANDSTONE_TILE_WALL, ChiseledItems.SMOOTH_SANDSTONE_TILES, Items.SMOOTH_SANDSTONE, ChiseledItems.SMOOTH_SANDSTONE_BRICKS, ChiseledItems.SMOOTH_SANDSTONE_TILES);

                wallRecipes(ChiseledItems.SMOOTH_RED_SANDSTONE_WALL, Items.SMOOTH_RED_SANDSTONE, Items.SMOOTH_RED_SANDSTONE);
                brickRecipes(ChiseledItems.SMOOTH_RED_SANDSTONE_BRICKS, Items.SMOOTH_RED_SANDSTONE, Items.SMOOTH_RED_SANDSTONE);
                stairRecipes(ChiseledItems.SMOOTH_RED_SANDSTONE_BRICK_STAIRS, ChiseledItems.SMOOTH_RED_SANDSTONE_BRICKS, Items.SMOOTH_RED_SANDSTONE, ChiseledItems.SMOOTH_RED_SANDSTONE_BRICKS);
                slabRecipes(ChiseledItems.SMOOTH_RED_SANDSTONE_BRICK_SLAB, ChiseledItems.SMOOTH_RED_SANDSTONE_BRICKS, Items.SMOOTH_RED_SANDSTONE, ChiseledItems.SMOOTH_RED_SANDSTONE_BRICKS);
                wallRecipes(ChiseledItems.SMOOTH_RED_SANDSTONE_BRICK_WALL, ChiseledItems.SMOOTH_RED_SANDSTONE_BRICKS, Items.SMOOTH_RED_SANDSTONE, ChiseledItems.SMOOTH_RED_SANDSTONE_BRICKS);
                cutBrickRecipes(ChiseledItems.CUT_SMOOTH_RED_SANDSTONE_BRICKS, Items.SMOOTH_RED_SANDSTONE_SLAB, Items.SMOOTH_RED_SANDSTONE);
                stairRecipes(ChiseledItems.CUT_SMOOTH_RED_SANDSTONE_BRICK_STAIRS, ChiseledItems.CUT_SMOOTH_RED_SANDSTONE_BRICKS, Items.SMOOTH_RED_SANDSTONE, ChiseledItems.CUT_SMOOTH_RED_SANDSTONE_BRICKS);
                slabRecipes(ChiseledItems.CUT_SMOOTH_RED_SANDSTONE_BRICK_SLAB, ChiseledItems.CUT_SMOOTH_RED_SANDSTONE_BRICKS, Items.SMOOTH_RED_SANDSTONE, ChiseledItems.CUT_SMOOTH_RED_SANDSTONE_BRICKS);
                brickRecipes(ChiseledItems.SMOOTH_RED_SANDSTONE_TILES, ChiseledItems.SMOOTH_RED_SANDSTONE_BRICKS, Items.SMOOTH_RED_SANDSTONE, ChiseledItems.SMOOTH_RED_SANDSTONE_BRICKS);
                stairRecipes(ChiseledItems.SMOOTH_RED_SANDSTONE_TILE_STAIRS, ChiseledItems.SMOOTH_RED_SANDSTONE_TILES, Items.SMOOTH_RED_SANDSTONE, ChiseledItems.SMOOTH_RED_SANDSTONE_BRICKS, ChiseledItems.SMOOTH_RED_SANDSTONE_TILES);
                slabRecipes(ChiseledItems.SMOOTH_RED_SANDSTONE_TILE_SLAB, ChiseledItems.SMOOTH_RED_SANDSTONE_TILES, Items.SMOOTH_RED_SANDSTONE, ChiseledItems.SMOOTH_RED_SANDSTONE_BRICKS, ChiseledItems.SMOOTH_RED_SANDSTONE_TILES);
                wallRecipes(ChiseledItems.SMOOTH_RED_SANDSTONE_TILE_WALL, ChiseledItems.SMOOTH_RED_SANDSTONE_TILES, Items.SMOOTH_RED_SANDSTONE, ChiseledItems.SMOOTH_RED_SANDSTONE_BRICKS, ChiseledItems.SMOOTH_RED_SANDSTONE_TILES);

                cutBrickRecipes(ChiseledItems.CUT_CINNABAR_BRICKS, Items.POLISHED_CINNABAR_SLAB, Items.CINNABAR, Items.POLISHED_CINNABAR);
                stairRecipes(ChiseledItems.CUT_CINNABAR_BRICK_STAIRS, ChiseledItems.CUT_CINNABAR_BRICKS, Items.CINNABAR, Items.POLISHED_CINNABAR, ChiseledItems.CUT_CINNABAR_BRICKS);
                slabRecipes(ChiseledItems.CUT_CINNABAR_BRICK_SLAB, ChiseledItems.CUT_CINNABAR_BRICKS, Items.CINNABAR, Items.POLISHED_CINNABAR, ChiseledItems.CUT_CINNABAR_BRICKS);
                brickRecipes(ChiseledItems.CINNABAR_TILES, Items.CINNABAR_BRICKS, Items.CINNABAR, Items.POLISHED_CINNABAR, Items.CINNABAR_BRICKS);
                stairRecipes(ChiseledItems.CINNABAR_TILE_STAIRS, ChiseledItems.CINNABAR_TILES, Items.CINNABAR, Items.POLISHED_CINNABAR, Items.CINNABAR_BRICKS, ChiseledItems.CINNABAR_TILES);
                slabRecipes(ChiseledItems.CINNABAR_TILE_SLAB, ChiseledItems.CINNABAR_TILES, Items.CINNABAR, Items.POLISHED_CINNABAR, Items.CINNABAR_BRICKS, ChiseledItems.CINNABAR_TILES);
                wallRecipes(ChiseledItems.CINNABAR_TILE_WALL, ChiseledItems.CINNABAR_TILES, Items.CINNABAR, Items.POLISHED_CINNABAR, Items.CINNABAR_BRICKS, ChiseledItems.CINNABAR_TILES);

                cutBrickRecipes(ChiseledItems.CUT_SULFUR_BRICKS, Items.POLISHED_SULFUR_SLAB, Items.SULFUR, Items.POLISHED_SULFUR);
                stairRecipes(ChiseledItems.CUT_SULFUR_BRICK_STAIRS, ChiseledItems.CUT_SULFUR_BRICKS, Items.SULFUR, Items.POLISHED_SULFUR, ChiseledItems.CUT_SULFUR_BRICKS);
                slabRecipes(ChiseledItems.CUT_SULFUR_BRICK_SLAB, ChiseledItems.CUT_SULFUR_BRICKS, Items.SULFUR, Items.POLISHED_SULFUR, ChiseledItems.CUT_SULFUR_BRICKS);
                brickRecipes(ChiseledItems.SULFUR_TILES, Items.SULFUR_BRICKS, Items.SULFUR, Items.POLISHED_SULFUR, Items.SULFUR_BRICKS);
                stairRecipes(ChiseledItems.SULFUR_TILE_STAIRS, ChiseledItems.SULFUR_TILES, Items.SULFUR, Items.POLISHED_SULFUR, Items.SULFUR_BRICKS, ChiseledItems.SULFUR_TILES);
                slabRecipes(ChiseledItems.SULFUR_TILE_SLAB, ChiseledItems.SULFUR_TILES, Items.SULFUR, Items.POLISHED_SULFUR, Items.SULFUR_BRICKS, ChiseledItems.SULFUR_TILES);
                wallRecipes(ChiseledItems.SULFUR_TILE_WALL, ChiseledItems.SULFUR_TILES, Items.SULFUR, Items.POLISHED_SULFUR, Items.SULFUR_BRICKS, ChiseledItems.SULFUR_TILES);

                brickRecipes(ChiseledItems.POLISHED_PACKED_ICE, Items.PACKED_ICE, Items.PACKED_ICE);
                stairRecipes(ChiseledItems.POLISHED_PACKED_ICE_STAIRS, ChiseledItems.POLISHED_PACKED_ICE, Items.PACKED_ICE, ChiseledItems.POLISHED_PACKED_ICE);
                slabRecipes(ChiseledItems.POLISHED_PACKED_ICE_SLAB, ChiseledItems.POLISHED_PACKED_ICE, Items.PACKED_ICE, ChiseledItems.POLISHED_PACKED_ICE);
                wallRecipes(ChiseledItems.POLISHED_PACKED_ICE_WALL, ChiseledItems.POLISHED_PACKED_ICE, Items.PACKED_ICE, ChiseledItems.POLISHED_PACKED_ICE);
                cutBrickRecipes(ChiseledItems.CUT_PACKED_ICE_BRICKS, ChiseledItems.POLISHED_PACKED_ICE_SLAB, Items.PACKED_ICE, ChiseledItems.POLISHED_PACKED_ICE);
                stairRecipes(ChiseledItems.CUT_PACKED_ICE_BRICK_STAIRS, ChiseledItems.CUT_PACKED_ICE_BRICKS, Items.PACKED_ICE, ChiseledItems.POLISHED_PACKED_ICE, ChiseledItems.CUT_PACKED_ICE_BRICKS);
                slabRecipes(ChiseledItems.CUT_PACKED_ICE_BRICK_SLAB, ChiseledItems.CUT_PACKED_ICE_BRICKS, Items.PACKED_ICE, ChiseledItems.POLISHED_PACKED_ICE, ChiseledItems.CUT_PACKED_ICE_BRICKS);

                stairRecipes(ChiseledItems.SNOW_STAIRS, Items.SNOW_BLOCK);
                slabRecipes(ChiseledItems.SNOW_SLAB, Items.SNOW_BLOCK);
                wallRecipes(ChiseledItems.SNOW_WALL, Items.SNOW_BLOCK);
                cutBrickRecipes(ChiseledItems.CUT_SNOW_BRICKS, ChiseledItems.SNOW_SLAB);
                stairRecipes(ChiseledItems.CUT_SNOW_BRICK_STAIRS, ChiseledItems.CUT_SNOW_BRICKS);
                slabRecipes(ChiseledItems.CUT_SNOW_BRICK_SLAB, ChiseledItems.CUT_SNOW_BRICKS);
                brickRecipes(ChiseledItems.SNOW_TILES, Items.SNOW_BRICKS);
                stairRecipes(ChiseledItems.SNOW_TILE_STAIRS, ChiseledItems.SNOW_TILES);
                slabRecipes(ChiseledItems.SNOW_TILE_SLAB, ChiseledItems.SNOW_TILES);
                wallRecipes(ChiseledItems.SNOW_TILE_WALL, ChiseledItems.SNOW_TILES);

                cutBrickRecipes(ChiseledItems.CUT_POLISHED_CALCITE_BRICKS, Items.POLISHED_CALCITE_SLAB, Items.CALCITE, Items.POLISHED_CALCITE);
                stairRecipes(ChiseledItems.CUT_POLISHED_CALCITE_BRICK_STAIRS, ChiseledItems.CUT_POLISHED_CALCITE_BRICKS, Items.CALCITE, Items.POLISHED_CALCITE, ChiseledItems.CUT_POLISHED_CALCITE_BRICKS);
                slabRecipes(ChiseledItems.CUT_POLISHED_CALCITE_BRICK_SLAB, ChiseledItems.CUT_POLISHED_CALCITE_BRICKS, Items.CALCITE, Items.POLISHED_CALCITE, ChiseledItems.CUT_POLISHED_CALCITE_BRICKS);

                wallRecipes(ChiseledItems.PRISMARINE_BRICK_WALL, Items.PRISMARINE_BRICKS, Items.PRISMARINE_BRICKS);
                cutBrickRecipes(ChiseledItems.CUT_PRISMARINE_BRICKS, Items.PRISMARINE_SLAB);
                stairRecipes(ChiseledItems.CUT_PRISMARINE_BRICK_STAIRS, ChiseledItems.CUT_PRISMARINE_BRICKS, ChiseledItems.CUT_PRISMARINE_BRICKS);
                slabRecipes(ChiseledItems.CUT_PRISMARINE_BRICK_SLAB, ChiseledItems.CUT_PRISMARINE_BRICKS, ChiseledItems.CUT_PRISMARINE_BRICKS);
                brickRecipes(ChiseledItems.PRISMARINE_TILES, Items.PRISMARINE_BRICKS, Items.PRISMARINE_BRICKS);
                stairRecipes(ChiseledItems.PRISMARINE_TILE_STAIRS, ChiseledItems.PRISMARINE_TILES, Items.PRISMARINE_BRICKS, ChiseledItems.PRISMARINE_TILES);
                slabRecipes(ChiseledItems.PRISMARINE_TILE_SLAB, ChiseledItems.PRISMARINE_TILES, Items.PRISMARINE_BRICKS, ChiseledItems.PRISMARINE_TILES);
                wallRecipes(ChiseledItems.PRISMARINE_TILE_WALL, ChiseledItems.PRISMARINE_TILES, Items.PRISMARINE_BRICKS, ChiseledItems.PRISMARINE_TILES);

                wallRecipes(ChiseledItems.DARK_PRISMARINE_WALL, Items.DARK_PRISMARINE, Items.DARK_PRISMARINE);
                brickRecipes(ChiseledItems.DARK_PRISMARINE_BRICKS, Items.DARK_PRISMARINE);
                stairRecipes(ChiseledItems.DARK_PRISMARINE_BRICK_STAIRS, ChiseledItems.DARK_PRISMARINE_BRICKS, ChiseledItems.DARK_PRISMARINE_BRICKS);
                slabRecipes(ChiseledItems.DARK_PRISMARINE_BRICK_SLAB, ChiseledItems.DARK_PRISMARINE_BRICKS, ChiseledItems.DARK_PRISMARINE_BRICKS);
                wallRecipes(ChiseledItems.DARK_PRISMARINE_BRICK_WALL, ChiseledItems.DARK_PRISMARINE_BRICKS, ChiseledItems.DARK_PRISMARINE_BRICKS);
                cutBrickRecipes(ChiseledItems.CUT_DARK_PRISMARINE_BRICKS, Items.DARK_PRISMARINE_SLAB);
                stairRecipes(ChiseledItems.CUT_DARK_PRISMARINE_BRICK_STAIRS, ChiseledItems.CUT_DARK_PRISMARINE_BRICKS, ChiseledItems.CUT_DARK_PRISMARINE_BRICKS);
                slabRecipes(ChiseledItems.CUT_DARK_PRISMARINE_BRICK_SLAB, ChiseledItems.CUT_DARK_PRISMARINE_BRICKS, ChiseledItems.CUT_DARK_PRISMARINE_BRICKS);
                brickRecipes(ChiseledItems.DARK_PRISMARINE_TILES, ChiseledItems.DARK_PRISMARINE_BRICKS, ChiseledItems.DARK_PRISMARINE_BRICKS);
                stairRecipes(ChiseledItems.DARK_PRISMARINE_TILE_STAIRS, ChiseledItems.DARK_PRISMARINE_TILES, ChiseledItems.DARK_PRISMARINE_BRICKS, ChiseledItems.DARK_PRISMARINE_TILES);
                slabRecipes(ChiseledItems.DARK_PRISMARINE_TILE_SLAB, ChiseledItems.DARK_PRISMARINE_TILES, ChiseledItems.DARK_PRISMARINE_BRICKS, ChiseledItems.DARK_PRISMARINE_TILES);
                wallRecipes(ChiseledItems.DARK_PRISMARINE_TILE_WALL, ChiseledItems.DARK_PRISMARINE_TILES, ChiseledItems.DARK_PRISMARINE_BRICKS, ChiseledItems.DARK_PRISMARINE_TILES);

                smeltingResultFromBase(ChiseledItems.CRACKED_RED_NETHER_BRICKS, Items.RED_NETHER_BRICKS);
                shaped(RecipeCategory.BUILDING_BLOCKS, ChiseledItems.RED_NETHER_BRICK_FENCE, 6).pattern("#0#").pattern("#0#").define('#', Items.RED_NETHER_BRICKS).define('0', Items.NETHER_BRICK).unlockedBy(getHasName(Items.RED_NETHER_BRICKS), has(Items.RED_NETHER_BRICKS)).save(output);
                chiseledRecipes(ChiseledItems.CHISELED_RED_NETHER_BRICKS, Items.RED_NETHER_BRICK_SLAB, Items.RED_NETHER_BRICKS);

                cutBrickRecipes(ChiseledItems.CUT_POLISHED_BLACKSTONE_BRICKS, Items.POLISHED_BLACKSTONE_SLAB, Items.BLACKSTONE, Items.POLISHED_BLACKSTONE);
                smeltingResultFromBase(ChiseledItems.CRACKED_CUT_POLISHED_BLACKSTONE_BRICKS, ChiseledItems.CUT_POLISHED_BLACKSTONE_BRICKS);
                stairRecipes(ChiseledItems.CUT_POLISHED_BLACKSTONE_BRICK_STAIRS, ChiseledItems.CUT_POLISHED_BLACKSTONE_BRICKS, Items.BLACKSTONE, Items.POLISHED_BLACKSTONE, ChiseledItems.CUT_POLISHED_BLACKSTONE_BRICKS);
                slabRecipes(ChiseledItems.CUT_POLISHED_BLACKSTONE_BRICK_SLAB, ChiseledItems.CUT_POLISHED_BLACKSTONE_BRICKS, Items.BLACKSTONE, Items.POLISHED_BLACKSTONE, ChiseledItems.CUT_POLISHED_BLACKSTONE_BRICKS);
                brickRecipes(ChiseledItems.POLISHED_BLACKSTONE_TILES, Items.POLISHED_BLACKSTONE_BRICKS, Items.BLACKSTONE, Items.POLISHED_BLACKSTONE, Items.POLISHED_BLACKSTONE_BRICKS);
                smeltingResultFromBase(ChiseledItems.CRACKED_POLISHED_BLACKSTONE_TILES, ChiseledItems.POLISHED_BLACKSTONE_TILES);
                stairRecipes(ChiseledItems.POLISHED_BLACKSTONE_TILE_STAIRS, ChiseledItems.POLISHED_BLACKSTONE_TILES, Items.BLACKSTONE, Items.POLISHED_BLACKSTONE, Items.POLISHED_BLACKSTONE_BRICKS, ChiseledItems.POLISHED_BLACKSTONE_TILES);
                slabRecipes(ChiseledItems.POLISHED_BLACKSTONE_TILE_SLAB, ChiseledItems.POLISHED_BLACKSTONE_TILES, Items.BLACKSTONE, Items.POLISHED_BLACKSTONE, Items.POLISHED_BLACKSTONE_BRICKS, ChiseledItems.POLISHED_BLACKSTONE_TILES);
                wallRecipes(ChiseledItems.POLISHED_BLACKSTONE_TILE_WALL, ChiseledItems.POLISHED_BLACKSTONE_TILES, Items.BLACKSTONE, Items.POLISHED_BLACKSTONE, Items.POLISHED_BLACKSTONE_BRICKS, ChiseledItems.POLISHED_BLACKSTONE_TILES);

                stairRecipes(ChiseledItems.END_STONE_STAIRS, Items.END_STONE, Items.END_STONE);
                slabRecipes(ChiseledItems.END_STONE_SLAB, Items.END_STONE, Items.END_STONE);
                wallRecipes(ChiseledItems.END_STONE_WALL, Items.END_STONE, Items.END_STONE);
                brickRecipes(ChiseledItems.POLISHED_END_STONE, Items.END_STONE, Items.END_STONE);
                stairRecipes(ChiseledItems.POLISHED_END_STONE_STAIRS, ChiseledItems.POLISHED_END_STONE, Items.END_STONE, ChiseledItems.POLISHED_END_STONE);
                slabRecipes(ChiseledItems.POLISHED_END_STONE_SLAB, ChiseledItems.POLISHED_END_STONE, Items.END_STONE, ChiseledItems.POLISHED_END_STONE);
                wallRecipes(ChiseledItems.POLISHED_END_STONE_WALL, ChiseledItems.POLISHED_END_STONE, Items.END_STONE, ChiseledItems.POLISHED_END_STONE);
                smeltingResultFromBase(ChiseledItems.CRACKED_END_STONE_BRICKS, Items.END_STONE_BRICKS);
                cutBrickRecipes(ChiseledItems.CUT_END_STONE_BRICKS, ChiseledItems.POLISHED_END_STONE_SLAB, Items.END_STONE, ChiseledItems.POLISHED_END_STONE);
                smeltingResultFromBase(ChiseledItems.CRACKED_CUT_END_STONE_BRICKS, ChiseledItems.CUT_END_STONE_BRICKS);
                stairRecipes(ChiseledItems.CUT_END_STONE_BRICK_STAIRS, ChiseledItems.CUT_END_STONE_BRICKS, Items.END_STONE, ChiseledItems.POLISHED_END_STONE, ChiseledItems.CUT_END_STONE_BRICKS);
                slabRecipes(ChiseledItems.CUT_END_STONE_BRICK_SLAB, ChiseledItems.CUT_END_STONE_BRICKS, Items.END_STONE, ChiseledItems.POLISHED_END_STONE, ChiseledItems.CUT_END_STONE_BRICKS);
                brickRecipes(ChiseledItems.END_STONE_TILES, Items.END_STONE_BRICKS, Items.END_STONE, ChiseledItems.POLISHED_END_STONE, Items.END_STONE_BRICKS);
                smeltingResultFromBase(ChiseledItems.CRACKED_END_STONE_TILES, ChiseledItems.END_STONE_TILES);
                stairRecipes(ChiseledItems.END_STONE_TILE_STAIRS, ChiseledItems.END_STONE_TILES, Items.END_STONE, ChiseledItems.POLISHED_END_STONE, Items.END_STONE_BRICKS, ChiseledItems.END_STONE_TILES);
                slabRecipes(ChiseledItems.END_STONE_TILE_SLAB, ChiseledItems.END_STONE_TILES, Items.END_STONE, ChiseledItems.POLISHED_END_STONE, Items.END_STONE_BRICKS, ChiseledItems.END_STONE_TILES);
                wallRecipes(ChiseledItems.END_STONE_TILE_WALL, ChiseledItems.END_STONE_TILES, Items.END_STONE, ChiseledItems.POLISHED_END_STONE, Items.END_STONE_BRICKS, ChiseledItems.END_STONE_TILES);

                brickRecipes(ChiseledItems.POLISHED_AMETHYST, Items.AMETHYST_BLOCK, Items.AMETHYST_BLOCK);
                stairRecipes(ChiseledItems.POLISHED_AMETHYST_STAIRS, ChiseledItems.POLISHED_AMETHYST, Items.AMETHYST_BLOCK, ChiseledItems.POLISHED_AMETHYST);
                slabRecipes(ChiseledItems.POLISHED_AMETHYST_SLAB, ChiseledItems.POLISHED_AMETHYST, Items.AMETHYST_BLOCK, ChiseledItems.POLISHED_AMETHYST);
                wallRecipes(ChiseledItems.POLISHED_AMETHYST_WALL, ChiseledItems.POLISHED_AMETHYST, Items.AMETHYST_BLOCK, ChiseledItems.POLISHED_AMETHYST);
                brickRecipes(ChiseledItems.AMETHYST_BRICKS, ChiseledItems.POLISHED_AMETHYST, Items.AMETHYST_BLOCK, ChiseledItems.POLISHED_AMETHYST);
                stairRecipes(ChiseledItems.AMETHYST_BRICK_STAIRS, ChiseledItems.AMETHYST_BRICKS, Items.AMETHYST_BLOCK, ChiseledItems.POLISHED_AMETHYST, ChiseledItems.AMETHYST_BRICKS);
                slabRecipes(ChiseledItems.AMETHYST_BRICK_SLAB, ChiseledItems.AMETHYST_BRICKS, Items.AMETHYST_BLOCK, ChiseledItems.POLISHED_AMETHYST, ChiseledItems.AMETHYST_BRICKS);
                wallRecipes(ChiseledItems.AMETHYST_BRICK_WALL, ChiseledItems.AMETHYST_BRICKS, Items.AMETHYST_BLOCK, ChiseledItems.POLISHED_AMETHYST, ChiseledItems.AMETHYST_BRICKS);
                cutBrickRecipes(ChiseledItems.CUT_AMETHYST_BRICKS, ChiseledItems.POLISHED_AMETHYST_SLAB, Items.AMETHYST_BLOCK, ChiseledItems.POLISHED_AMETHYST);
                stairRecipes(ChiseledItems.CUT_AMETHYST_BRICK_STAIRS, ChiseledItems.CUT_AMETHYST_BRICKS, Items.AMETHYST_BLOCK, ChiseledItems.POLISHED_AMETHYST, ChiseledItems.CUT_AMETHYST_BRICKS);
                slabRecipes(ChiseledItems.CUT_AMETHYST_BRICK_SLAB, ChiseledItems.CUT_AMETHYST_BRICKS, Items.AMETHYST_BLOCK, ChiseledItems.POLISHED_AMETHYST, ChiseledItems.CUT_AMETHYST_BRICKS);

                wallRecipes(ChiseledItems.QUARTZ_WALL, Items.QUARTZ_BLOCK, Items.QUARTZ_BLOCK);
                wallRecipes(ChiseledItems.SMOOTH_QUARTZ_WALL, Items.SMOOTH_QUARTZ, Items.SMOOTH_QUARTZ);
                stairRecipes(ChiseledItems.QUARTZ_BRICK_STAIRS, Items.QUARTZ_BRICKS, Items.SMOOTH_QUARTZ, Items.QUARTZ_BRICKS);
                slabRecipes(ChiseledItems.QUARTZ_BRICK_SLAB, Items.QUARTZ_BRICKS, Items.SMOOTH_QUARTZ, Items.QUARTZ_BRICKS);
                wallRecipes(ChiseledItems.QUARTZ_BRICK_WALL, Items.QUARTZ_BRICKS, Items.SMOOTH_QUARTZ, Items.QUARTZ_BRICKS);
                cutBrickRecipes(ChiseledItems.CUT_QUARTZ_BRICKS, Items.SMOOTH_QUARTZ_SLAB, Items.SMOOTH_QUARTZ);
                stairRecipes(ChiseledItems.CUT_QUARTZ_BRICK_STAIRS, ChiseledItems.CUT_QUARTZ_BRICKS, Items.SMOOTH_QUARTZ, ChiseledItems.CUT_QUARTZ_BRICKS);
                slabRecipes(ChiseledItems.CUT_QUARTZ_BRICK_SLAB, ChiseledItems.CUT_QUARTZ_BRICKS, Items.SMOOTH_QUARTZ, ChiseledItems.CUT_QUARTZ_BRICKS);
                brickRecipes(ChiseledItems.QUARTZ_TILES, Items.QUARTZ_BRICKS, Items.SMOOTH_QUARTZ, Items.QUARTZ_BRICKS);
                stairRecipes(ChiseledItems.QUARTZ_TILE_STAIRS, ChiseledItems.QUARTZ_TILES, Items.SMOOTH_QUARTZ, Items.QUARTZ_BRICKS, ChiseledItems.QUARTZ_TILES);
                slabRecipes(ChiseledItems.QUARTZ_TILE_SLAB, ChiseledItems.QUARTZ_TILES, Items.SMOOTH_QUARTZ, Items.QUARTZ_BRICKS, ChiseledItems.QUARTZ_TILES);
                wallRecipes(ChiseledItems.QUARTZ_TILE_WALL, ChiseledItems.QUARTZ_TILES, Items.SMOOTH_QUARTZ, Items.QUARTZ_BRICKS, ChiseledItems.QUARTZ_TILES);

                shaped(RecipeCategory.BUILDING_BLOCKS, ChiseledItems.NETHERITE_STAIRS).define('#', Items.NETHERITE_BLOCK).pattern("#  ").pattern("## ").pattern("###").unlockedBy(getHasName(Items.NETHERITE_BLOCK), has(Items.NETHERITE_BLOCK)).save(output);

                brickRecipes(ChiseledItems.TERRACOTTA_BRICKS, Items.TERRACOTTA, Items.TERRACOTTA);
                stairRecipes(ChiseledItems.TERRACOTTA_BRICK_STAIRS, ChiseledItems.TERRACOTTA_BRICKS, Items.TERRACOTTA, ChiseledItems.TERRACOTTA_BRICKS);
                slabRecipes(ChiseledItems.TERRACOTTA_BRICK_SLAB, ChiseledItems.TERRACOTTA_BRICKS, Items.TERRACOTTA, ChiseledItems.TERRACOTTA_BRICKS);
                wallRecipes(ChiseledItems.TERRACOTTA_BRICK_WALL, ChiseledItems.TERRACOTTA_BRICKS, Items.TERRACOTTA, ChiseledItems.TERRACOTTA_BRICKS);
                stairRecipes(ChiseledItems.TERRACOTTA_STAIRS, Items.TERRACOTTA, Items.TERRACOTTA);
                slabRecipes(ChiseledItems.TERRACOTTA_SLAB, Items.TERRACOTTA, Items.TERRACOTTA);
                wallRecipes(ChiseledItems.TERRACOTTA_WALL, Items.TERRACOTTA, Items.TERRACOTTA);
                for (DyeColor dyeColor : DyeColor.values()) {
                    brickRecipes(ChiseledItems.DYED_TERRACOTTA_BRICKS.pick(dyeColor), Items.DYED_TERRACOTTA.pick(dyeColor), Items.DYED_TERRACOTTA.pick(dyeColor));
                    coloredTerracottaBricksFromTerracottaBricksAndDye(ChiseledItems.DYED_TERRACOTTA_BRICKS.pick(dyeColor), Items.DYE.pick(dyeColor));
                    stairRecipes(ChiseledItems.DYED_TERRACOTTA_BRICK_STAIRS.pick(dyeColor), ChiseledItems.DYED_TERRACOTTA_BRICKS.pick(dyeColor), Items.DYED_TERRACOTTA.pick(dyeColor), ChiseledItems.DYED_TERRACOTTA_BRICKS.pick(dyeColor));
                    slabRecipes(ChiseledItems.DYED_TERRACOTTA_BRICK_SLAB.pick(dyeColor), ChiseledItems.DYED_TERRACOTTA_BRICKS.pick(dyeColor), Items.DYED_TERRACOTTA.pick(dyeColor), ChiseledItems.DYED_TERRACOTTA_BRICKS.pick(dyeColor));
                    wallRecipes(ChiseledItems.DYED_TERRACOTTA_BRICK_WALL.pick(dyeColor), ChiseledItems.DYED_TERRACOTTA_BRICKS.pick(dyeColor), Items.DYED_TERRACOTTA.pick(dyeColor), ChiseledItems.DYED_TERRACOTTA_BRICKS.pick(dyeColor));
                    stairRecipes(ChiseledItems.DYED_TERRACOTTA_STAIRS.pick(dyeColor), Items.DYED_TERRACOTTA.pick(dyeColor), Items.DYED_TERRACOTTA.pick(dyeColor));
                    slabRecipes(ChiseledItems.DYED_TERRACOTTA_SLAB.pick(dyeColor), Items.DYED_TERRACOTTA.pick(dyeColor), Items.DYED_TERRACOTTA.pick(dyeColor));
                    wallRecipes(ChiseledItems.DYED_TERRACOTTA_WALL.pick(dyeColor), Items.DYED_TERRACOTTA.pick(dyeColor), Items.DYED_TERRACOTTA.pick(dyeColor));
                    wallRecipes(ChiseledItems.CONCRETE_WALL.pick(dyeColor), Items.CONCRETE.pick(dyeColor), Items.CONCRETE.pick(dyeColor));
                }
            }
        };
    }
}
