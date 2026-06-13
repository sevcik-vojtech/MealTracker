package cz.cvut.fit.sevcivo2.and_semestral_project.features.meal.presentation.add

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Card
import androidx.compose.material3.ColorScheme
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import cz.cvut.fit.sevcivo2.and_semestral_project.R
import cz.cvut.fit.sevcivo2.and_semestral_project.core.presentation.ui.theme.Grey
import cz.cvut.fit.sevcivo2.and_semestral_project.core.presentation.ui.theme.GreyNeutral
import cz.cvut.fit.sevcivo2.and_semestral_project.core.presentation.ui.theme.LightGrey
import cz.cvut.fit.sevcivo2.and_semestral_project.features.meal.domain.Meal
import cz.cvut.fit.sevcivo2.and_semestral_project.features.meal.presentation.MealCardAdd
import cz.cvut.fit.sevcivo2.and_semestral_project.features.meal.presentation.MealCardOverview
import cz.cvut.fit.sevcivo2.and_semestral_project.features.meal.presentation.overview.OverviewViewModel
import cz.cvut.fit.sevcivo2.and_semestral_project.features.meal.presentation.profile.ProfileViewModel
import org.koin.androidx.compose.koinViewModel

@Composable
fun AddScreen(
  onBackClick: () -> Unit,
  onMealClick: (Meal) -> Unit,
  viewModel: AddViewModel = koinViewModel(),
  overviewViewModel: OverviewViewModel,
  profileViewModel: ProfileViewModel,
){
  val screenState by viewModel.screenStateStream.collectAsStateWithLifecycle()

  AddScreenContent(
    overviewViewModel,
    profileViewModel,
    screenState = screenState,
    onBackClick = onBackClick,
    onMealClick = onMealClick,
    onQueryChange = viewModel::searchMeals
  )
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AddScreenContent(
  overviewViewModel: OverviewViewModel,
  profileViewModel: ProfileViewModel,
  screenState: AddScreenState,
  onBackClick: () -> Unit,
  onMealClick: (Meal) -> Unit,
  onQueryChange: (String) -> Unit,
){
  Scaffold(
    topBar = {
      Column(
        modifier = Modifier
          .padding(12.dp)
      ) {
        TopAppBar(
          title = {
            Row(
              modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp, vertical = 12.dp),
              horizontalArrangement = Arrangement.SpaceBetween,
              verticalAlignment = Alignment.CenterVertically
            ) {
              Text(
                text = stringResource(id = R.string.add_title),
                fontSize = 30.sp
              )
              IconButton(onClick = onBackClick){
                Icon(
                  painter = painterResource(R.drawable.back_button),
                  contentDescription = null,
                  modifier = Modifier.size(20.dp)
                )
              }
            }
          }
        )
      }
    }
  ) { contentPadding ->
    Column(
      modifier = Modifier
        .fillMaxSize()
        .padding(contentPadding),
    ){
      Column(
        modifier = Modifier
          .fillMaxWidth()
          .padding(start = 12.dp, end = 12.dp)
      ){
        SearchTopBarContent(
          query = screenState.query,
          onQueryChange = onQueryChange,
        )
        HorizontalDivider(color = Color.Black)
      }
      when (screenState){
        is AddScreenState.Loading -> LoadingState()
        is AddScreenState.Empty -> EmptyState(
          overviewViewModel,
          profileViewModel,
          screenState.meals,
          onMealClick
        )
        is AddScreenState.Error -> ErrorState()
        is AddScreenState.Content -> ContentState(
          screenState.meals,
          onMealClick
        )
      }
    }
  }
}

@Composable
private fun LoadingState(){
  Text(text = "LOADING")
}

@Composable
private fun ErrorState(){
  Text(text = stringResource(id = R.string.error))
}

