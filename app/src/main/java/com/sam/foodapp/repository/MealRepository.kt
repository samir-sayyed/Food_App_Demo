package com.sam.foodapp.repository

import com.sam.foodapp.model.Meal
import com.sam.foodapp.network.RetrofitClient

class MealRepository {
    private val api = RetrofitClient.apiService

    suspend fun searchMeals(query: String): List<Meal>? {
        val response = api.searchMeals(query)
        return response.body()?.meals
    }

    suspend fun getMealDetails(id: String): Meal? {
        val response = api.getMealDetails(id)
        return response.body()?.meals?.firstOrNull()
    }
}

