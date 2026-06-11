package cz.cvut.fit.sevcivo2.and_semestral_project.features.meal.presentation.profile

import androidx.lifecycle.ViewModel
import cz.cvut.fit.sevcivo2.and_semestral_project.features.meal.presentation.profile.ProfileScreenState.ActivityIntensity
import cz.cvut.fit.sevcivo2.and_semestral_project.features.meal.presentation.profile.ProfileScreenState.Goal
import cz.cvut.fit.sevcivo2.and_semestral_project.features.meal.presentation.profile.ProfileScreenState.Physique
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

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

  /*
    Getters return null if the user hasn't given their profile info yet
  */

  fun getWeight() : Double? {
    if(_screenStateStream.value is ProfileScreenState.Content){
      return (_screenStateStream.value as ProfileScreenState.Content).weight
    }
    return null
  }

  fun getHeight() : Double? {
    if(_screenStateStream.value is ProfileScreenState.Content){
      return (_screenStateStream.value as ProfileScreenState.Content).height
    }
    return null
  }

  fun getAge() : Int? {
    if(_screenStateStream.value is ProfileScreenState.Content){
      return (_screenStateStream.value as ProfileScreenState.Content).age
    }
    return null
  }

  fun getPhysique() : Physique? {
    if(_screenStateStream.value is ProfileScreenState.Content){
      return (_screenStateStream.value as ProfileScreenState.Content).physique
    }
    return null
  }

  fun getActivity() : ActivityIntensity? {
    if(_screenStateStream.value is ProfileScreenState.Content){
      return (_screenStateStream.value as ProfileScreenState.Content).activityIntensity
    }
    return null
  }

  fun getGoal() : Goal? {
    if(_screenStateStream.value is ProfileScreenState.Content){
      return (_screenStateStream.value as ProfileScreenState.Content).goal
    }
    return null
  }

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
    This is probably just bad design, maybe
    it should be split into two screens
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
    _screenStateStream.update {
      when (_screenStateStream.value){
        is ProfileScreenState.Empty -> {
          ProfileScreenState.Empty(
            (_screenStateStream.value as ProfileScreenState.Empty).weight,
            (_screenStateStream.value as ProfileScreenState.Empty).height,
            (_screenStateStream.value as ProfileScreenState.Empty).age,
            physique,
            (_screenStateStream.value as ProfileScreenState.Empty).activityIntensity,
            (_screenStateStream.value as ProfileScreenState.Empty).goal
          )
        }
        is ProfileScreenState.Content -> {
          ProfileScreenState.Content(
            (_screenStateStream.value as ProfileScreenState.Content).weight,
            (_screenStateStream.value as ProfileScreenState.Content).height,
            (_screenStateStream.value as ProfileScreenState.Content).age,
            physique!!, // There's no way to set this to null through the ui, so it should be fine
            (_screenStateStream.value as ProfileScreenState.Content).activityIntensity,
            (_screenStateStream.value as ProfileScreenState.Content).goal
          )
        }
      }
    }
  }

  fun setActivityIntensity(activity: ActivityIntensity?) {
    _screenStateStream.update {
      when (_screenStateStream.value){
        is ProfileScreenState.Empty -> {
          ProfileScreenState.Empty(
            (_screenStateStream.value as ProfileScreenState.Empty).weight,
            (_screenStateStream.value as ProfileScreenState.Empty).height,
            (_screenStateStream.value as ProfileScreenState.Empty).age,
            (_screenStateStream.value as ProfileScreenState.Empty).physique,
            activity,
            (_screenStateStream.value as ProfileScreenState.Empty).goal
          )
        }
        is ProfileScreenState.Content -> {
          ProfileScreenState.Content(
            (_screenStateStream.value as ProfileScreenState.Content).weight,
            (_screenStateStream.value as ProfileScreenState.Content).height,
            (_screenStateStream.value as ProfileScreenState.Content).age,
            (_screenStateStream.value as ProfileScreenState.Content).physique,
            activity!!,
            (_screenStateStream.value as ProfileScreenState.Content).goal
          )
        }
      }
    }
  }

  fun setGoal(goal: Goal?) {
    _screenStateStream.update {
      when (_screenStateStream.value){
        is ProfileScreenState.Empty -> {
          ProfileScreenState.Empty(
            (_screenStateStream.value as ProfileScreenState.Empty).weight,
            (_screenStateStream.value as ProfileScreenState.Empty).height,
            (_screenStateStream.value as ProfileScreenState.Empty).age,
            (_screenStateStream.value as ProfileScreenState.Empty).physique,
            (_screenStateStream.value as ProfileScreenState.Empty).activityIntensity,
            goal
          )
        }
        is ProfileScreenState.Content -> {
          ProfileScreenState.Content(
            (_screenStateStream.value as ProfileScreenState.Content).weight,
            (_screenStateStream.value as ProfileScreenState.Content).height,
            (_screenStateStream.value as ProfileScreenState.Content).age,
            (_screenStateStream.value as ProfileScreenState.Content).physique,
            (_screenStateStream.value as ProfileScreenState.Content).activityIntensity,
            goal!!
          )
        }
      }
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