package com.example.finalproject.model
class BakingRecipe(
    name: String,
    ingredients: List<Ingredient>,
    instructions: String,
    private var ovenTemp: Double,
    private var bakeTime: Double
) : Recipe(name, ingredients, instructions), CookingMethod {

    override fun getCookingTime(): Double {
        return bakeTime
    }

    override fun getRecipeType(): RecipeType {
        return RecipeType.BAKING
    }

    fun getOvenTemp(): Double {
        return ovenTemp
    }

    fun setOvenTemp(temp: Double) {
        ovenTemp = temp
    }

    fun getBakeTime(): Double {
        return bakeTime
    }

    fun setBakeTime(time: Double) {
        bakeTime = time
    }
}