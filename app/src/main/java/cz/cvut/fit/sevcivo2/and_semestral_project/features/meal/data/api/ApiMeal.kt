package cz.cvut.fit.sevcivo2.and_semestral_project.features.meal.data.api

import kotlinx.serialization.Serializable

@Serializable
data class ApiMeal(
  val id: Long,
  val title: String,
  val image: String,
  val imageType: String,
  val nutrition: ApiNutrition
)

@Serializable
data class ApiNutrition(
  val nutrients: List<ApiNutrient>
)

@Serializable
data class ApiNutrient(
  val name: String,
  val amount: Double,
  val unit: String
)

