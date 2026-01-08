package com.example.finalproject.model

abstract class Recipe(
    private var name: String,
    private var ingredients: List<Ingredient>,
    private var instructions: String
) {

    // Getters
    fun getName(): String {
        return name
    }

    fun getIngredients(): List<Ingredient> {
        return ingredients
    }

    fun getInstructions(): String {
        return instructions
    }

    // Setters
    fun setName(name: String) {
        if (name.isNotBlank()) {
            this.name = name
        }
    }

    fun setIngredients(ingredients: List<Ingredient>) {
        if (ingredients.isNotEmpty()) {
            this.ingredients = ingredients
        }
    }

    fun setInstructions(instructions: String) {
        if (instructions.isNotBlank()) {
            this.instructions = instructions
        }
    }
    // will be implemented later
    abstract fun getRecipeType(): RecipeType
}
