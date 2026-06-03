package cz.cvut.fit.sevcivo2.and_semestral_project.core.presentation.ui

import androidx.navigation3.runtime.NavKey
import kotlinx.serialization.Serializable

sealed class BackStackKey : NavKey{
  open val showBottomBar: Boolean = true

  @Serializable
  data object Overview : BackStackKey()

  @Serializable
  data object AddMeal : BackStackKey() {
    override val showBottomBar = false
  }

  @Serializable
  data object Profile : BackStackKey()

}