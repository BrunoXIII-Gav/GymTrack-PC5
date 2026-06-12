package upch.bpaolo.gymtrack.ui.navigation

sealed class GymTrackDestination(val route: String) {
    data object Home : GymTrackDestination("home")
    data object Details : GymTrackDestination("details")
}
