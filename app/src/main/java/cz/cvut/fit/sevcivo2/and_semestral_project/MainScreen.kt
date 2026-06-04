package cz.cvut.fit.sevcivo2.and_semestral_project

import androidx.annotation.DrawableRes
import androidx.annotation.StringRes
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.RowScope
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.BottomAppBar
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.derivedStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.navigation3.runtime.rememberNavBackStack
import cz.cvut.fit.sevcivo2.and_semestral_project.core.presentation.ui.BackStackKey
import cz.cvut.fit.sevcivo2.and_semestral_project.core.presentation.ui.Navigation
import cz.cvut.fit.sevcivo2.and_semestral_project.core.presentation.ui.theme.Grey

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
        BottomAppBar(
          containerColor = Grey,
          contentPadding = PaddingValues(horizontal = 12.dp),
          tonalElevation = 0.dp
        ) {
          bottomTabs.forEachIndexed { index, tab ->
            val selected = currentTabIndex == index
            NavigationBarItem(
              label = null,
              alwaysShowLabel = false,
              colors = NavigationBarItemDefaults.colors(
                indicatorColor = Color.Transparent, // Makes the default pill invisible
                selectedIconColor = Color.Black,
                unselectedIconColor = Color.Black
              ),
              selected = selected,
              onClick = {
                val tabKey = tab.backStackKey
                val tabIndex = backStack.indexOfFirst { it == tabKey }
                if (tabIndex >= 0) {
                  while (backStack.size > tabIndex + 1) {
                    backStack.removeLastOrNull()
                  }
                } else {
                  while (backStack.size > 1) {
                    backStack.removeLastOrNull()
                  }
                  backStack.add(tabKey)
                }
              },
              icon = {
                // Custom selected state
                if (selected) {
                  Surface(
                    modifier = Modifier.size(60.dp), // Adjust size as needed
                    color = Color(0xFFC0C0C0), // Darker gray background
                    shape = RoundedCornerShape(12.dp) // Rounded corners
                  ) {
                    Box(contentAlignment = Alignment.Center) {
                      Icon(
                        painter = painterResource(id = tab.icon),
                        contentDescription = null,
                        tint = Color.Black,
                        modifier = Modifier.size(50.dp)
                      )
                    }
                  }
                }
                else {
                  // Custom unselected state
                  Icon(
                    painter = painterResource(id = tab.icon),
                    contentDescription = null,
                    tint = Color.Black,
                    modifier = Modifier.size(50.dp)
                  )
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
  @DrawableRes val icon: Int,
)

private val bottomTabs = listOf(
  BottomTab(BackStackKey.Overview,  R.drawable.meal),
  BottomTab(BackStackKey.Profile, R.drawable.profile),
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













