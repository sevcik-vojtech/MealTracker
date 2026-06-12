package cz.cvut.fit.sevcivo2.and_semestral_project.features.meal.data.api

import cz.cvut.fit.sevcivo2.and_semestral_project.core.data.api.ApiClient
import cz.cvut.fit.sevcivo2.and_semestral_project.features.meal.domain.Meal
import io.ktor.http.HttpMethod

// Data within the client are not expected to change frequently
// so not returning a flow is ok
class MealRemoteDataSource(private val apiClient: ApiClient) {
  suspend fun getMeals(): List<Meal> {
    val response = apiClient.request<MealResponse>(
      endpoint = "complexSearch?query=burger&number=5&" +
                 "addRecipeNutrition=true&apiKey=301fcb6ac44445d4b9fffa7dbba92107",
      method = HttpMethod.Get,
    )
    return response.results.map { apiMeal ->
      Meal(
        id = apiMeal.id,
        name = apiMeal.name,
        calories = apiMeal.calories,
        fiber = apiMeal.fiber,
        alcohol = apiMeal.alcohol,
        protein = apiMeal.protein,
        sugar = apiMeal.sugar,
        fat = apiMeal.fat,
        image = apiMeal.image
      )
    }
  }

}