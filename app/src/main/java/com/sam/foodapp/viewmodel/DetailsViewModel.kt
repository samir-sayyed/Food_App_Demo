package com.sam.foodapp.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.sam.foodapp.model.Meal
import com.sam.foodapp.repository.MealRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class DetailsViewModel : ViewModel() {
    private val repository = MealRepository()

    private val _meal = MutableStateFlow<Meal?>(null)
    val meal: StateFlow<Meal?> = _meal

    fun loadMealDetails(id: String) {
        viewModelScope.launch {
            _meal.value = repository.getMealDetails(id)
        }
    }
}

