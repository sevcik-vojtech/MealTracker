package cz.cvut.fit.sevcivo2.and_semestral_project.core.data.db

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import cz.cvut.fit.sevcivo2.and_semestral_project.features.meal.data.db.DbMeal
import cz.cvut.fit.sevcivo2.and_semestral_project.features.meal.data.db.MealDAO

@Database(version = 1, entities = [DbMeal::class])
abstract class MealDatabase : RoomDatabase() {

  abstract fun mealDao(): MealDAO

  companion object {
    fun newInstance(context: Context): MealDatabase {
      return Room.databaseBuilder(
        context,
        MealDatabase::class.java, "meal.db"
      )
        .fallbackToDestructiveMigration(false)
        .build()
    }
  }

}
