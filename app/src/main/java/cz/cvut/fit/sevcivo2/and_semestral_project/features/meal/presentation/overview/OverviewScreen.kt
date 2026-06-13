package cz.cvut.fit.sevcivo2.and_semestral_project.features.meal.presentation.overview

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.Card
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import org.koin.androidx.compose.koinViewModel
import cz.cvut.fit.sevcivo2.and_semestral_project.R
import cz.cvut.fit.sevcivo2.and_semestral_project.core.presentation.ui.theme.ScaleGreen
import cz.cvut.fit.sevcivo2.and_semestral_project.core.presentation.ui.theme.ScaleGreenRed
import cz.cvut.fit.sevcivo2.and_semestral_project.core.presentation.ui.theme.ScaleGreenYellow
import cz.cvut.fit.sevcivo2.and_semestral_project.core.presentation.ui.theme.ScaleRed
import cz.cvut.fit.sevcivo2.and_semestral_project.core.presentation.ui.theme.ScaleRedGreen
import cz.cvut.fit.sevcivo2.and_semestral_project.core.presentation.ui.theme.ScaleYellow
import cz.cvut.fit.sevcivo2.and_semestral_project.core.presentation.ui.theme.ScaleYellowGreen
import cz.cvut.fit.sevcivo2.and_semestral_project.features.meal.domain.Meal
import cz.cvut.fit.sevcivo2.and_semestral_project.features.meal.presentation.MealCardOverview
import cz.cvut.fit.sevcivo2.and_semestral_project.features.meal.presentation.profile.ProfileScreenState
import cz.cvut.fit.sevcivo2.and_semestral_project.features.meal.presentation.profile.ProfileViewModel

