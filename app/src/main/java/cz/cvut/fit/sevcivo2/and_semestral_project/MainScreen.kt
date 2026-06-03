package cz.cvut.fit.sevcivo2.and_semestral_project

import androidx.annotation.DrawableRes
import androidx.annotation.StringRes
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.RowScope
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.BottomAppBar
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.derivedStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.navigation3.runtime.rememberNavBackStack
import cz.cvut.fit.sevcivo2.and_semestral_project.core.presentation.ui.BackStackKey
import cz.cvut.fit.sevcivo2.and_semestral_project.core.presentation.ui.Navigation
import kotlin.compareTo
import kotlin.text.compareTo

@Composable
fun MainScreen(){
  val backStack = rememberNavBackStack(BackStackKey.Overview)
  Scaffold(
    modifier = Modifier.fillMaxSize(),
    containerColor = MaterialTheme.colorScheme.primaryContainer,
    contentWindowInsets = WindowInsets(0),
    bottomBar = {
      val currentTabIndex by remember {
        derivedStateOf {
          bottomTabs.indexOfLast { tab -> backStack.contains(tab.backStackKey) }.coerceAtLeast(0)
        }
      }

      val showBottomBar = (backStack.lastOrNull() as? BackStackKey)?.showBottomBar ?: true

      if(showBottomBar) {
        BottomAppBar(containerColor = MaterialTheme.colorScheme.secondaryContainer) {
          bottomTabs.forEachIndexed { index, tab ->
            NavigationBarItem(
              painter = painterResource(id = tab.icon),
              name = stringResource(id = tab.title),
              selected = currentTabIndex == index,
              onClick = {
                val tabKey = tab.backStackKey
                val tabIndex = backStack.indexOfFirst { it == tabKey }
                if (tabIndex >= 0) {
                  // Tab root already in stack — pop everything above it
                  while (backStack.size > tabIndex + 1) {
                    backStack.removeLastOrNull()
                  }
                } else {
                  // Tab root not in stack — pop to Characters, then push new tab
                  while (backStack.size > 1) {
                    backStack.removeLastOrNull()
                  }
                  backStack.add(tabKey)
                }
              }
            )
          }
        }
      }
    }
  ) { contentPadding ->
    Navigation(
      backStack = backStack,
      modifier = Modifier.padding(contentPadding)
    )
  }
}

private data class BottomTab(
  val backStackKey: BackStackKey,
  @StringRes val title: Int,
  @DrawableRes val icon: Int,
)

private val bottomTabs = listOf(
  BottomTab(BackStackKey.Overview, R.string.overview_title, R.drawable.meal),
  BottomTab(BackStackKey.Profile, R.string.profile_title, R.drawable.profile),
)

@Composable
private fun RowScope.NavigationBarItem(
  painter: Painter,
  name: String,
  selected: Boolean,
  onClick: () -> Unit,
) {
  val contentColor = if (selected) {
    MaterialTheme.colorScheme.outlineVariant
  } else {
    MaterialTheme.colorScheme.onTertiary
  }

  NavigationBarItem(
    selected = selected,
    onClick = onClick,
    colors = NavigationBarItemDefaults.colors(
      indicatorColor = MaterialTheme.colorScheme.onPrimaryContainer,
    ),
    icon = {
      Icon(painter = painter, contentDescription = null, tint = contentColor)
    },
    label = {
      Text(text = name, style = MaterialTheme.typography.labelMedium, color = contentColor)
    }
  )
}













