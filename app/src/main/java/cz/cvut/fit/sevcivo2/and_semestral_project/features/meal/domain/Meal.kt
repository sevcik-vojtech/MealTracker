package cz.cvut.fit.sevcivo2.and_semestral_project.features.meal.domain

import kotlinx.serialization.Serializable
import androidx.room.Entity

@Entity
@Serializable
data class Meal(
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
