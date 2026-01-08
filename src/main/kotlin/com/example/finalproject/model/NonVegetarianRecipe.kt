package com.example.finalproject.model

class NonVegetarianRecipe(
    name: String,
    ingredients: List<Ingredient>,
    instructions: String
) : Recipe(name, ingredients, instructions) {

    override fun getRecipeType(): RecipeType {
        return RecipeType.NON_VEGETARIAN
    }
}