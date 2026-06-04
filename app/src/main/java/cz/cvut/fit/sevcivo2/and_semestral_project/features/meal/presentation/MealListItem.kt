package cz.cvut.fit.sevcivo2.and_semestral_project.features.meal.presentation

import androidx.compose.foundation.Image
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import cz.cvut.fit.sevcivo2.and_semestral_project.features.meal.domain.Meal
import coil3.compose.AsyncImage
import cz.cvut.fit.sevcivo2.and_semestral_project.R
import cz.cvut.fit.sevcivo2.and_semestral_project.core.presentation.ui.theme.LightGrey

@Composable
fun MealCardOverview(meal: Meal, onClick: () -> Unit){
  Card(
    modifier = Modifier
      .padding(horizontal = 16.dp)
      .clickable(onClick = onClick),
  ){
    MealListItem(
      meal = meal,
      modifier = Modifier.fillMaxWidth()
    )
  }
}

@Composable
fun MealCardAdd(meal: Meal, onClick: () -> Unit) {
  Card(
    modifier = Modifier
      .padding(horizontal = 16.dp)
      .clickable(onClick = onClick),
    colors = CardDefaults.cardColors(
      containerColor = LightGrey
    )
  ) {
    MealListItem(
      meal = meal,
      modifier = Modifier.fillMaxWidth()
    )
  }
}
@Composable
fun MealListItem(meal: Meal, modifier: Modifier = Modifier){
  Row(
    modifier = modifier,
    verticalAlignment = Alignment.CenterVertically,
    horizontalArrangement = Arrangement.Start,) {
    AsyncImage(
      model = meal.image,
      contentDescription = null,
      modifier = Modifier.size(80.dp),)
    Column(
      modifier = modifier,){
      Text(text = meal.name)
      Row(
        modifier = modifier,){
        if(meal.calories >= 100){
          Image(
            painter = painterResource(id = R.drawable.calories),
            contentDescription = stringResource(id = R.string.calories),
            modifier = Modifier.size(20.dp)
          )
        }
        if(meal.fiber >= 100){
          Image(
            painter = painterResource(id = R.drawable.fiber),
            contentDescription = stringResource(id = R.string.fiber),
            modifier = Modifier.size(20.dp)
          )
        }
        if(meal.alcohol >= 100){
          Image(
            painter = painterResource(id = R.drawable.alcohol),
            contentDescription = stringResource(id = R.string.alcohol),
            modifier = Modifier.size(20.dp)
          )
        }
        if(meal.protein >= 100){
          Image(
            painter = painterResource(id = R.drawable.protein),
            contentDescription = stringResource(id = R.string.protein),
            modifier = Modifier.size(20.dp)
          )
        }
        if(meal.sugar >= 100){
          Image(
            painter = painterResource(id = R.drawable.sugar),
            contentDescription = stringResource(id = R.string.sugar),
            modifier = Modifier.size(20.dp)
          )
        }
        if(meal.fat >= 100){
          Image(
            painter = painterResource(id = R.drawable.fat),
            contentDescription = stringResource(id = R.string.fat),
            modifier = Modifier.size(20.dp)
          )
        }
      }
    }
  }
}