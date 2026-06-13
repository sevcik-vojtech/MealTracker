package cz.cvut.fit.sevcivo2.and_semestral_project

import android.content.Context
import androidx.work.CoroutineWorker
import androidx.work.WorkerParameters
import cz.cvut.fit.sevcivo2.and_semestral_project.features.meal.data.MealRepository
import org.koin.core.component.KoinComponent
import org.koin.core.component.inject

class NightlyMaintenanceWorker(
  appContext: Context,
  workerParams: WorkerParameters,
) : CoroutineWorker(appContext, workerParams), KoinComponent {
  private val repository: MealRepository by inject()

  override suspend fun doWork(): Result {
    return try {
      repository.refreshMeals()
      Result.success()
    } catch (e: Exception) {
      Result.retry()
    }
  }
}