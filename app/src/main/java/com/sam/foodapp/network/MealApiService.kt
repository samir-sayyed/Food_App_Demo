package com.sam.foodapp.network

import com.sam.foodapp.model.MealsResponse
import retrofit2.Response
import retrofit2.http.GET
import retrofit2.http.Query

interface MealApiService {
    // Search meals by name
    @GET("search.php")
    suspend fun searchMeals(@Query("s") query: String): Response<MealsResponse>

    // Get meal details by ID
    @GET("lookup.php")
    suspend fun getMealDetails(@Query("i") id: String): Response<MealsResponse>
}

