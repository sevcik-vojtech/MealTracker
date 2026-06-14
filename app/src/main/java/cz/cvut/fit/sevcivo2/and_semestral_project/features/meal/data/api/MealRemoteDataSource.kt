package cz.cvut.fit.sevcivo2.and_semestral_project.features.meal.data.api

import cz.cvut.fit.sevcivo2.and_semestral_project.core.data.api.ApiClient
import cz.cvut.fit.sevcivo2.and_semestral_project.features.meal.domain.Meal
import io.ktor.http.HttpMethod

// Data within the client are not expected to change frequently
// so not returning a flow is ok
class MealRemoteDataSource(private val apiClient: ApiClient) {
  suspend fun getMeals(): List<Meal> {
    val response = apiClient.request<MealResponse>(
      endpoint = "recipes/complexSearch?query=&number=20&" +
                 "addRecipeNutrition=true&apiKey=301fcb6ac44445d4b9fffa7dbba92107",
      method = HttpMethod.Get,
    )
    return response.results.map { apiMeal ->
      parseApiMealToMeal(
        apiMeal.id,
        apiMeal.title,
        apiMeal.nutrition.nutrients,
        apiMeal.image
      )
    }
  }

  private fun parseApiMealToMeal(
    id: Long,
    name: String,
    nutrients: List<ApiNutrient>,
    image: String
  ) : Meal {
    var calories = 0.0
    var fiber = 0.0
    var alcohol = 0.0
    var protein = 0.0
    var sugar = 0.0
    var fat = 0.0

    nutrients.forEach { nutrient ->
      if(nutrient.name == "Calories"){
        calories = nutrient.amount
      }
      if(nutrient.name == "Fiber"){
        fiber = nutrient.amount
      }
      if(nutrient.name == "Alcohol"){
        alcohol = nutrient.amount
      }
      if(nutrient.name == "Protein"){
        protein = nutrient.amount
      }
      if(nutrient.name == "Carbohydrates"){
        sugar = nutrient.amount
      }
      if(nutrient.name == "Fat"){
        fat = nutrient.amount
      }
    }

    return Meal(id, name, calories, fiber, alcohol, protein, sugar, fat, image)
  }

}