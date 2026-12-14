package edu.umn.cs.csci3081w.zhan9303.android.tasks

import android.os.Bundle
import androidx.activity.viewModels
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import edu.umn.cs.csci3081w.zhan9303.android.tasks.ui.theme.CeliaTasksTheme
import edu.umn.cs.csci3081w.zhan9303.android.tasks.ui.home.TasksScreen
import edu.umn.cs.csci3081w.zhan9303.android.tasks.ui.theme.MiuixAppTheme
import edu.umn.cs.csci3081w.zhan9303.android.tasks.ui.home.TaskViewModel

class MainActivity : ComponentActivity() {

    private val taskViewModel: TaskViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        window.isNavigationBarContrastEnforced = false

        setContent {
            MiuixAppTheme {
                TasksScreen(
                    viewModel = taskViewModel
                )
            }
        }
    }
}

@Composable
fun Greeting(name: String, modifier: Modifier = Modifier) {
    Text(
        text = "Hello $name!",
        modifier = modifier
    )
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    CeliaTasksTheme {
        Greeting("Android")
    }
}
