package cz.cvut.fit.sevcivo2.and_semestral_project.features.meal.data.api

import kotlinx.serialization.Serializable

@Serializable
data class MealResponse(val results: List<ApiMeal>)
