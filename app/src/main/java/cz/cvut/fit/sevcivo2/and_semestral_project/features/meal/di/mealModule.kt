package cz.cvut.fit.sevcivo2.and_semestral_project.features.meal.di

import cz.cvut.fit.sevcivo2.and_semestral_project.core.data.db.MealDatabase
import cz.cvut.fit.sevcivo2.and_semestral_project.features.meal.data.MealRepository
import cz.cvut.fit.sevcivo2.and_semestral_project.features.meal.data.api.MealRemoteDataSource
import cz.cvut.fit.sevcivo2.and_semestral_project.features.meal.data.db.MealLocalDataSource
import cz.cvut.fit.sevcivo2.and_semestral_project.features.meal.presentation.add.AddViewModel
import cz.cvut.fit.sevcivo2.and_semestral_project.features.meal.presentation.overview.OverviewViewModel
import cz.cvut.fit.sevcivo2.and_semestral_project.features.meal.presentation.profile.ProfileViewModel
import org.koin.core.module.dsl.factoryOf
import org.koin.core.module.dsl.singleOf
import org.koin.core.module.dsl.viewModelOf
import org.koin.dsl.module

val mealModule = module {
  singleOf(::MealRepository)

  factoryOf(::MealRemoteDataSource)

  single { get<MealDatabase>().mealDao() }
  factoryOf(::MealLocalDataSource)

  viewModelOf(::OverviewViewModel)
  viewModelOf(::AddViewModel)
  viewModelOf(::ProfileViewModel)
}