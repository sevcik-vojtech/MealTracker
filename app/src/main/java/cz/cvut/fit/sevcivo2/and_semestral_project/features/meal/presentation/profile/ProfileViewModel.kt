package cz.cvut.fit.sevcivo2.and_semestral_project.features.meal.presentation.profile

import androidx.lifecycle.ViewModel
import cz.cvut.fit.sevcivo2.and_semestral_project.features.meal.presentation.profile.ProfileScreenState.ActivityIntensity
import cz.cvut.fit.sevcivo2.and_semestral_project.features.meal.presentation.profile.ProfileScreenState.Goal
import cz.cvut.fit.sevcivo2.and_semestral_project.features.meal.presentation.profile.ProfileScreenState.Physique
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import java.time.LocalDate
import java.util.Date

class ProfileViewModel : ViewModel() {
  private val _screenStateStream = MutableStateFlow<ProfileScreenState>(
    ProfileScreenState.Empty(
      "",
      "",
      "",
      null,
      null,
      null,
    )
  )
  val screenStateStream get() = _screenStateStream.asStateFlow()

  fun setContent(
    weight: Double,
    height: Double,
    age: Int,
    physique: Physique,
    activityIntensity: ActivityIntensity,
    goal: Goal,
  ){
    _screenStateStream.update{
      ProfileScreenState.Content(
        weight, height, age, physique, activityIntensity, goal
      )
    }
  }

  fun setWeight(weight: Double) {
    if(_screenStateStream.value is ProfileScreenState.Content){
      (_screenStateStream.value as ProfileScreenState.Content).weight = weight
    }
  }
  fun setHeight(height: Double) {
    if(_screenStateStream.value is ProfileScreenState.Content){
      (_screenStateStream.value as ProfileScreenState.Content).height = height
    }
  }
  fun setAge(age: Int) {
    if(_screenStateStream.value is ProfileScreenState.Content){
      (_screenStateStream.value as ProfileScreenState.Content).age = age
    }
  }
  fun setPhysique(physique: Physique?) { _screenStateStream.value.physique = physique }
  fun setActivityIntensity(activity: ActivityIntensity?) { _screenStateStream.value.activityIntensity = activity }
  fun setGoal(goal: Goal?) { _screenStateStream.value.goal = goal }
}

sealed interface ProfileScreenState{
  data class Content(
    var weight: Double,
    var height: Double,
    var age: Int,
    var physique: Physique,
    var activityIntensity: ActivityIntensity,
    var goal: Goal,
    ) : ProfileScreenState

  data class Empty(
    var weight: String,
    var height: String,
    var age: String,
    var physique: Physique?,
    var activityIntensity: ActivityIntensity?,
    var goal: Goal?,
  ) : ProfileScreenState

  enum class Physique(val displayName: String) {
    MASCULINE("masculine"),
    FEMININE("feminine")
  }
  enum class ActivityIntensity(val displayName: String) {
    ATHLETE("athlete"),
    ACTIVE("active"),
    INACTIVE("inactive")
  }
  enum class Goal(val displayName: String) {
    GAIN_MUSCLE("gain muscle"),
    LOOSE_WEIGHT("loose weight"),
    MAINTAIN_PHYSIQUE("maintain physique")
  }
}