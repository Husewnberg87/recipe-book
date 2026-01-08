package com.example.finalproject.util


import com.example.finalproject.model.BakingRecipe
import com.example.finalproject.model.Ingredient
import com.example.finalproject.model.NonVegetarianRecipe
import com.example.finalproject.model.Recipe
import com.example.finalproject.model.VegetarianRecipe

object SampleData {

    fun getInitialRecipes(): List<Recipe> {
        return listOf(
            VegetarianRecipe(
                name = "Vegetable Soup",
                ingredients = listOf(
                    Ingredient("Carrot", "2 pieces"),
                    Ingredient("Potato", "3 pieces"),
                    Ingredient("Onion", "1 piece")
                ),
                instructions = "Boil all vegetables until soft."
            ),

            VegetarianRecipe(
                name = "Lentil Soup",
                ingredients = listOf(
                    Ingredient("Lentils", "1 cup"),
                    Ingredient("Onion", "1 piece"),
                    Ingredient("Carrot", "1 piece"),
                    Ingredient("Garlic", "2 cloves"),
                    Ingredient("Salt", "1 tsp")
                ),
                instructions = "Boil lentils with vegetables until soft, then simmer and season."
            ),

            NonVegetarianRecipe(
                name = "Chicken Fry",
                ingredients = listOf(
                    Ingredient("Chicken", "500g"),
                    Ingredient("Salt", "1 tsp"),
                    Ingredient("Oil", "2 tbsp")
                ),
                instructions = "Fry chicken in oil until golden."
            ),
            BakingRecipe(
                name = "Chocolate Cake",
                ingredients = listOf(
                    Ingredient("Flour", "2 cups"),
                    Ingredient("Sugar", "1 cup"),
                    Ingredient("Cocoa", "1/2 cup")
                ),
                instructions = "Mix ingredients and bake.",
                ovenTemp = 180.0,
                bakeTime = 45.0
            ),
            BakingRecipe(
                name = "Vanilla Cake",
                ingredients = listOf(
                    Ingredient("Flour", "2 cups"),
                    Ingredient("Sugar", "1 cup"),
                    Ingredient("Vanilla", "1 tsp")
                ),
                instructions = "Mix ingredients and bake until golden.",
                ovenTemp = 170.0,
                bakeTime = 40.0
            )
        )
    }
}