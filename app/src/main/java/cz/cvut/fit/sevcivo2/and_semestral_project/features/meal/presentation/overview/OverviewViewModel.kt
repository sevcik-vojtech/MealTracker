package cz.cvut.fit.sevcivo2.and_semestral_project.features.meal.presentation.overview

import android.util.Log
import androidx.lifecycle.ViewModel
import cz.cvut.fit.sevcivo2.and_semestral_project.features.meal.data.MealRepository
import cz.cvut.fit.sevcivo2.and_semestral_project.features.meal.domain.Meal
import cz.cvut.fit.sevcivo2.and_semestral_project.features.meal.presentation.add.AddScreenState
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

class OverviewViewModel() : ViewModel() {
  private val _screenStateStream = MutableStateFlow<OverviewScreenState>(OverviewScreenState.Empty)
  val screenStateStream get() = _screenStateStream.asStateFlow()

  fun addMeal(meal: Meal) {
    Log.d("addMeal_called", "")
    _screenStateStream.update { currentState ->
      when (currentState) {
        is OverviewScreenState.Content -> {
          val updatedList = currentState.meals + meal
          Log.d("addMeal_called_meal_count:", updatedList.size.toString())
          OverviewScreenState.Content(updatedList)
        }
        else -> {
          OverviewScreenState.Content(listOf(meal))
        }
      }
    }
  }
}

sealed interface OverviewScreenState{
  data class Content(val meals: List<Meal>) : OverviewScreenState
  data object Empty : OverviewScreenState
  data object Error : OverviewScreenState
}