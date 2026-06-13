package cz.cvut.fit.sevcivo2.and_semestral_project.features.meal.data

import android.util.Log
import cz.cvut.fit.sevcivo2.and_semestral_project.features.meal.data.api.MealRemoteDataSource
import cz.cvut.fit.sevcivo2.and_semestral_project.features.meal.data.db.MealLocalDataSource
import cz.cvut.fit.sevcivo2.and_semestral_project.features.meal.domain.Meal
import kotlinx.coroutines.flow.first

class MealRepository(
  private val localDataSource: MealLocalDataSource,
  private val remoteDataSource: MealRemoteDataSource
) {
  // Nutrient values in mock got from AI
  fun getMealsMock() : MealResult{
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

  suspend fun getMeals(): MealResult {
    return try {
      val meals = localDataSource.getMealsStream().first()
      if(meals.size == 0){ // TODO need to improve this logic
        throw NoSuchElementException("Local database is empty") // Kulisarna
      }
      MealResult(meals, isSuccess = true)
    }
    catch (t: Throwable) {
      try {
        val meals = remoteDataSource.getMeals()
        localDataSource.deleteAll()
        localDataSource.insert(meals)
        MealResult(meals, isSuccess = true)
      }
      catch (t: Throwable) {
        MealResult(emptyList(), false)
      }
    }
  }

  suspend fun refreshMeals() {
    try {
      val meals = remoteDataSource.getMeals()
      localDataSource.deleteAll()
      localDataSource.insert(meals)
    }
    catch (t: Throwable) {
      // Do nothing
    }
  }

}