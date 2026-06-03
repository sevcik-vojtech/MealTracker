package cz.cvut.fit.sevcivo2.and_semestral_project.features.meal

import android.app.Application
import cz.cvut.fit.sevcivo2.and_semestral_project.core.di.coreModule
import cz.cvut.fit.sevcivo2.and_semestral_project.features.meal.di.mealModule
import org.koin.android.ext.koin.androidContext
import org.koin.core.context.startKoin

class App : Application() {
  override fun onCreate() {
    super.onCreate()
    startKoin {
      androidContext(this@App)
      modules(coreModule, mealModule)
    }
  }
}