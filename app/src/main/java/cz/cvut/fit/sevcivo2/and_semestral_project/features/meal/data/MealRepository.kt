package cz.cvut.fit.sevcivo2.and_semestral_project.features.meal.data

import cz.cvut.fit.sevcivo2.and_semestral_project.features.meal.domain.Meal

class MealRepository {
  // MockUp
  suspend fun getMealsMock() : MealResult{
    return MealResult(
      arrayListOf(
        Meal(0, "Eggs on toast", 350, 25, 0, 100, 5, 70, "image"),
        Meal(0, "Pho", 600, 125, 0, 200, 5, 170, "image"),
        Meal(0, "Yogurt with granola", 50, 5, 0, 10, 15, 20, "image"),
        Meal(0, "Leftover salad", 150, 225, 0, 10, 5, 15, "image"),
        Meal(0, "EINE MILLIONEN BIER", 400, 0, 500, 5, 5, 0, "image"),
      ),
      false)
  }


}