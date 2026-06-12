package cz.cvut.fit.sevcivo2.and_semestral_project.features.meal.data.db

import cz.cvut.fit.sevcivo2.and_semestral_project.features.meal.domain.Meal
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class MealLocalDataSource(private val mealDao: MealDAO) {
  fun getMealsStream(): Flow<List<Meal>> = mealDao.getMealsStream()
    .map{ dbMeals -> dbMeals.map { it.toDomain() } }

  private fun DbMeal.toDomain(): Meal {
    return Meal(
      id = id,
      name = name,
      calories = calories,
      fiber = fiber,
      alcohol = alcohol,
      protein = protein,
      sugar = sugar,
      fat = fat,
      image = image
    )
  }

  suspend fun getMeal(id: Long): Meal? = mealDao.getMeal(id)?.toDomain()

  suspend fun insert(meals: List<Meal>) {
    val dbMeals = meals.map { meal ->
      DbMeal(
        id = meal.id,
        name = meal.name,
        calories = meal.calories,
        fiber = meal.fiber,
        alcohol = meal.alcohol,
        protein = meal.protein,
        sugar = meal.sugar,
        fat = meal.fat,
        image = meal.image
      )
    }
    mealDao.insert(dbMeals)
  }

  suspend fun deleteAll() {
    mealDao.deleteAll()
  }
}











