import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Window
import androidx.compose.ui.window.application
import androidx.compose.ui.window.rememberWindowState
import com.smartclinic.di.appModule
import com.smartclinic.presentation.components.Screen
import com.smartclinic.presentation.components.Sidebar
import com.smartclinic.presentation.screens.DashboardScreen
import com.smartclinic.presentation.screens.PatientScreen
import com.smartclinic.presentation.theme.ClinicTheme
import com.smartclinic.presentation.theme.SterileGray
import com.smartclinic.presentation.viewmodel.DashboardViewModel
import com.smartclinic.presentation.viewmodel.PatientViewModel
import org.koin.compose.koinInject
import org.koin.core.context.startKoin

fun main() = application {
    startKoin {
        modules(appModule)
    }

    Window(
        onCloseRequest = ::exitApplication,
        title = "Smart Clinic HMS",
        state = rememberWindowState(width = 1280.dp, height = 800.dp)
    ) {
        ClinicTheme {
            MainScreen()
        }
    }
}

@Composable
fun MainScreen() {
    var currentScreen by remember { mutableStateOf(Screen.Dashboard) }

    val dashboardViewModel: DashboardViewModel = koinInject()
    val patientViewModel: PatientViewModel = koinInject()

    Row(Modifier.fillMaxSize().background(SterileGray)) {
        Sidebar(currentScreen) { currentScreen = it }

        Box(Modifier.fillMaxSize()) {
            when (currentScreen) {
                Screen.Dashboard -> DashboardScreen(dashboardViewModel)
                Screen.Patients -> PatientScreen(patientViewModel)
                Screen.Appointments -> {
                    Text("Appointments Screen coming soon...", modifier = Modifier.padding(40.dp))
                }
            }
        }
    }
}
