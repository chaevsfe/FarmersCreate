package de.chefexperte.farmersCreate;

import com.google.common.collect.MapMaker;
import net.minecraft.world.item.crafting.Recipe;
import vectorwing.farmersdelight.common.crafting.CuttingBoardRecipe;

import java.util.Collections;
import java.util.Map;
import java.util.Set;

public final class GeneratedRecipes {

    private static final int CRAFTING_SLOTS = 9;
    private static final Map<Recipe<?>, CuttingBoardRecipe> cutting = new MapMaker().weakKeys().makeMap();
    private static final Set<Recipe<?>> servedMeals = Collections.newSetFromMap(new MapMaker().weakKeys().makeMap());

    private GeneratedRecipes() {
    }

    public static void addCutting(Recipe<?> recipe, CuttingBoardRecipe source) {
        cutting.put(recipe, source);
    }

    public static CuttingBoardRecipe cuttingSource(Recipe<?> recipe) {
        return recipe == null ? null : cutting.get(recipe);
    }

    public static boolean isCutting(Recipe<?> recipe) {
        return cuttingSource(recipe) != null;
    }

    public static void addServedMeal(Recipe<?> recipe) {
        servedMeals.add(recipe);
    }

    public static int rank(Recipe<?> recipe, int ingredients) {
        return servedMeals.contains(recipe) ? ingredients + CRAFTING_SLOTS : ingredients;
    }
}
