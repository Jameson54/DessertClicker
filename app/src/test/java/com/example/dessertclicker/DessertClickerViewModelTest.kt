package com.example.dessertclicker

import com.example.dessertclicker.data.Datasource
import org.junit.Assert.assertEquals
import org.junit.Test

class DessertClickerViewModelTest {

    @Test
    fun dessertClickerViewModel_InitialState_CorrectDefaults() {
        val state = DessertClickerViewModel().uiState.value

        assertEquals(0, state.revenue)
        assertEquals(0, state.dessertsSold)
        assertEquals(0, state.currentDessertIndex)
        assertEquals(Datasource.dessertList.first(), state.currentDessert)
    }

    @Test
    fun dessertClickerViewModel_DessertClicked_RevenueAndSoldIncremented() {
        val viewModel = DessertClickerViewModel()

        viewModel.onDessertClicked()

        val state = viewModel.uiState.value
        assertEquals(5, state.revenue)
        assertEquals(1, state.dessertsSold)
        assertEquals(Datasource.dessertList.first(), state.currentDessert)
    }

    @Test
    fun dessertClickerViewModel_FiveDessertsClicked_NextDessertShown() {
        val viewModel = DessertClickerViewModel()

        repeat(5) { viewModel.onDessertClicked() }

        val state = viewModel.uiState.value

        assertEquals(25, state.revenue)
        assertEquals(5, state.dessertsSold)

        assertEquals(Datasource.dessertList[1], state.currentDessert)
    }

    @Test
    fun determineDessertToShow_ZeroSold_ReturnsFirstDessert() {
        assertEquals(
            Datasource.dessertList.first(),
            determineDessertToShow(Datasource.dessertList, 0)
        )
    }

    @Test
    fun determineDessertToShow_BoundaryValue_ReturnsDessertForExactAmount() {

        assertEquals(
            Datasource.dessertList[2],
            determineDessertToShow(Datasource.dessertList, 20)
        )
    }
}
