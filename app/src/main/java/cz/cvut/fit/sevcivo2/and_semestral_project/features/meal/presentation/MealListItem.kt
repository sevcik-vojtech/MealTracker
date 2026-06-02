package cz.cvut.fit.sevcivo2.and_semestral_project.features.meal.presentation

import androidx.compose.foundation.Image
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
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

@Composable
fun MealCard(meal: Meal, onClick: () -> Unit){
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
        if(meal.calories > 0){
          Image(
            painter = painterResource(id = R.drawable.calories),
            contentDescription = stringResource(id = R.string.calories)
          )
        }
        if(meal.fiber > 0){
          Image(
            painter = painterResource(id = R.drawable.fiber),
            contentDescription = stringResource(id = R.string.fiber)
          )
        }
        if(meal.alcohol > 0){
          Image(
            painter = painterResource(id = R.drawable.alcohol),
            contentDescription = stringResource(id = R.string.alcohol)
          )
        }
        if(meal.protein > 0){
          Image(
            painter = painterResource(id = R.drawable.protein),
            contentDescription = stringResource(id = R.string.protein)
          )
        }
        if(meal.sugar > 0){
          Image(
            painter = painterResource(id = R.drawable.sugar),
            contentDescription = stringResource(id = R.string.sugar)
          )
        }
        if(meal.fat > 0){
          Image(
            painter = painterResource(id = R.drawable.fat),
            contentDescription = stringResource(id = R.string.fat)
          )
        }
      }
    }
  }
}