package com.example.finalproject.util

import com.example.cookingapp.model.BakingRecipe
import com.example.cookingapp.model.NonVegetarianRecipe
import com.example.cookingapp.model.Recipe
import com.example.cookingapp.model.VegetarianRecipe
import com.example.finalproject.model.NonVegetarianRecipe
import com.example.finalproject.model.Recipe
import com.example.finalproject.model.VegetarianRecipe

object SampleData {

    fun getInitialRecipes(): List<Recipe> {
        return listOf(
            VegetarianRecipe(
                name = "Vegetable Soup",
                ingredients = listOf("Carrot", "Potato", "Onion"),
                instructions = "Boil all vegetables until soft."
            ),

            VegetarianRecipe(
                name = "Lentil Soup",
                ingredients = listOf("Lentils", "Onion", "Carrot", "Garlic", "Salt"),
                instructions = "Boil lentils with vegetables until soft, then simmer and season."
            ),

            NonVegetarianRecipe(
                name = "Chicken Fry",
                ingredients = listOf("Chicken", "Salt", "Oil"),
                instructions = "Fry chicken in oil until golden."
            ),
            BakingRecipe(
                name = "Chocolate Cake",
                ingredients = listOf("Flour", "Sugar", "Cocoa"),
                instructions = "Mix ingredients and bake.",
                ovenTemp = 180.0,
                bakeTime = 45.0
            ),
            BakingRecipe(
                name = "Vanilla Cake",
                ingredients = listOf("Flour", "Sugar", "Vanilla"),
                instructions = "Mix ingredients and bake until golden.",
                ovenTemp = 170.0,
                bakeTime = 40.0
            )
        )
    }
}