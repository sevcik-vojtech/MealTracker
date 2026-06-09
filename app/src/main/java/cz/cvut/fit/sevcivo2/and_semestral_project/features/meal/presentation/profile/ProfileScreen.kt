package cz.cvut.fit.sevcivo2.and_semestral_project.features.meal.presentation.profile

import android.os.Build
import androidx.annotation.RequiresApi
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.IntrinsicSize
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.MoreVert
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.DatePicker
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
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
import java.time.LocalDate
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
        screenState,
        contentPadding
      )
      is ProfileScreenState.Content -> ContentState(
        screenState.weight,
        screenState.height,
        screenState.age,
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
  screenState: ProfileScreenState,
  contentPadding: PaddingValues
){
  if(screenState is ProfileScreenState.Empty){
    Column(
      modifier = Modifier
        .padding(contentPadding)
    ) {
      Row(
        verticalAlignment = Alignment.CenterVertically
      ) {
        Text(stringResource(id = R.string.weight))
        AttributeTextField(
          text = screenState.weight,
          onQueryChange = viewModel::setWeight
        )
      }
      Row(
        verticalAlignment = Alignment.CenterVertically
      ) {
        Text(stringResource(id = R.string.height))
        AttributeTextField(
          text = screenState.height,
          onQueryChange = viewModel::setHeight
        )
      }
      Row(
        verticalAlignment = Alignment.CenterVertically
      ) {
        Text(stringResource(id = R.string.age))
        AttributeTextField(
          text = screenState.age,
          onQueryChange = viewModel::setAge
        )
      }
      Row(
        verticalAlignment = Alignment.CenterVertically
      ) {
        Text(stringResource(id = R.string.physique))
        PhysiqueDropdown(viewModel)
      }
      Row(
        verticalAlignment = Alignment.CenterVertically
      ) {
        Text(stringResource(id = R.string.activity))
        ActivityDropdown(viewModel)
      }
      Row(
        verticalAlignment = Alignment.CenterVertically
      ) {
        Text(stringResource(id = R.string.goal))
        GoalDropdown(viewModel)
      }
      Button(
        onClick = {
          if(screenState.weight.toDoubleOrNull() != null &&
            screenState.height.toDoubleOrNull() != null &&
            screenState.age.toIntOrNull() != null &&
            screenState.physique != null &&
            screenState.activityIntensity != null &&
            screenState.goal != null){
            viewModel.setContent(
              screenState.weight.toDoubleOrNull()!!,
              screenState.height.toDoubleOrNull()!!,
              screenState.age.toIntOrNull()!!,
              screenState.physique!!,
              screenState.activityIntensity!!,
              screenState.goal!!)
          }
        },
      ) {
        Text(stringResource(R.string.profile_fillout_button))
      }
    }
  }

}

@Composable
private fun AttributeTextField(
  text: String,
  onQueryChange: (String) -> Unit,
  placeholder: String = ""
) {
  TextField(
    modifier = Modifier.fillMaxWidth(),
    value = text,
    onValueChange = onQueryChange,
    placeholder = {
      Text(
        text = placeholder,
        style = MaterialTheme.typography.bodySmall,
        color = GreyNeutral,
      )
    },
    textStyle = MaterialTheme.typography.bodyMedium,
  )
}

@Composable
fun PhysiqueDropdown(viewModel: ProfileViewModel) {
  var expanded by remember { mutableStateOf(false) }
  Box(
    modifier = Modifier
      .padding(16.dp)
  ) {
    IconButton(onClick = { expanded = !expanded }) {
      Icon(Icons.Default.MoreVert, contentDescription = "More options")
    }
    DropdownMenu(
      expanded = expanded,
      onDismissRequest = { expanded = false }
    ) {
      DropdownMenuItem(
        text = { Text(Physique.MASCULINE.displayName) },
        onClick = {
          viewModel.setPhysique(Physique.MASCULINE)
          expanded = false
        }
      )
      DropdownMenuItem(
        text = { Text(Physique.FEMININE.displayName) },
        onClick = {
          viewModel.setPhysique(Physique.FEMININE)
          expanded = false
        }
      )
    }
  }
}

@Composable
fun ActivityDropdown(viewModel: ProfileViewModel) {
  var expanded by remember { mutableStateOf(false) }
  Box(
    modifier = Modifier
      .padding(16.dp)
  ) {
    IconButton(onClick = { expanded = !expanded }) {
      Icon(Icons.Default.MoreVert, contentDescription = "More options")
    }
    DropdownMenu(
      expanded = expanded,
      onDismissRequest = { expanded = false }
    ) {
      DropdownMenuItem(
        text = { Text(ActivityIntensity.ATHLETE.displayName) },
        onClick = {
          viewModel.setActivityIntensity(ActivityIntensity.ATHLETE)
          expanded = false
        }
      )
      DropdownMenuItem(
        text = { Text(ActivityIntensity.ACTIVE.displayName) },
        onClick = {
          viewModel.setActivityIntensity(ActivityIntensity.ACTIVE)
          expanded = false
        }
      )
      DropdownMenuItem(
        text = { Text(ActivityIntensity.INACTIVE.displayName) },
        onClick = {
          viewModel.setActivityIntensity(ActivityIntensity.INACTIVE)
          expanded = false
        }
      )
    }
  }
}

@Composable
fun GoalDropdown(viewModel: ProfileViewModel) {
  var expanded by remember { mutableStateOf(false) }
  Box(
    modifier = Modifier
      .padding(16.dp)
  ) {
    IconButton(onClick = { expanded = !expanded }) {
      Icon(Icons.Default.MoreVert, contentDescription = "More options")
    }
    DropdownMenu(
      expanded = expanded,
      onDismissRequest = { expanded = false }
    ) {
      DropdownMenuItem(
        text = { Text(Goal.LOOSE_WEIGHT.displayName) },
        onClick = {
          viewModel.setGoal(Goal.LOOSE_WEIGHT)
          expanded = false
        }
      )
      DropdownMenuItem(
        text = { Text(Goal.GAIN_MUSCLE.displayName) },
        onClick = {
          viewModel.setGoal(Goal.GAIN_MUSCLE)
          expanded = false
        }
      )
      DropdownMenuItem(
        text = { Text(Goal.MAINTAIN_PHYSIQUE.displayName) },
        onClick = {
          viewModel.setGoal(Goal.MAINTAIN_PHYSIQUE)
          expanded = false
        }
      )
    }
  }
}

@Composable
fun ContentState(
  weight: Double?,
  height: Double?,
  age: Int?,
  physique: Physique?,
  activityIntensity: ActivityIntensity?,
  goal: Goal?,
  contentPadding: PaddingValues,
){
  val numberFormatter = java.text.DecimalFormat("#.0 kg").apply {
    decimalFormatSymbols = java.text.DecimalFormatSymbols.getInstance().apply {
      decimalSeparator = '.'
    }
  }

  val formattedWeight = numberFormatter.format(weight)
  val formattedHeight = numberFormatter.format(height).replace(" kg", " cm") // reuse formatter for height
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
          Text(text = stringResource(R.string.weight) + "$formattedWeight")
          Text(text = stringResource(R.string.height) + "$formattedHeight")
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
          Text(text = stringResource(R.string.age))
          Text(text = age.toString())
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
        Text(text = stringResource(R.string.physique) + "$formattedPhysique")
        Text(text = stringResource(R.string.activity) + "$formattedActivityIntensity")
        Text(text = stringResource(R.string.goal) + "$formattedGoal")
      }
    }
  }
}