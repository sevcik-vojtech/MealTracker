package cz.cvut.fit.sevcivo2.and_semestral_project.features.meal.data

import cz.cvut.fit.sevcivo2.and_semestral_project.features.meal.domain.Meal

class MealRepository {
  suspend fun getMealsMock() : MealResult{
    return MealResult(
      arrayListOf(
        Meal(0, "Eggs on toast", 350.0, 25.0, 0.0, 100.0, 5.0, 70.0, "image"),
        Meal(1, "Pho", 600.0, 125.0, 0.0, 200.0, 5.0, 170.0, "image"),
        Meal(2, "Yogurt with granola", 50.0, 5.0, 0.0, 10.0, 15.0, 20.0, "image"),
        Meal(3, "Leftover salad", 150.0, 225.0, 0.0, 10.0, 5.0, 15.0, "image"),
        Meal(4, "EINE MILLIONEN BIER", 400.0, 0.0, 500.0, 5.0, 5.0, 0.0, "image"),
      ),
      true)
  }


}