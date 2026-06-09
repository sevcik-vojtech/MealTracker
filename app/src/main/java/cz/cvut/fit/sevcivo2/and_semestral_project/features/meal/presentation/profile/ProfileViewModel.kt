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

  /*
    Lada Vagner would personally throw me out of the school
    if he saw this, to punish myself, I will not have virzinko today :(
  */


  fun setWeight(weight: Double) {
    if(_screenStateStream.value is ProfileScreenState.Content){
      (_screenStateStream.value as ProfileScreenState.Content).weight = weight
    }
  }

  fun setWeight(weight: String) {
    _screenStateStream.update {
      ProfileScreenState.Empty(
        weight,
        (_screenStateStream.value as ProfileScreenState.Empty).height,
        (_screenStateStream.value as ProfileScreenState.Empty).age,
        (_screenStateStream.value as ProfileScreenState.Empty).physique,
        (_screenStateStream.value as ProfileScreenState.Empty).activityIntensity,
        (_screenStateStream.value as ProfileScreenState.Empty).goal
      )
    }
  }

  fun setHeight(height: Double) {
    if(_screenStateStream.value is ProfileScreenState.Content){
      (_screenStateStream.value as ProfileScreenState.Content).height = height
    }
  }

  fun setHeight(height: String) {
    _screenStateStream.update {
      ProfileScreenState.Empty(
        (_screenStateStream.value as ProfileScreenState.Empty).weight,
        height,
        (_screenStateStream.value as ProfileScreenState.Empty).age,
        (_screenStateStream.value as ProfileScreenState.Empty).physique,
        (_screenStateStream.value as ProfileScreenState.Empty).activityIntensity,
        (_screenStateStream.value as ProfileScreenState.Empty).goal
      )
    }
  }

  fun setAge(age: Int) {
    if(_screenStateStream.value is ProfileScreenState.Content){
      (_screenStateStream.value as ProfileScreenState.Content).age = age
    }
  }

  fun setAge(age: String) {
    _screenStateStream.update {
      ProfileScreenState.Empty(
        (_screenStateStream.value as ProfileScreenState.Empty).weight,
        (_screenStateStream.value as ProfileScreenState.Empty).height,
        age,
        (_screenStateStream.value as ProfileScreenState.Empty).physique,
        (_screenStateStream.value as ProfileScreenState.Empty).activityIntensity,
        (_screenStateStream.value as ProfileScreenState.Empty).goal
      )
    }
  }

  fun setPhysique(physique: Physique?) {
    if(_screenStateStream.value is ProfileScreenState.Empty){
      (_screenStateStream.value as ProfileScreenState.Empty).physique = physique
    }
    else if(_screenStateStream.value is ProfileScreenState.Content &&
      physique != null){
      (_screenStateStream.value as ProfileScreenState.Content).physique = physique
    }
  }

  fun setActivityIntensity(activity: ActivityIntensity?) {
    if(_screenStateStream.value is ProfileScreenState.Empty){
      (_screenStateStream.value as ProfileScreenState.Empty).activityIntensity = activity
    }
    else if(_screenStateStream.value is ProfileScreenState.Content &&
      activity != null){
      (_screenStateStream.value as ProfileScreenState.Content).activityIntensity = activity
    }
  }

  fun setGoal(goal: Goal?) {
    if(_screenStateStream.value is ProfileScreenState.Empty) {
      (_screenStateStream.value as ProfileScreenState.Empty).goal = goal
    }
    else if(_screenStateStream.value is ProfileScreenState.Content &&
      goal != null) {
      (_screenStateStream.value as ProfileScreenState.Content).goal = goal
    }
  }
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