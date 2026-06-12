package cz.cvut.fit.sevcivo2.and_semestral_project.features.meal.data

import cz.cvut.fit.sevcivo2.and_semestral_project.features.meal.domain.Meal

class MealRepository {
  // Nutrient values in mock got from AI
  suspend fun getMealsMock() : MealResult{
    return MealResult(
      arrayListOf(
        Meal(0, "Eggs on toast", 320.0, 2.0, 0.0, 18.0, 3.0, 12.0, "image"),
        Meal(1, "Pho", 650.0, 3.0, 0.0, 35.0, 4.0, 15.0, "image"),
        Meal(2, "Yogurt with granola", 410.0, 4.0, 0.0, 16.0, 22.0, 12.0, "image"),
        Meal(3, "Leftover salad with chicken", 450.0, 4.0, 0.0, 32.0, 5.0, 25.0, "image"),
        Meal(4, "Bier", 210.0, 0.0, 20.0, 12.0, 0.0, 0.0, "image"),
      ),
      true)
  }


}