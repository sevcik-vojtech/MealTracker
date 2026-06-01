package cz.cvut.fit.sevcivo2.and_semestral_project

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import cz.cvut.fit.sevcivo2.and_semestral_project.core.presentation.ui.theme.AND_semestral_projectTheme

class MainActivity : ComponentActivity() {
  override fun onCreate(savedInstanceState: Bundle?) {
    super.onCreate(savedInstanceState)
    enableEdgeToEdge()
    setContent {
      AND_semestral_projectTheme {
        MainScreen()
      }
    }
  }
}
