package com.example.finalproject.ui

import com.example.finalproject.model.BakingRecipe
import com.example.finalproject.model.CookingMethod
import com.example.finalproject.model.NonVegetarianRecipe
import com.example.finalproject.model.Recipe
import com.example.finalproject.model.VegetarianRecipe
import com.example.finalproject.service.RecipeSearch
import com.example.finalproject.util.Constants
import com.example.finalproject.util.SampleData


class Menu {

    private val recipeSearch = RecipeSearch()

    init {

        SampleData.getInitialRecipes().forEach {
            recipeSearch.addRecipe(it)
        }
    }

    fun start() {
        while (true) {
            printMenu()
            val choice = readChoice()

            when (choice) {
                Constants.MENU_VIEW_ALL -> viewAllRecipes()
                Constants.MENU_SEARCH_NAME -> searchByName()
                Constants.MENU_SEARCH_INGREDIENT -> searchByIngredient()
                Constants.MENU_NEW_RECIPE -> addNewRecipe()
                Constants.MENU_EXIT -> {
                    println(Constants.EXIT_MESSAGE)
                    return
                }
                else -> println(Constants.INVALID_OPTION)
            }
        }
    }

    private fun printMenu() {
        println(Constants.MENU_TITLE)
        println("${Constants.MENU_VIEW_ALL}. View all recipes")
        println("${Constants.MENU_SEARCH_NAME}. Search by name")
        println("${Constants.MENU_SEARCH_INGREDIENT}. Search by ingredient")
        println("${Constants.MENU_NEW_RECIPE}. Add new recipe")
        println("${Constants.MENU_EXIT}. Exit")
        print("Select an option: ")
    }

    private fun readChoice(): Int {
        return try {
            readLine()?.toInt() ?: -1
        } catch (e: NumberFormatException) {
            -1
        }
    }


    private fun viewAllRecipes() {
        val recipes = recipeSearch.getAllRecipes()
        if (recipes.isEmpty()) {
            println(Constants.NO_RECIPES)
            return
        }
        recipes.forEach { printRecipe(it) }
    }

    private fun searchByName() {
        print("Enter recipe name: ")
        val name = readLine()?.trim()

        if (name.isNullOrEmpty()) {
            println(Constants.EMPTY_NAME)
            return
        }

        val results = recipeSearch.searchByName(name)
        displayResults(results)
    }

    private fun searchByIngredient() {
        print("Enter ingredient: ")
        val ingredient = readLine()?.trim()

        if (ingredient.isNullOrEmpty()) {
            println(Constants.EMPTY_INGREDIENT)
            return
        }

        val results = recipeSearch.searchByIngredient(ingredient)
        displayResults(results)
    }

    private fun displayResults(results: List<Recipe>) {
        if (results.isEmpty()) {
            println(Constants.NO_RESULTS)
            return
        }
        results.forEach { printRecipe(it) }
    }

    private fun printRecipe(recipe: Recipe) {
        println("\n------------------------")
        println("Name: ${recipe.getName()}")
        println("Type: ${recipe.getRecipeType()}")
        println("Ingredients: ${recipe.getIngredients().joinToString(", ")}")
        println("Instructions: ${recipe.getInstructions()}")
        if (recipe is CookingMethod) {
            println("Cooking Time: ${recipe.getCookingTime()} minutes")
        }
    }


    private fun addNewRecipe() {
        println("\n=== Add New Recipe ===")


        val type = readRecipeType() ?: return


        print("Enter recipe name: ")
        val name = readLine()?.trim()
        if (name.isNullOrEmpty()) {
            println(Constants.EMPTY_NAME)
            return
        }


        print("Enter ingredients (comma separated): ")
        val ingredientsInput = readLine()?.trim()
        if (ingredientsInput.isNullOrEmpty()) {
            println(Constants.EMPTY_INGREDIENT)
            return
        }
        val ingredients = ingredientsInput.split(",").map { it.trim() }.filter { it.isNotEmpty() }


        print("Enter instructions: ")
        val instructions = readLine()?.trim()
        if (instructions.isNullOrEmpty()) {
            println("Instructions cannot be empty.")
            return
        }


        val newRecipe: Recipe = if (type.lowercase() == "baking") {
            val ovenTemp = readDouble("Enter oven temperature: ") ?: return
            val bakeTime = readDouble("Enter bake time (minutes): ") ?: return
            BakingRecipe(name, ingredients, instructions, ovenTemp, bakeTime)
        } else if (type.lowercase() == "veg") {
            VegetarianRecipe(name, ingredients, instructions)
        } else {
            NonVegetarianRecipe(name, ingredients, instructions)
        }

        recipeSearch.addRecipe(newRecipe)
        println("Recipe added successfully!")
    }

    private fun readRecipeType(): String? {
        print("Enter recipe type (veg / non-veg / baking): ")
        val type = readLine()?.trim()
        if (type.isNullOrEmpty() || (type.lowercase() !in listOf("veg", "non-veg", "baking"))) {
            println("Invalid recipe type.")
            return null
        }
        return type
    }

    private fun readDouble(prompt: String): Double? {
        print(prompt)
        val input = readLine()?.trim()
        return try {
            input?.toDouble()
        } catch (e: NumberFormatException) {
            println("Invalid number.")
            null
        }
    }
}