private fun isValidToRecommend(
  meal: Meal,
  recCal: Double, consCal: Double,
  recFiber: Double, consFiber: Double,
  recAlcohol: Double, consAlcohol: Double,
  recProtein: Double, consProtein: Double,
  recSugar: Double, consSugar: Double,
  recFat: Double, consFat: Double
  ): Boolean {
  return  isValidToRecommendByValue(meal.calories, consCal, recCal) &&
          isValidToRecommendByValue(meal.fiber, consFiber, recFiber) &&
          isValidToRecommendByValue(meal.alcohol, consAlcohol, recAlcohol) &&
          isValidToRecommendByValue(meal.protein, consProtein, recProtein) &&
          isValidToRecommendByValue(meal.sugar, consSugar, recSugar) &&
          isValidToRecommendByValue(meal.fat, consFat, recFat)
}

private fun isValidToRecommendByValue(
  mealValue: Double,
  consumed: Double,
  recommended: Double
): Boolean {
  val remainingBudgetWithBuffer = (recommended * 1.1) - consumed
  return mealValue <= remainingBudgetWithBuffer
}


/*
  TODO: Recommended list doesn't update automatically, only after opening screen
  Fix? - Get both overview and profile screen states, calculate values here?
*/
@Composable
private fun EmptyState(
  overviewViewModel: OverviewViewModel,
  profileViewModel: ProfileViewModel,
  meals: List<Meal>,
  onMealClick: (Meal) -> Unit,
){
  Card(modifier = Modifier
    .fillMaxWidth()
    .heightIn(max = 500.dp)
    .padding(12.dp)
  ) {
    Column(modifier = Modifier
      .fillMaxWidth()
      .padding(8.dp, bottom = 12.dp),
      verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
      Text(
        text = stringResource(R.string.meal_suggestions_title),
        modifier = Modifier.padding(4.dp)
      )
      LazyColumn(
        modifier = Modifier
          .fillMaxWidth()
          .weight(1f, fill = false),
        verticalArrangement = Arrangement.spacedBy(4.dp)
      ) {
        items(meals, key = { it.id }){ meal ->
          if(isValidToRecommend(
              meal,
              profileViewModel.getRecommendedCalories(),
              overviewViewModel.getTotalCalories(),
              profileViewModel.getRecommendedFiber(),
              overviewViewModel.getTotalFiber(),
              profileViewModel.getRecommendedAlcohol(),
              overviewViewModel.getTotalAlcohol(),
              profileViewModel.getRecommendedProtein(),
              overviewViewModel.getTotalProtein(),
              profileViewModel.getRecommendedSugar(),
              overviewViewModel.getTotalSugar(),
              profileViewModel.getRecommendedFat(),
              overviewViewModel.getTotalFat(),
            )
          ){
            MealCardAdd(
              meal = meal,
              onAdd = { onMealClick(meal) },
              cardColor = LightGrey
            )
          }
        }
      }
    }
  }
}

@Composable
private fun ContentState(
  meals: List<Meal>,
  onMealClick: (Meal) -> Unit
  ){
  LazyColumn(
    modifier = Modifier
      .padding(12.dp)
      .fillMaxSize(),
    contentPadding = PaddingValues(horizontal = 16.dp),
    verticalArrangement = Arrangement.spacedBy(4.dp)
  ) {
    items(meals, key = { it.id }){ meal ->
      MealCardAdd(
        meal = meal,
        onAdd = { onMealClick(meal) },
        cardColor = GreyNeutral // The color is slightly off :(
      )
    }
  }
}

@Composable
private fun SearchTopBarContent(
  query: String,
  onQueryChange: (String) -> Unit,
) {
  TextField(
    modifier = Modifier.fillMaxWidth(),
    value = query,
    onValueChange = onQueryChange,
    placeholder = {
      Text(
        text = stringResource(R.string.search_preview),
        style = MaterialTheme.typography.bodySmall,
        color = GreyNeutral,
      )
    },
    colors = TextFieldDefaults.colors(
      focusedContainerColor = Color.Transparent,
      unfocusedContainerColor = Color.Transparent,
      focusedIndicatorColor = Color.Transparent,
      unfocusedIndicatorColor = Color.Transparent,
      focusedTextColor = Color.Black,
    ),
    textStyle = MaterialTheme.typography.bodyMedium,
  )
}















