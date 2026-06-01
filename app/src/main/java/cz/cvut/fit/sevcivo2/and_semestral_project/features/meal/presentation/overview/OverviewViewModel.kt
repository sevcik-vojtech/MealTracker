package cz.cvut.fit.sevcivo2.and_semestral_project.features.meal.presentation.overview

import androidx.lifecycle.ViewModel
import cz.cvut.fit.sevcivo2.and_semestral_project.features.meal.data.MealRepository
import cz.cvut.fit.sevcivo2.and_semestral_project.features.meal.domain.Meal
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow

class OverviewViewModel(
  private val mealRepository: MealRepository,
) : ViewModel() {
  private val _screenStateStream = MutableStateFlow<OverviewScreenState>(OverviewScreenState.Empty)
  val screenStateStream get() = _screenStateStream.asStateFlow()
}

sealed interface OverviewScreenState{
  data class Content(val meals: ArrayList<Meal>) : OverviewScreenState
  data object Empty : OverviewScreenState
  data object Error : OverviewScreenState
}