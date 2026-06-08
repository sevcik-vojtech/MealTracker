package cz.cvut.fit.sevcivo2.and_semestral_project.features.meal.di

import cz.cvut.fit.sevcivo2.and_semestral_project.features.meal.data.MealRepository
import cz.cvut.fit.sevcivo2.and_semestral_project.features.meal.presentation.add.AddViewModel
import cz.cvut.fit.sevcivo2.and_semestral_project.features.meal.presentation.overview.OverviewViewModel
import cz.cvut.fit.sevcivo2.and_semestral_project.features.meal.presentation.profile.ProfileViewModel
import org.koin.core.module.dsl.singleOf
import org.koin.core.module.dsl.viewModelOf
import org.koin.dsl.module

val mealModule = module {
  singleOf(::MealRepository)

  viewModelOf(::OverviewViewModel)
  viewModelOf(::AddViewModel)
  viewModelOf(::ProfileViewModel)
}