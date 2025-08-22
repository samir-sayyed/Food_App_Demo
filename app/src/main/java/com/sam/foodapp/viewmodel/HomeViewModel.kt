package com.sam.foodapp.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.sam.foodapp.model.Meal
import com.sam.foodapp.repository.MealRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class HomeViewModel : ViewModel() {
    private val repository = MealRepository()

    private val _meals = MutableStateFlow<List<Meal>>(emptyList())
    val meals: StateFlow<List<Meal>> = _meals

    private val _searchQuery = MutableStateFlow("")
    val searchQuery: StateFlow<String> = _searchQuery

    init {
        // Trigger initial search to load all meals
        searchMeals("")
    }

    fun onSearchQueryChange(query: String) {
        _searchQuery.value = query
        searchMeals(query)
    }

    private fun searchMeals(query: String) {
        viewModelScope.launch {
            val result = repository.searchMeals(query)
            _meals.value = result ?: emptyList()
        }
    }
}
