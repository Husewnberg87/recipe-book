package com.example.finalproject.service

import com.example.finalproject.model.Recipe



class RecipeSearch {

    private val recipes: MutableList<Recipe> = mutableListOf()

    fun addRecipe(recipe: Recipe) {
        recipes.add(recipe)
    }

    fun getAllRecipes(): List<Recipe> {
        return recipes
    }

    fun searchByName(name: String): List<Recipe> {
        return recipes.filter {
            it.getName().contains(name, ignoreCase = true)
        }
    }

    fun searchByIngredient(ingredient: String): List<Recipe> {
        return recipes.filter { recipe ->
            recipe.getIngredients().any {
                it.name.contains(ingredient, ignoreCase = true)
            }
        }
    }
}