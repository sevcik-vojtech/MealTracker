package cz.cvut.fit.sevcivo2.and_semestral_project.features.meal.presentation

import androidx.compose.ui.graphics.Color
import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Clear
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import cz.cvut.fit.sevcivo2.and_semestral_project.features.meal.domain.Meal
import coil3.compose.AsyncImage
import cz.cvut.fit.sevcivo2.and_semestral_project.R
import cz.cvut.fit.sevcivo2.and_semestral_project.core.presentation.ui.theme.AcceptGreen
import cz.cvut.fit.sevcivo2.and_semestral_project.core.presentation.ui.theme.AcceptRed
import cz.cvut.fit.sevcivo2.and_semestral_project.core.presentation.ui.theme.LightGrey

@Composable
fun NutrientIcon(value: Double, limit: Double, painter: Painter, desc: String) {
  if(value >= limit){
    Image(
      painter = painter,
      contentDescription = desc,
      modifier = Modifier.size(20.dp)
    )
  }
}
@Composable
fun AcceptCard(
  color: Color,
  icon: ImageVector,
  onClick: () -> Unit
  ) {
  Card(
    modifier = Modifier
      .padding(horizontal = 8.dp)
      .size(48.dp)
      .clickable(onClick = onClick),
    colors = CardDefaults.cardColors(
      containerColor = color
    )
  ) {
    Box(
      modifier = Modifier.fillMaxSize(),
      contentAlignment = Alignment.Center
    ) {
      Icon(
        imageVector = icon,
        contentDescription = "test",
        modifier = Modifier.size(12.dp)
      )
    }
  }
}

@Composable
fun MealCardOverview(meal: Meal, onRemove: () -> Unit){
  var showAccept by remember { mutableStateOf(false) }
  Card(
    modifier = Modifier
      .padding(horizontal = 16.dp)
      .clickable(onClick = { showAccept = !showAccept } ),
  ){
    Row(
      modifier = Modifier.fillMaxWidth(),
      verticalAlignment = Alignment.CenterVertically,
      horizontalArrangement = Arrangement.Start,
    ) {
      AsyncImage(
        model = meal.image,
        contentDescription = null,
        modifier = Modifier.size(80.dp),)
      Column(
        modifier = Modifier
          .weight(1f)
          .padding(start = 8.dp, end = 8.dp),
      ){
        Text(text = meal.name)
        Row(
          modifier = Modifier.fillMaxWidth()){
          NutrientIcon(meal.calories, 600.0, painterResource(id = R.drawable.calories), stringResource(id = R.string.calories))
          NutrientIcon(meal.fiber, 4.0, painterResource(id = R.drawable.fiber), stringResource(id = R.string.fiber))
          NutrientIcon(meal.alcohol, 0.1, painterResource(id = R.drawable.alcohol), stringResource(id = R.string.alcohol))
          NutrientIcon(meal.protein, 30.0, painterResource(id = R.drawable.protein), stringResource(id = R.string.protein))
          NutrientIcon(meal.sugar, 15.0, painterResource(id = R.drawable.sugar),stringResource(id = R.string.sugar))
          NutrientIcon(meal.fat, 25.0, painterResource(id = R.drawable.fat), stringResource(id = R.string.fat))
        }
      }
      if(showAccept){
        AcceptCard(AcceptRed, Icons.Default.Clear) {
          onRemove()
          showAccept = !showAccept
        }
      }
    }
  }
}

@Composable
fun MealCardAdd(meal: Meal, onAdd: () -> Unit, cardColor: Color) {
  var showAccept by remember { mutableStateOf(false) }
  Card(
    modifier = Modifier
      .padding(horizontal = 16.dp)
      .clickable(onClick = { showAccept = !showAccept } ),
    colors = CardDefaults.cardColors(
      containerColor = cardColor
    )
  ) {
    Row(
      modifier = Modifier.fillMaxWidth(),
      verticalAlignment = Alignment.CenterVertically,
      horizontalArrangement = Arrangement.Start,
    ) {
      AsyncImage(
        model = meal.image,
        contentDescription = null,
        modifier = Modifier.size(80.dp),)
      Column(
        modifier = Modifier
          .weight(1f)
          .padding(start = 8.dp, end = 8.dp),
      ){
        Text(text = meal.name)
        Row(
          modifier = Modifier.fillMaxWidth()){
          NutrientIcon(meal.calories, 600.0, painterResource(id = R.drawable.calories), stringResource(id = R.string.calories))
          NutrientIcon(meal.fiber, 4.0, painterResource(id = R.drawable.fiber), stringResource(id = R.string.fiber))
          NutrientIcon(meal.alcohol, 0.1, painterResource(id = R.drawable.alcohol), stringResource(id = R.string.alcohol))
          NutrientIcon(meal.protein, 30.0, painterResource(id = R.drawable.protein), stringResource(id = R.string.protein))
          NutrientIcon(meal.sugar, 15.0, painterResource(id = R.drawable.sugar),stringResource(id = R.string.sugar))
          NutrientIcon(meal.fat, 25.0, painterResource(id = R.drawable.fat), stringResource(id = R.string.fat))
        }
      }
      if(showAccept){
        AcceptCard(AcceptGreen, Icons.Default.Check) {
          onAdd()
          showAccept = !showAccept
        }
      }
    }
  }
}
