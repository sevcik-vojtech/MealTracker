package cz.cvut.fit.sevcivo2.and_semestral_project.features.meal.data.db

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface MealDAO {
  @Query("SELECT * FROM Meal")
  fun getMealsStream(): Flow<List<DbMeal>>

  @Query("SELECT * FROM Meal WHERE id = :id")
  suspend fun getMeal(id: Long): DbMeal?

  @Insert
  suspend fun insert(meals: List<DbMeal>)

  @Query("DELETE FROM Meal")
  suspend fun deleteAll()
}