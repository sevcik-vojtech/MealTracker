package cz.cvut.fit.sevcivo2.and_semestral_project.features.meal.data

import cz.cvut.fit.sevcivo2.and_semestral_project.features.meal.domain.Meal

class MealRepository {
  suspend fun getMeals() : MealResult{
    // TODO
    return MealResult(arrayListOf(), false)
  }
}