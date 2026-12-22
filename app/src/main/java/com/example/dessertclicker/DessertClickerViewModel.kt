package com.example.dessertclicker

import androidx.lifecycle.ViewModel
import com.example.dessertclicker.data.Datasource
import com.example.dessertclicker.model.Dessert
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

data class DessertClickerUiState(
    val revenue: Int = 0,
    val dessertsSold: Int = 0,
    val currentDessertIndex: Int = 0,
    val desserts: List<Dessert> = Datasource.dessertList
) {

    val currentDessert: Dessert
        get() = desserts[currentDessertIndex]

    val currentDessertPrice: Int
        get() = currentDessert.price

    val currentDessertImageId: Int
        get() = currentDessert.imageId
}

fun determineDessertToShow(
    desserts: List<Dessert>,
    dessertsSold: Int
): Dessert {
    var dessertToShow = desserts.first()
    for (dessert in desserts) {
        if (dessertsSold >= dessert.startProductionAmount) {
            dessertToShow = dessert
        } else {

            break
        }
    }
    return dessertToShow
}

class DessertClickerViewModel : ViewModel() {

    private val _uiState = MutableStateFlow(DessertClickerUiState())

    val uiState: StateFlow<DessertClickerUiState> = _uiState.asStateFlow()

    fun onDessertClicked() {
        _uiState.update { state ->
            val updatedRevenue = state.revenue + state.currentDessertPrice
            val updatedDessertsSold = state.dessertsSold + 1
            val dessertToShow = determineDessertToShow(state.desserts, updatedDessertsSold)

            state.copy(
                revenue = updatedRevenue,
                dessertsSold = updatedDessertsSold,
                currentDessertIndex = state.desserts.indexOf(dessertToShow)
            )
        }
    }
}
