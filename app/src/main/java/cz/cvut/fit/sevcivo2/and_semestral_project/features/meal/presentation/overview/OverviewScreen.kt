package cz.cvut.fit.sevcivo2.and_semestral_project.features.meal.presentation.overview

import androidx.compose.foundation.Image
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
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
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import org.koin.androidx.compose.koinViewModel
import cz.cvut.fit.sevcivo2.and_semestral_project.R
import cz.cvut.fit.sevcivo2.and_semestral_project.features.meal.domain.Meal
import cz.cvut.fit.sevcivo2.and_semestral_project.features.meal.presentation.MealCard

@Composable
fun OverviewScreen(
  onAddClick: () -> Unit,
  viewModel: OverviewViewModel = koinViewModel(),
){
  val screenState by viewModel.screenStateStream.collectAsStateWithLifecycle()

  OverviewScreenContent(
    screenState,
    onAddClick
  )
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun OverviewScreenContent(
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
    }
  ) { contentPadding ->
    Column(modifier = Modifier
      .fillMaxSize()
      .padding(contentPadding),
      verticalArrangement = Arrangement.spacedBy(4.dp)) {
      DietRatingPanel()
      when (screenState){
        is OverviewScreenState.Empty -> EmptyState()
        is OverviewScreenState.Error -> ErrorState()
        is OverviewScreenState.Content -> ContentState(
          screenState.meals,
          contentPadding
        )
      }
      FloatingActionButton(
        onClick = { onAddClick() },
        modifier = Modifier.align(Alignment.End)
      ) {
        Icon(Icons.Filled.Add, "Add a meal")
      }
    }
  }
}

@Composable
private fun EmptyState(){
  Text(
    text = "EMPTY STATE",
    fontSize = 50.sp
  )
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
private fun DietRatingPanel(){
  Card(modifier = Modifier
    .fillMaxWidth()
    .padding(8.dp)) {
    Row(modifier = Modifier
      .padding(2.dp),
      horizontalArrangement = Arrangement.spacedBy(4.dp)){
      Column(modifier = Modifier
        .padding(2.dp),
        verticalArrangement = Arrangement.spacedBy(4.dp)) {
        Text(
          text = stringResource(id = R.string.diet_rating),
          fontSize = 20.sp,
        )
        Row(modifier = Modifier
          .padding(2.dp),
          horizontalArrangement = Arrangement.spacedBy(4.dp)) {
          Image(
            painter = painterResource(id = R.drawable.calories),
            contentDescription = stringResource(id = R.string.calories),
            modifier = Modifier.size(30.dp)
          )
          Image(
            painter = painterResource(id = R.drawable.fiber),
            contentDescription = stringResource(id = R.string.fiber),
            modifier = Modifier.size(30.dp)
          )
          Image(
            painter = painterResource(id = R.drawable.alcohol),
            contentDescription = stringResource(id = R.string.alcohol),
            modifier = Modifier.size(30.dp)
          )
          Image(
            painter = painterResource(id = R.drawable.protein),
            contentDescription = stringResource(id = R.string.protein),
            modifier = Modifier.size(30.dp)
          )
          Image(
            painter = painterResource(id = R.drawable.sugar),
            contentDescription = stringResource(id = R.string.sugar),
            modifier = Modifier.size(30.dp)
          )
          Image(
            painter = painterResource(id = R.drawable.fat),
            contentDescription = stringResource(id = R.string.fat),
            modifier = Modifier.size(30.dp)
          )
        }
      }
      Spacer(modifier = Modifier.size(30.dp))
      Box(
        modifier = Modifier
          .fillMaxWidth()
          .align(Alignment.CenterVertically)
      ) {
        Text(
          text = stringResource(id = R.string.hearth_eyes_emoji),
          fontSize = 50.sp,
          modifier = Modifier
            .align(Alignment.Center)
        )
      }
    }
  }
}












