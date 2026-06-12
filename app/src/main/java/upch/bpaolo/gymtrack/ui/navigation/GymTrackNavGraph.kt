package upch.bpaolo.gymtrack.ui.navigation

import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import upch.bpaolo.gymtrack.data.WorkoutRoutineProvider
import upch.bpaolo.gymtrack.ui.screens.DetailsScreen
import upch.bpaolo.gymtrack.ui.screens.HomeScreen
import upch.bpaolo.gymtrack.ui.theme.GymTrackTheme

@Composable
fun GymTrackNavGraph() {
    val navController = rememberNavController()
    val routine = WorkoutRoutineProvider.mondayRoutine

    Scaffold { innerPadding ->
        NavHost(
            navController = navController,
            startDestination = GymTrackDestination.Home.route,
            modifier = Modifier
        ) {
            composable(GymTrackDestination.Home.route) {
                HomeScreen(
                    routine = routine,
                    contentPadding = innerPadding,
                    onViewExercises = {
                        navController.navigate(GymTrackDestination.Details.route)
                    }
                )
            }
            composable(GymTrackDestination.Details.route) {
                DetailsScreen(
                    routine = routine,
                    contentPadding = innerPadding,
                    onBackToSummary = {
                        navController.popBackStack()
                    }
                )
            }
        }
    }
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
private fun GymTrackNavGraphPreview() {
    GymTrackTheme {
        GymTrackNavGraph()
    }
}
