package cz.cvut.fit.sevcivo2.and_semestral_project.features.meal.data.db

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "Meal")
data class DbMeal(
  @PrimaryKey val id: Long,
  val name: String,
  val calories: Double,
  val fiber: Double,
  val alcohol: Double,
  val protein: Double,
  val sugar: Double,
  val fat: Double,
  val image: String
)
