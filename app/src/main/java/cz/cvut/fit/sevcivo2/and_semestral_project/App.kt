package cz.cvut.fit.sevcivo2.and_semestral_project

import android.app.Application
import androidx.work.Constraints
import androidx.work.ExistingPeriodicWorkPolicy
import androidx.work.NetworkType
import androidx.work.PeriodicWorkRequestBuilder
import androidx.work.WorkManager
import cz.cvut.fit.sevcivo2.and_semestral_project.core.di.coreModule
import cz.cvut.fit.sevcivo2.and_semestral_project.features.meal.di.mealModule
import org.koin.android.ext.koin.androidContext
import org.koin.core.context.startKoin
import java.util.Calendar
import java.util.concurrent.TimeUnit

class App : Application() {

  override fun onCreate() {
    super.onCreate()
    startKoin {
      androidContext(this@App)
      modules(coreModule, mealModule)
    }
    scheduleDailyWorker()
  }

  private fun scheduleDailyWorker() {
    val constraints = Constraints.Builder()
      .setRequiredNetworkType(NetworkType.CONNECTED)
      .build()

    val initialDelay = getDelayToTargetTime()

    val dailyWorkRequest = PeriodicWorkRequestBuilder<NightlyMaintenanceWorker>(
      24, TimeUnit.HOURS
    )
      .setConstraints(constraints)
      .setInitialDelay(initialDelay, TimeUnit.MILLISECONDS)
      .build()

    WorkManager.getInstance(this).enqueueUniquePeriodicWork(
      "NightlyTask",
      ExistingPeriodicWorkPolicy.KEEP,
      dailyWorkRequest
    )
  }

  fun getDelayToTargetTime(): Long {
    val currentDate = Calendar.getInstance()
    val dueDate = Calendar.getInstance().apply {
      set(Calendar.HOUR_OF_DAY, 2) // 2:00 AM
      set(Calendar.MINUTE, 0)
      set(Calendar.SECOND, 0)
    }

    // If 2:00 AM already passed, schedule for 2:00 AM tomorrow
    if (dueDate.before(currentDate)) {
      dueDate.add(Calendar.HOUR_OF_DAY, 24)
    }

    return dueDate.timeInMillis - currentDate.timeInMillis
  }
}