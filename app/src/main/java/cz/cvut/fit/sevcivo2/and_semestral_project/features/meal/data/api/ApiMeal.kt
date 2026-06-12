package cz.cvut.fit.sevcivo2.and_semestral_project.features.meal.data.api

import kotlinx.serialization.Serializable

@Serializable
data class ApiMeal(
  val id: Long,
  val name: String,
  val calories: Double,
  val fiber: Double,
  val alcohol: Double,
  val protein: Double,
  val sugar: Double,
  val fat: Double,
  val image: String
)
