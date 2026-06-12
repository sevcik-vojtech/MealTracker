package cz.cvut.fit.sevcivo2.and_semestral_project.core.di

import cz.cvut.fit.sevcivo2.and_semestral_project.core.data.api.ApiClient
import cz.cvut.fit.sevcivo2.and_semestral_project.core.data.db.MealDatabase
import org.koin.android.ext.koin.androidContext
import org.koin.core.module.dsl.singleOf
import org.koin.dsl.module

val coreModule = module {
  single { MealDatabase.newInstance(androidContext()) }
  singleOf(::ApiClient)
}