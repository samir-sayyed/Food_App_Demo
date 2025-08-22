package com.sam.foodapp.model

// Data classes for TheMealDB API response

data class Meal(
    val idMeal: String,
    val strMeal: String,
    val strMealThumb: String?,
    val strInstructions: String?
)

data class MealsResponse(
    val meals: List<Meal>?
)

