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
    /*ProfileScreenState.Empty(
      "",
      "",
      "",
      null,
      null,
      null,
    )*/
    ProfileScreenState.Content( // For Testing
      74.4,
      181.1,
      23,
      Physique.MASCULINE,
      ActivityIntensity.ACTIVE,
      Goal.GAIN_MUSCLE
    )
  )
  val screenStateStream get() = _screenStateStream.asStateFlow()

  /*
    Getters return null if the user hasn't given their profile info yet
  */

  // Returns recommended daily calorie intake in kcal
  fun getRecommendedCalories() : Double {
    if(_screenStateStream.value !is ProfileScreenState.Content){
      return 0.0
    }

    val weight = (_screenStateStream.value as ProfileScreenState.Content).weight
    val height = (_screenStateStream.value as ProfileScreenState.Content).height
    val age = (_screenStateStream.value as ProfileScreenState.Content).age
    val physique = (_screenStateStream.value as ProfileScreenState.Content).physique
    val activity = (_screenStateStream.value as ProfileScreenState.Content).activityIntensity
    val goal = (_screenStateStream.value as ProfileScreenState.Content).goal
    var recCal = 0.0
    // Basal metabolic rate
    if(physique == Physique.MASCULINE){
      recCal = 10 * weight + 6.25 * height - 5 * age + 5
    }
    else if (physique == Physique.FEMININE) {
      recCal = 10 * weight + 6.25 * height - 5 * age - 161
    }
    if(activity == ActivityIntensity.ATHLETE){
      recCal *= 1.2
    }
    else if(activity == ActivityIntensity.ACTIVE){
      recCal *= 1.1
    }
    // No change for INACTIVE activityIntensity
    if(goal == Goal.LOOSE_WEIGHT){
      recCal *= 0.9
    }
    // No change for GAIN_MUSCLE and MAINTAIN_PHYSIQUE
    return recCal
  }

  // Returns recommended daily fiber intake in grams
  fun getRecommendedFiber() : Double {
    return (getRecommendedCalories() / 1000) * 14
  }

  // Sadly, no amount of alcohol greater than 0 is healthy
  fun getRecommendedAlcohol() : Double {
    return 0.0
  }

  // Returns recommended daily protein intake in grams
  // TODO return values are too low
  fun getRecommendedProtein() : Double {
    if(_screenStateStream.value !is ProfileScreenState.Content){
      return 0.0
    }

    val age = (_screenStateStream.value as ProfileScreenState.Content).age
    val physique = (_screenStateStream.value as ProfileScreenState.Content).physique
    val goal = (_screenStateStream.value as ProfileScreenState.Content).goal
    var recProtein = 0.0

    if(age <= 3){
      return 13.0
    }
    else if(age <= 8){
      return 19.0
    }
    else if(age <= 13){
      return 34.0
    }
    if(physique == Physique.MASCULINE){
      if(age <= 18){
        recProtein = 52.0
      }
      else {
        recProtein = 56.0
      }
    }
    else if(physique == Physique.FEMININE){
      recProtein = 46.0
    }
    if(goal == Goal.GAIN_MUSCLE){
      recProtein *= 1.1
    }

    return recProtein
  }

  // Returns recommended daily sugar intake in grams
  fun getRecommendedSugar() : Double {
    if(_screenStateStream.value !is ProfileScreenState.Content){
      return 0.0
    }

    val age = (_screenStateStream.value as ProfileScreenState.Content).age

    return if(age < 1){
      10.0
    } else if(age < 3){
      14.0
    } else if(age < 6){
      19.0
    } else if(age < 10){
      24.0
    } else{
      30.0
    }
  }

  fun getRecommendedFat() : Double {
    if(_screenStateStream.value !is ProfileScreenState.Content){
      return 0.0
    }

    val age = (_screenStateStream.value as ProfileScreenState.Content).age
    val recCal = getRecommendedCalories()

    return if(age < 3){
      recCal * 0.4
    } else{
      recCal * 0.35
    }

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