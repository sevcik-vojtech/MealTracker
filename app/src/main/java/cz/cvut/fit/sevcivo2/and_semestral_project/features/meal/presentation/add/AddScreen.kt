package cz.cvut.fit.sevcivo2.and_semestral_project.features.meal.presentation.add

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
import androidx.compose.material3.Card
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
import cz.cvut.fit.sevcivo2.and_semestral_project.features.meal.domain.Meal
import cz.cvut.fit.sevcivo2.and_semestral_project.features.meal.presentation.MealCardAdd
import cz.cvut.fit.sevcivo2.and_semestral_project.features.meal.presentation.MealCardOverview
import org.koin.androidx.compose.koinViewModel

@Composable
fun AddScreen(
  onBackClick: () -> Unit,
  onMealClick: (Meal) -> Unit,
  viewModel: AddViewModel = koinViewModel()
){
  val screenState by viewModel.screenStateStream.collectAsStateWithLifecycle()

  AddScreenContent(
    screenState = screenState,
    onBackClick = onBackClick,
    onMealClick = onMealClick,
    onQueryChange = viewModel::searchMeals
  )
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AddScreenContent(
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
            Column(
              verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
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
          },
          /*colors = TopAppBarDefaults.topAppBarColors(
            containerColor = MaterialTheme.colorScheme.primaryContainer
          )*/
        )
        SearchTopBarContent(
          query = screenState.query,
          onQueryChange = onQueryChange,
        )
        HorizontalDivider(color = Color.Black)
      }
    }
  ) { contentPadding ->
    when (screenState){
      is AddScreenState.Loading -> LoadingState()
      is AddScreenState.Empty -> EmptyState(
        screenState.recommended,
        onMealClick,
        contentPadding
      )
      is AddScreenState.Error -> ErrorState()
      is AddScreenState.Content -> ContentState(
        screenState.meals,
        onMealClick,
        contentPadding
      )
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

@Composable
private fun EmptyState(
  meals: List<Meal>,
  onMealClick: (Meal) -> Unit,
  contentPadding: PaddingValues
){
  Card(modifier = Modifier
    .fillMaxWidth()
    .padding(8.dp)) {
    Column(modifier = Modifier
      .fillMaxWidth()
      .padding(contentPadding)
    ) {
      Text(text = stringResource(R.string.meal_suggestions_title))
      LazyColumn(
        modifier = Modifier
          .fillMaxWidth()
          .padding(contentPadding),
        contentPadding = PaddingValues(horizontal = 8.dp),
        verticalArrangement = Arrangement.spacedBy(4.dp)
      ) {
        items(meals, key = { it.id }){ meal ->
          MealCardAdd(
            meal = meal,
            onClick = { onMealClick(meal) }
          )
        }
      }
    }
  }
}

@Composable
private fun ContentState(
  meals: List<Meal>,
  onMealClick: (Meal) -> Unit,
  contentPadding: PaddingValues
  ){
  LazyColumn(
    modifier = Modifier
      .fillMaxSize()
      .padding(contentPadding),
    contentPadding = PaddingValues(horizontal = 16.dp),
    verticalArrangement = Arrangement.spacedBy(4.dp)
  ) {
    items(meals, key = { it.id }){ meal ->
      MealCardOverview(
        meal = meal,
        onClick = { onMealClick(meal) }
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
      focusedTextColor = MaterialTheme.colorScheme.onPrimary,
    ),
    textStyle = MaterialTheme.typography.bodyMedium,
  )
}















