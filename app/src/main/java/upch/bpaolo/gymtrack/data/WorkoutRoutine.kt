package upch.bpaolo.gymtrack.data

data class WorkoutRoutine(
    val dayTitle: String,
    val focus: String,
    val exercises: List<String>
)

object WorkoutRoutineProvider {
    val mondayRoutine = WorkoutRoutine(
        dayTitle = "Rutina del Lunes",
        focus = "Pecho y Triceps",
        exercises = listOf(
            "1. Press de banca: 4x12",
            "2. Aperturas con mancuernas: 3x15",
            "3. Fondos en paralelas: 3x12",
            "4. Extension de triceps en polea: 4x15"
        )
    )
}
