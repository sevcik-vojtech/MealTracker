package cz.cvut.fit.sevcivo2.and_semestral_project.features.meal.data

import cz.cvut.fit.sevcivo2.and_semestral_project.features.meal.domain.Meal

data class MealResult(
  val meals: ArrayList<Meal>,
  val isSuccess: Boolean,
  )
