package com.example.finalproject.model

class VegetarianRecipe(
    name: String,
    ingredients: List<String>,
    instructions: String
) : Recipe(name, ingredients, instructions) {

    override fun getRecipeType(): String {
        return "Vegetarian"
    }
}