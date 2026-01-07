package com.example.finalproject.model

abstract class Recipe(
    private var name: String,
    private var ingredients: List<String>,
    private var instructions: String
) {

    // Getters
    fun getName(): String {
        return name
    }

    fun getIngredients(): List<String> {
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

    fun setIngredients(ingredients: List<String>) {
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
    abstract fun getRecipeType(): String
}