@Composable
fun OverviewScreen(
  onAddClick: () -> Unit,
  viewModel: OverviewViewModel = koinViewModel(),
  profileViewModel: ProfileViewModel
){
  val screenState by viewModel.screenStateStream.collectAsStateWithLifecycle()

  OverviewScreenContent(
    viewModel,
    profileViewModel,
    screenState,
    onAddClick
  )
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun OverviewScreenContent(
  viewModel: OverviewViewModel,
  profileViewModel: ProfileViewModel,
  screenState: OverviewScreenState,
  onAddClick: () -> Unit,
){
  Scaffold(
    topBar = {
      TopAppBar(
        title = {
          Text(
            text = stringResource(id = R.string.overview_title),
            fontSize = 30.sp
          )
        },
      )
    },
    floatingActionButton = {
      FloatingActionButton(
        onClick = { onAddClick() }
      ) {
        Icon(Icons.Filled.Add, "Add a meal")
      }
    }
  ) { contentPadding ->
    Column(
      modifier = Modifier
      .fillMaxSize()
      .padding(contentPadding),
      verticalArrangement = Arrangement.spacedBy(12.dp)) {
      // Using profileViewModel instead of profileScreenState is fine
      // since the change occurs in a different screen and updates
      // after entering the overview screen, still it is sloppy and should be changed
      DietRatingPanel(screenState, profileViewModel)
      when (screenState){
        is OverviewScreenState.Empty -> EmptyState()
        is OverviewScreenState.Error -> ErrorState()
        is OverviewScreenState.Content -> ContentState(
          screenState.meals,
          Modifier.weight(1f),
          viewModel::removeMeal
        )
      }
    }
  }
}

@Composable
private fun EmptyState(){
}

@Composable
private fun ErrorState(){
  Text(
    text = stringResource(id = R.string.error)
  )
}

@Composable
private fun ContentState(
  meals: List<Meal>,
  modifier: Modifier = Modifier,
  onRemove: (Int) -> Unit
){
  LazyColumn(
    modifier = modifier.fillMaxSize(),
    verticalArrangement = Arrangement.spacedBy(12.dp),
    contentPadding = PaddingValues(bottom = 10.dp)
  ) { // Allows to keep duplicates in overview
    itemsIndexed(meals, key = { index, _ -> index }) { index, meal ->
      MealCardOverview(
        meal = meal,
        onRemove = { onRemove(index) }
      )
    }
  }
}

fun getIconColor(currValue: Double, targetValue: Double) : Color {
  // For the case of alcohol, of which the recommended amount is 0 :(
  if(currValue == targetValue){
    return ScaleGreen
  }
  var zeroSecuredTargetValue = targetValue
  if(targetValue == 0.0){
    zeroSecuredTargetValue += 0.001
  }
  val ratio = currValue / zeroSecuredTargetValue
  if(ratio < 0.2){
    return ScaleYellow
  }
  else if(ratio < 0.5){
    return ScaleYellowGreen
  }
  else if(ratio < 0.8){
    return ScaleGreenYellow
  }
  else if(ratio < 1.1){
    return ScaleGreen
  }
  else if (ratio < 1.4){
    return ScaleGreenRed
  }
  else if (ratio < 1.7){
    return ScaleRedGreen
  }
  else{
    return ScaleRed
  }
}

fun getTotalCalories(screenState: OverviewScreenState) : Double {
  if(screenState is OverviewScreenState.Content){
    return screenState.meals.sumOf{ it.calories }
  }
  return 0.0
}

fun getTotalFiber(screenState: OverviewScreenState) : Double {
  if(screenState is OverviewScreenState.Content){
    return screenState.meals.sumOf{ it.fiber }
  }
  return 0.0
}

fun getTotalAlcohol(screenState: OverviewScreenState) : Double {
  if(screenState is OverviewScreenState.Content){
    return screenState.meals.sumOf{ it.alcohol }
  }
  return 0.0
}

fun getTotalProtein(screenState: OverviewScreenState) : Double {
  if(screenState is OverviewScreenState.Content){
    return screenState.meals.sumOf{ it.protein }
  }
  return 0.0
}

fun getTotalSugar(screenState: OverviewScreenState) : Double {
  if(screenState is OverviewScreenState.Content){
    return screenState.meals.sumOf{ it.sugar }
  }
  return 0.0
}

fun getTotalFat(screenState: OverviewScreenState) : Double {
  if(screenState is OverviewScreenState.Content){
    return screenState.meals.sumOf{ it.fat }
  }
  return 0.0
}

@Composable
private fun DietRatingPanel(
  screenState: OverviewScreenState,
  profileViewModel: ProfileViewModel
){
  Card(
    modifier = Modifier
    .fillMaxWidth()
    .padding(horizontal = 16.dp)
  ) {
    Row(
      modifier = Modifier
      .fillMaxWidth()
      .padding(horizontal = 16.dp, vertical = 12.dp),
      horizontalArrangement = Arrangement.SpaceBetween,
      verticalAlignment = Alignment.CenterVertically
    ){
      Column(
        verticalArrangement = Arrangement.spacedBy(8.dp)
      ) {
        Text(
          text = stringResource(id = R.string.diet_rating),
          fontSize = 16.sp,
        )
        Row(
          horizontalArrangement = Arrangement.spacedBy(4.dp),
          verticalAlignment = Alignment.CenterVertically
        ) {
          Image(
            painter = painterResource(id = R.drawable.calories),
            contentDescription = stringResource(id = R.string.calories),
            modifier = Modifier.size(30.dp),
            colorFilter = ColorFilter.tint(
              getIconColor(
                getTotalCalories(screenState),
                profileViewModel.getRecommendedCalories()
              )
            )
          )
          Image(
            painter = painterResource(id = R.drawable.fiber),
            contentDescription = stringResource(id = R.string.fiber),
            modifier = Modifier.size(30.dp),
            colorFilter = ColorFilter.tint(
              getIconColor(
                getTotalFiber(screenState),
                profileViewModel.getRecommendedFiber()
              )
            )
          )
          Image(
            painter = painterResource(id = R.drawable.alcohol),
            contentDescription = stringResource(id = R.string.alcohol),
            modifier = Modifier.size(30.dp),
            colorFilter = ColorFilter.tint(
              getIconColor(
                getTotalAlcohol(screenState),
                profileViewModel.getRecommendedAlcohol()
              )
            )
          )
          Image(
            painter = painterResource(id = R.drawable.protein),
            contentDescription = stringResource(id = R.string.protein),
            modifier = Modifier.size(30.dp),
            colorFilter = ColorFilter.tint(
              getIconColor(
                getTotalProtein(screenState),
                profileViewModel.getRecommendedProtein()
              )
            )
          )
          Image(
            painter = painterResource(id = R.drawable.sugar),
            contentDescription = stringResource(id = R.string.sugar),
            modifier = Modifier.size(30.dp),
            colorFilter = ColorFilter.tint(
              getIconColor(
                getTotalSugar(screenState),
                profileViewModel.getRecommendedSugar()
              )
            )
          )
          Image(
            painter = painterResource(id = R.drawable.fat),
            contentDescription = stringResource(id = R.string.fat),
            modifier = Modifier.size(30.dp),
            colorFilter = ColorFilter.tint(
              getIconColor(
                getTotalFat(screenState),
                profileViewModel.getRecommendedFat()
              )
            )
          )
        }
      }
      /*
      Text(
        text = stringResource(id = R.string.hearth_eyes_emoji),
        fontSize = 40.sp // Adjusted size for the large emoji
      )
      */
    }
  }
}












