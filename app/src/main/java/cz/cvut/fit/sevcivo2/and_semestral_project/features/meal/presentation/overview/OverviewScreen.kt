package cz.cvut.fit.sevcivo2.and_semestral_project.features.meal.presentation.overview

import androidx.compose.foundation.Image
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import org.koin.androidx.compose.koinViewModel
import cz.cvut.fit.sevcivo2.and_semestral_project.R
import cz.cvut.fit.sevcivo2.and_semestral_project.features.meal.domain.Meal

@Composable
fun OverviewViewModel(
  onAddClick: () -> Unit,
  viewModel: OverviewViewModel = koinViewModel(),
){
  val screenState by viewModel.screenStateStream.collectAsStateWithLifecycle()

  OverviewScreen(
    screenState,
    onAddClick
  )
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun OverviewScreen(
  screenState: OverviewScreenState,
  onAddClick: () -> Unit,
){
  Scaffold(
    topBar = {
      TopAppBar(
        title = {
          Text(
            text = stringResource(id = R.string.overview_title)
          )
        },
      )
    }
  ) { contentPadding ->
    Column() {
      DietRatingPanel()
      when (screenState){
        is OverviewScreenState.Empty -> EmptyState()
        is OverviewScreenState.Error -> ErrorState()
        is OverviewScreenState.Content -> ContentState(
          screenState.meals,
          contentPadding
        )
      }
    }
    FloatingActionButton(
      onClick = { onAddClick() }
    ) {
      Icon(Icons.Filled.Add, "Add a meal")
    }
  }
}

@Composable
private fun EmptyState(){

}

@Composable
private fun ErrorState(){
  Text(
    text = "Error :("
  )
}

@Composable
private fun ContentState(meals: ArrayList<Meal>, contentPadding: PaddingValues){
  LazyColumn(
    modifier = Modifier
      .fillMaxSize()
      .padding(contentPadding),
    contentPadding = PaddingValues(horizontal = 16.dp),
    verticalArrangement = Arrangement.spacedBy(4.dp)
  ) {
    items(meals, key = { it.id }){ meal ->
      MealCard(
        meal = meal,
        onClick = {}
      )
    }
  }
}

@Composable
private fun MealCard(meal: Meal, onClick: () -> Unit){
  Card(
    modifier = Modifier
      .clickable(onClick = onClick)
      .border(
        width = 1.dp,
        color = MaterialTheme.colorScheme.tertiaryContainer,
        shape = RoundedCornerShape(12.dp)
      ),
    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.secondaryContainer)
  ){
    MealListItem(
      meal = meal,
      modifier = Modifier.fillMaxWidth()
    )
  }
}

@Composable
private fun DietRatingPanel(){
  Card() {
    Row(){
      Column() {
        Text(text = stringResource(id = R.string.diet_rating))
        Row() {
          Image(
            painter = painterResource(id = R.drawable.calories),
            contentDescription = stringResource(id = R.string.calories)
          )
          Image(
            painter = painterResource(id = R.drawable.fiber),
            contentDescription = stringResource(id = R.string.fiber)
          )
          Image(
            painter = painterResource(id = R.drawable.alcohol),
            contentDescription = stringResource(id = R.string.alcohol)
          )
          Image(
            painter = painterResource(id = R.drawable.protein),
            contentDescription = stringResource(id = R.string.protein)
          )
          Image(
            painter = painterResource(id = R.drawable.sugar),
            contentDescription = stringResource(id = R.string.sugar)
          )
          Image(
            painter = painterResource(id = R.drawable.fat),
            contentDescription = stringResource(id = R.string.fat)
          )
        }
      }
      Text(text = stringResource(id = R.string.hearth_eyes_emoji))
    }
  }
}












