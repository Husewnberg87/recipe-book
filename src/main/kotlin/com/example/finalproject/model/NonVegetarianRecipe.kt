package com.example.finalproject.model

class NonVegetarianRecipe(
    name: String,
    ingredients: List<String>,
    instructions: String
) : Recipe(name, ingredients, instructions) {

    override fun getRecipeType(): String {
        return "Non-Vegetarian"
    }
}