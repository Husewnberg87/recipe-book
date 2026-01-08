package com.example.finalproject.model

class VegetarianRecipe(
    name: String,
    ingredients: List<Ingredient>,
    instructions: String
) : Recipe(name, ingredients, instructions) {

    override fun getRecipeType(): RecipeType {
        return RecipeType.VEGETARIAN
    }
}