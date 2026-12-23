package net.hyper.chiseled.datagen;

import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricRecipeProvider;
import net.hyper.chiseled.registry.ChiseledItems;
import net.minecraft.advancements.Advancement;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.recipes.RecipeCategory;
import net.minecraft.data.recipes.RecipeProvider;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.item.crafting.Recipe;
import net.minecraft.world.level.block.Blocks;
import org.jspecify.annotations.NonNull;

import java.util.concurrent.CompletableFuture;

@SuppressWarnings("SameParameterValue")
public class ChiseledRecipeFixes extends FabricRecipeProvider {
    public ChiseledRecipeFixes(FabricPackOutput output, CompletableFuture<HolderLookup.Provider> registriesFuture) {
        super(output, registriesFuture);
    }

    @Override
    protected @NonNull RecipeProvider createRecipeProvider(HolderLookup.@NonNull Provider registries, @NonNull BootstrapContext<Recipe<?>> recipes, @NonNull BootstrapContext<Advancement> advancements) {
        return new RecipeProvider(recipes, advancements) {
            void brickRecipes(Item craftingOutput, Item craftingInput, Item... stonecutterInputs) {
                shaped(RecipeCategory.BUILDING_BLOCKS, craftingOutput,4).pattern("##").pattern("##").define('#', craftingInput).unlockedBy(getHasName(craftingInput), has(craftingInput)).save(output);
                stonecuttingRecipes(craftingOutput, stonecutterInputs);
            }
            void stairRecipes(Item craftingOutput, Item craftingInput, Item... stonecutterInputs) {
                stairBuilder(craftingOutput, Ingredient.of(craftingInput)).unlockedBy(getHasName(craftingInput), has(craftingInput)).save(output);
                stonecuttingRecipes(craftingOutput, stonecutterInputs);
            }
            void slabRecipes(Item craftingOutput, Item craftingInput, Item... stonecutterInputs) {
                slab(RecipeCategory.BUILDING_BLOCKS, craftingOutput, craftingInput);
                stonecuttingRecipes(2, craftingOutput, stonecutterInputs);
            }
            void chiseledRecipes(Item craftingOutput, Item craftingInput, Item... stonecutterInputs) {
                shaped(RecipeCategory.BUILDING_BLOCKS, craftingOutput, 2).pattern("#").pattern("#").define('#', craftingInput).unlockedBy(getHasName(craftingInput), has(craftingInput)).save(output);
                stonecuttingRecipes(craftingOutput, stonecutterInputs);
            }
            void stonecuttingRecipes(int count, Item output, Item... inputs) {
                for (Item input : inputs) stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, output, input, count);
            }
            void stonecuttingRecipes(Item output, Item... inputs) {
                stonecuttingRecipes(1, output, inputs);
            }

            @Override
            public void buildRecipes() {
                brickRecipes(Items.STONE_BRICKS, ChiseledItems.POLISHED_STONE, Items.STONE, ChiseledItems.POLISHED_STONE);
                stonecuttingRecipes(Items.STONE_BRICK_STAIRS, ChiseledItems.POLISHED_STONE);
                stonecuttingRecipes(2, Items.STONE_BRICK_SLAB, ChiseledItems.POLISHED_STONE);
                stonecuttingRecipes(Items.STONE_BRICK_WALL, ChiseledItems.POLISHED_STONE);
                brickRecipes(Items.PACKED_ICE_BRICKS, ChiseledItems.POLISHED_PACKED_ICE, Items.PACKED_ICE, ChiseledItems.POLISHED_PACKED_ICE);
                stonecuttingRecipes(Items.PACKED_ICE_BRICK_STAIRS, ChiseledItems.POLISHED_PACKED_ICE);
                stonecuttingRecipes(2, Items.PACKED_ICE_BRICK_SLAB, ChiseledItems.POLISHED_PACKED_ICE);
                stonecuttingRecipes(Items.PACKED_ICE_BRICK_WALL, ChiseledItems.POLISHED_PACKED_ICE);
                shaped(RecipeCategory.BUILDING_BLOCKS, Items.SNOW, 4).define('#', Items.SNOW_BLOCK).pattern("##").unlockedBy(getHasName(Items.SNOW_BLOCK), has(Items.SNOW_BLOCK)).save(output);
                shaped(RecipeCategory.BUILDING_BLOCKS, Blocks.DARK_PRISMARINE, 2).define('S', Items.PRISMARINE_SHARD).define('I', Items.DYE.black()).pattern("SSS").pattern("SIS").pattern("SSS").unlockedBy(getHasName(Items.PRISMARINE_SHARD), has(Items.PRISMARINE_SHARD)).save(this.output);
                chiseledRecipes(Items.CHISELED_POLISHED_BLACKSTONE, Items.POLISHED_BLACKSTONE_BRICK_SLAB, Items.BLACKSTONE, Items.POLISHED_BLACKSTONE, Items.POLISHED_BLACKSTONE_BRICKS);
                brickRecipes(Items.END_STONE_BRICKS, ChiseledItems.POLISHED_END_STONE, Items.END_STONE, ChiseledItems.POLISHED_END_STONE);
                stonecuttingRecipes(Items.END_STONE_BRICK_STAIRS, ChiseledItems.POLISHED_END_STONE);
                stonecuttingRecipes(2, Items.END_STONE_BRICK_SLAB, ChiseledItems.POLISHED_END_STONE);
                stonecuttingRecipes(Items.END_STONE_BRICK_WALL, ChiseledItems.POLISHED_END_STONE);
                stairRecipes(Items.PURPUR_STAIRS, Items.PURPUR_BLOCK, Items.PURPUR_BLOCK);
                slabRecipes(Items.PURPUR_SLAB, Items.PURPUR_BLOCK, Items.PURPUR_BLOCK);
                stairRecipes(Items.QUARTZ_STAIRS, Items.QUARTZ_BLOCK, Items.QUARTZ_BLOCK);
                slabRecipes(Items.QUARTZ_SLAB, Items.QUARTZ_BLOCK, Items.QUARTZ_BLOCK);
            }
        };
    }
    @Override
    protected @NonNull Identifier getRecipeIdentifier(Identifier identifier) {
        return Identifier.withDefaultNamespace(identifier.getPath());
    }
}
