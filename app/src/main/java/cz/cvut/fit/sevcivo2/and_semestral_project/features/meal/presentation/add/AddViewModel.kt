package cz.cvut.fit.sevcivo2.and_semestral_project.features.meal.presentation.add

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import cz.cvut.fit.sevcivo2.and_semestral_project.features.meal.data.MealRepository
import cz.cvut.fit.sevcivo2.and_semestral_project.features.meal.domain.Meal
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class AddViewModel(private val repository: MealRepository) : ViewModel() {
  private val _screenStateStream = MutableStateFlow<AddScreenState>(AddScreenState.Loading(query = ""))
  val screenStateStream get() = _screenStateStream.asStateFlow()

  private var cachedMeals = listOf<Meal>()

  init {
    viewModelScope.launch {
      // TODO should only get meals fitting the diet criteria?
      val results = repository.getMealsMock()
      //Log.d("NUMBER_OF_MEALS:", results.meals.size.toString())
      if(results.isSuccess){
        cachedMeals = results.meals
        _screenStateStream.value = AddScreenState.Empty(
          query = "",
          recommended = filterMealsByNutrients(
            results.meals,
            1000000,
            1000000,
            1000000,
            10000000,
            10000000,
            10000000
          )
        )
      }
      else{
        _screenStateStream.value = AddScreenState.Error(query = "")
      }
    }
  }

  fun filterMealsByNutrients(
    meals: List<Meal>,
    maxCalories: Int,
    maxFiber: Int,
    maxAlcohol: Int,
    maxProtein: Int,
    maxSugar: Int,
    maxFat: Int
  ): List<Meal> {
    return meals.filter { meal ->
      meal.calories < maxCalories &&
              meal.fiber < maxFiber &&
              meal.alcohol < maxAlcohol &&
              meal.protein < maxProtein &&
              meal.sugar < maxSugar &&
              meal.fat < maxFat
    }
  }

  fun filterMealsByName(query: String) : List<Meal> {
    return cachedMeals.filter {
      it.name.contains(query, ignoreCase = true)
    }
  }

  fun searchMeals(query: String){
    if(query.isBlank()){
      clearText()
    }
    else{
      _screenStateStream.update {
        AddScreenState.Content(query, filterMealsByName(query))
      }
    }
  }

  fun clearText() {
    _screenStateStream.update { AddScreenState.Empty(
      query = "",
      recommended = filterMealsByNutrients(
        cachedMeals,
        1000,
        1000,
        0,
        1000,
        1000,
        1000)) }
  }
}

sealed interface AddScreenState {
  val query: String
  data class Loading(
    override val query: String
  ) : AddScreenState
  data class Content(
    override val query: String,
    val meals: List<Meal>
  ) : AddScreenState

  data class Empty(
    override val query: String,
    val recommended: List<Meal>,
  ) : AddScreenState
  data class Error(
    override val query: String
  ) : AddScreenState
}