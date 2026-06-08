package cz.cvut.fit.sevcivo2.and_semestral_project.features.meal.presentation.profile

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.IntrinsicSize
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import cz.cvut.fit.sevcivo2.and_semestral_project.R
import cz.cvut.fit.sevcivo2.and_semestral_project.core.presentation.ui.theme.GreyNeutral
import cz.cvut.fit.sevcivo2.and_semestral_project.features.meal.presentation.profile.ProfileScreenState.ActivityIntensity
import cz.cvut.fit.sevcivo2.and_semestral_project.features.meal.presentation.profile.ProfileScreenState.Goal
import cz.cvut.fit.sevcivo2.and_semestral_project.features.meal.presentation.profile.ProfileScreenState.Physique
import org.koin.androidx.compose.koinViewModel
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

@Composable
fun ProfileScreen(
  viewModel: ProfileViewModel = koinViewModel()
){
  val screenState by viewModel.screenStateStream.collectAsStateWithLifecycle()
  ProfileViewModelContent(screenState, viewModel)
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ProfileViewModelContent(
  screenState: ProfileScreenState,
  viewModel: ProfileViewModel
){
  Scaffold(
    topBar = {
      TopAppBar(
        title = {
          Text(
            text = stringResource(id = R.string.profile_title),
            fontSize = 30.sp
          )
        },
      )
    }
  ){ contentPadding ->
    when(screenState) {
      is ProfileScreenState.Empty -> EmptyState(
        viewModel,
        screenState.weight,
        screenState.height,
        screenState.dateOfBirth,
        screenState.physique,
        screenState.activityIntensity,
        screenState.goal,
        contentPadding
      )
      is ProfileScreenState.Content -> ContentState(
        screenState.weight,
        screenState.height,
        screenState.dateOfBirth,
        screenState.physique,
        screenState.activityIntensity,
        screenState.goal,
        contentPadding
      )
    }
  }
}


@Composable
fun EmptyState(
  viewModel: ProfileViewModel,
  weight: Double?,
  height: Double?,
  dateOfBirth: Date?,
  physique: Physique?,
  activityIntensity: ActivityIntensity?,
  goal: Goal?,
  contentPadding: PaddingValues
){
  Column(
    modifier = Modifier
      .padding(contentPadding)
  ) {
    Row(
      verticalAlignment = Alignment.CenterVertically
    ) {
      Text(stringResource(id = R.string.weight))
      TextField(
        value = weight?.toString() ?: "",
        onValueChange = { text: String -> viewModel.setWeight(text.toDoubleOrNull()) },
        colors = TextFieldDefaults.colors(
          focusedContainerColor = Color.Black,
          unfocusedContainerColor = GreyNeutral,
          focusedIndicatorColor = Color.Black,
          unfocusedIndicatorColor = GreyNeutral,
          focusedTextColor = Color.Black,
        ),
        textStyle = MaterialTheme.typography.bodyMedium,
      )
    }
    Row(
      verticalAlignment = Alignment.CenterVertically
    ) {
      Text(stringResource(id = R.string.height))
      TextField(
        value = height?.toString() ?: "",
        onValueChange = { text: String -> viewModel.setHeight(text.toDoubleOrNull()) },
        colors = TextFieldDefaults.colors(
          focusedContainerColor = Color.Black,
          unfocusedContainerColor = GreyNeutral,
          focusedIndicatorColor = Color.Black,
          unfocusedIndicatorColor = GreyNeutral,
          focusedTextColor = Color.Black,
        ),
        textStyle = MaterialTheme.typography.bodyMedium,
      )
    }
    Row(
      verticalAlignment = Alignment.CenterVertically
    ) {
      Text(stringResource(id = R.string.date_of_birth))
    }
    Row(
      verticalAlignment = Alignment.CenterVertically
    ) {
      Text(stringResource(id = R.string.physique))
    }
    Row(
      verticalAlignment = Alignment.CenterVertically
    ) {
      Text(stringResource(id = R.string.activity))
    }
    Row(
      verticalAlignment = Alignment.CenterVertically
    ) {
      Text(stringResource(id = R.string.goal))
    }
  }
}

@Composable
fun ContentState(
  weight: Double?,
  height: Double?,
  dateOfBirth: Date?,
  physique: Physique?,
  activityIntensity: ActivityIntensity?,
  goal: Goal?,
  contentPadding: PaddingValues,
){
  val dateFormatter = SimpleDateFormat("dd.MM.yyyy", Locale.getDefault())
  val numberFormatter = java.text.DecimalFormat("#.0 kg").apply {
    decimalFormatSymbols = java.text.DecimalFormatSymbols.getInstance().apply {
      decimalSeparator = '.'
    }
  }

  val formattedWeight = numberFormatter.format(weight)
  val formattedHeight = numberFormatter.format(height).replace(" kg", " cm") // reuse formatter for height
  val formattedDate = dateFormatter.format(dateOfBirth)
  val formattedPhysique = physique?.displayName
  val formattedActivityIntensity = activityIntensity?.displayName
  val formattedGoal = goal?.displayName

  Column(
    modifier = Modifier
      .padding(contentPadding)
      .fillMaxSize(),
    verticalArrangement = Arrangement.Top
  ) {
    Row(
      modifier = Modifier
        .fillMaxWidth()
        .padding(top = 16.dp, start = 16.dp, end = 16.dp, bottom = 8.dp),
      horizontalArrangement = Arrangement.spacedBy(16.dp),
      verticalAlignment = Alignment.CenterVertically
    ) {
      Card(
        modifier = Modifier
          .weight(1f)
          .height(IntrinsicSize.Min),
        colors = CardDefaults.cardColors(containerColor = Color.LightGray)
      ) {
        Column(
          modifier = Modifier.padding(16.dp),
          verticalArrangement = Arrangement.Center
        ) {
          Text(text = "Weight: $formattedWeight")
          //Spacer(modifier = Modifier.height(4.dp))
          Text(text = "Height: $formattedHeight")
        }
      }

      Card(
        modifier = Modifier
          .weight(1f)
          .height(IntrinsicSize.Min),
        colors = CardDefaults.cardColors(containerColor = Color.LightGray)
      ) {
        Column(
          modifier = Modifier.padding(16.dp),
          verticalArrangement = Arrangement.Center
        ) {
          Text(text = "Date of birth:")
          //Spacer(modifier = Modifier.height(4.dp))
          Text(text = formattedDate)
        }
      }
    }

    Card(
      modifier = Modifier
        .fillMaxWidth()
        .padding(horizontal = 16.dp, vertical = 8.dp),
      colors = CardDefaults.cardColors(containerColor = Color.LightGray)
    ) {
      Column(
        modifier = Modifier
          .padding(top = 16.dp, bottom = 16.dp)
          .fillMaxWidth(),
        horizontalAlignment = Alignment.CenterHorizontally
      ) {
        // Labels are not bold in the original image.
        Text(text = "Physique: $formattedPhysique")
        //Spacer(modifier = Modifier.height(8.dp))
        Text(text = "Activity intensity: $formattedActivityIntensity")
        //Spacer(modifier = Modifier.height(8.dp))
        Text(text = "Goal: $formattedGoal")
      }
    }
  }
}