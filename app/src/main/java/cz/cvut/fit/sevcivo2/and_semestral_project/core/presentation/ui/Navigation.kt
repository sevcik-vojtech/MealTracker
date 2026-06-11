package cz.cvut.fit.sevcivo2.and_semestral_project.core.presentation.ui

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.navigation3.rememberViewModelStoreNavEntryDecorator
import androidx.navigation3.runtime.NavBackStack
import androidx.navigation3.runtime.NavKey
import androidx.navigation3.runtime.entryProvider
import androidx.navigation3.runtime.rememberSaveableStateHolderNavEntryDecorator
import androidx.navigation3.ui.NavDisplay
import cz.cvut.fit.sevcivo2.and_semestral_project.features.meal.presentation.add.AddScreen
import cz.cvut.fit.sevcivo2.and_semestral_project.features.meal.presentation.overview.OverviewScreen
import cz.cvut.fit.sevcivo2.and_semestral_project.features.meal.presentation.overview.OverviewViewModel
import cz.cvut.fit.sevcivo2.and_semestral_project.features.meal.presentation.profile.ProfileScreen
import cz.cvut.fit.sevcivo2.and_semestral_project.features.meal.presentation.profile.ProfileViewModel
import org.koin.androidx.compose.koinViewModel

@Composable
fun Navigation(
  backStack: NavBackStack<NavKey>,
  modifier: Modifier = Modifier,
  overviewViewModel: OverviewViewModel,
  profileViewModel: ProfileViewModel
) {
  NavDisplay(
    backStack = backStack,
    modifier = modifier,
    onBack = { backStack.removeLastOrNull() },
    entryDecorators = listOf(
      rememberSaveableStateHolderNavEntryDecorator(),
      rememberViewModelStoreNavEntryDecorator(),
    ),
    entryProvider = entryProvider {
      entry<BackStackKey.Overview> {
        OverviewScreen(
          onAddClick = { backStack.add(BackStackKey.AddMeal) },
          viewModel = overviewViewModel,
          profileViewModel = profileViewModel
        )
      }
      entry<BackStackKey.AddMeal> {
        AddScreen(
          onBackClick = { backStack.removeLastOrNull() },
          onMealClick = { overviewViewModel.addMeal(it) },
          overviewViewModel = overviewViewModel,
          profileViewModel = profileViewModel,
        )
      }
      entry<BackStackKey.Profile> {
        ProfileScreen(
          viewModel = profileViewModel
        )
      }
    }
  )
}















