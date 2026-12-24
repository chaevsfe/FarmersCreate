package de.chefexperte.farmersCreate.mixin;

import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import com.zurrtum.create.content.kinetics.mixer.MixingRecipe;
import de.chefexperte.farmersCreate.GeneratedRecipes;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(MixingRecipe.class)
public class MixingRecipeMixin {

    @ModifyReturnValue(method = "getIngredientSize()I", at = @At("RETURN"))
    private int farmerscreate$rankMealsAboveCrafting(int size) {
        return GeneratedRecipes.rank((MixingRecipe) (Object) this, size);
    }
}
