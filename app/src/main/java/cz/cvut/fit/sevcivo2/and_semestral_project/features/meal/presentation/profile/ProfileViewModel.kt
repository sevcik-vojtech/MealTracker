package cz.cvut.fit.sevcivo2.and_semestral_project.features.meal.presentation.profile

import androidx.lifecycle.ViewModel
import cz.cvut.fit.sevcivo2.and_semestral_project.features.meal.presentation.profile.ProfileScreenState.ActivityIntensity
import cz.cvut.fit.sevcivo2.and_semestral_project.features.meal.presentation.profile.ProfileScreenState.Goal
import cz.cvut.fit.sevcivo2.and_semestral_project.features.meal.presentation.profile.ProfileScreenState.Physique
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import java.util.Date

class ProfileViewModel : ViewModel() {
  private val _screenStateStream = MutableStateFlow<ProfileScreenState>(
    ProfileScreenState.Empty(
      null,
      null,
      null,
      null,
      null,
      null,
    )
  )
  val screenStateStream get() = _screenStateStream.asStateFlow()

  fun setContent(
    weight: Double,
    height: Double,
    dateOfBirth: Date,
    physique: Physique,
    activityIntensity: ActivityIntensity,
    goal: Goal,
  ){
    _screenStateStream.update{
      ProfileScreenState.Content(
        weight, height, dateOfBirth, physique, activityIntensity, goal
      )
    }
  }

  fun setWeight(weight: Double?) { _screenStateStream.value.weight = weight }
  fun setHeight(height: Double?) { _screenStateStream.value.height = height }
  fun setDateOfBirth(date: Date?) { _screenStateStream.value.dateOfBirth = date }
  fun setPhysique(physique: Physique?) { _screenStateStream.value.physique = physique }
  fun setActivityIntensity(activity: ActivityIntensity?) { _screenStateStream.value.activityIntensity = activity }
  fun setGoal(goal: Goal?) { _screenStateStream.value.goal = goal }
}

sealed interface ProfileScreenState{
  var weight: Double?
  var height: Double?
  var dateOfBirth: Date?
  var physique: Physique?
  var activityIntensity: ActivityIntensity?
  var goal: Goal?

  /*
    Attributes of the content state aren't supposed to be nullable,
    however I haven't found a way to not make them the same as in the
    empty state without causing the setters to explode in size
  */
  data class Content(
    override var weight: Double?,
    override var height: Double?,
    override var dateOfBirth: Date?,
    override var physique: Physique?,
    override var activityIntensity: ActivityIntensity?,
    override var goal: Goal?,
    ) : ProfileScreenState

  data class Empty(
    override var weight: Double?,
    override var height: Double?,
    override var dateOfBirth: Date?,
    override var physique: Physique?,
    override var activityIntensity: ActivityIntensity?,
    override var goal: Goal?,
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