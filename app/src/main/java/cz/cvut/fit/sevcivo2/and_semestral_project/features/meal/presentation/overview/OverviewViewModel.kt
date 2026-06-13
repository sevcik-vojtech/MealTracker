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

  fun removeMeal(indexToRemove: Int) {
    if(_screenStateStream.value is OverviewScreenState.Content &&
       (_screenStateStream.value as OverviewScreenState.Content).meals.isEmpty()){
      _screenStateStream.update { OverviewScreenState.Empty }
    }
    else if(_screenStateStream.value is OverviewScreenState.Content){
      _screenStateStream.update{
        OverviewScreenState.Content(
          (_screenStateStream.value as OverviewScreenState.Content).meals
            .filterIndexed { index, _ -> index != indexToRemove }
        )
      }
    }
  }

  fun resetState() {
    _screenStateStream.update { OverviewScreenState.Empty }
  }

  fun getTotalCalories() : Double {
    if(_screenStateStream.value is OverviewScreenState.Content){
      return (_screenStateStream.value as OverviewScreenState.Content).meals
        .sumOf{ it.calories }
    }
    return 0.0
  }

  fun getTotalFiber() : Double {
    if(_screenStateStream.value is OverviewScreenState.Content){
      return (_screenStateStream.value as OverviewScreenState.Content).meals
        .sumOf{ it.fiber }
    }
    return 0.0
  }

  fun getTotalAlcohol() : Double {
    if(_screenStateStream.value is OverviewScreenState.Content){
      return (_screenStateStream.value as OverviewScreenState.Content).meals
        .sumOf{ it.alcohol }
    }
    return 0.0
  }

  fun getTotalProtein() : Double {
    if(_screenStateStream.value is OverviewScreenState.Content){
      return (_screenStateStream.value as OverviewScreenState.Content).meals
        .sumOf{ it.protein }
    }
    return 0.0
  }

  fun getTotalSugar() : Double {
    if(_screenStateStream.value is OverviewScreenState.Content){
      return (_screenStateStream.value as OverviewScreenState.Content).meals
        .sumOf{ it.sugar }
    }
    return 0.0
  }

  fun getTotalFat() : Double {
    if(_screenStateStream.value is OverviewScreenState.Content){
      return (_screenStateStream.value as OverviewScreenState.Content).meals
        .sumOf{ it.fat }
    }
    return 0.0
  }
}

sealed interface OverviewScreenState{
  data class Content(val meals: List<Meal>) : OverviewScreenState
  data object Empty : OverviewScreenState
  data object Error : OverviewScreenState
}