package upch.bpaolo.gymtrack.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import upch.bpaolo.gymtrack.data.WorkoutRoutine
import upch.bpaolo.gymtrack.data.WorkoutRoutineProvider
import upch.bpaolo.gymtrack.ui.theme.GymTrackTheme

@Composable
fun HomeScreen(
    routine: WorkoutRoutine,
    contentPadding: PaddingValues,
    onViewExercises: () -> Unit
) {
    var routineCompleted by remember { mutableStateOf(false) }
    val actionShape = if (routineCompleted) RoundedCornerShape(20.dp) else RoundedCornerShape(12.dp)
    val actionColors = if (routineCompleted) {
        ButtonDefaults.buttonColors(
            containerColor = MaterialTheme.colorScheme.tertiary,
            contentColor = MaterialTheme.colorScheme.onTertiary
        )
    } else {
        ButtonDefaults.buttonColors(
            containerColor = MaterialTheme.colorScheme.primary,
            contentColor = MaterialTheme.colorScheme.onPrimary
        )
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(
                brush = Brush.verticalGradient(
                    colors = listOf(
                        MaterialTheme.colorScheme.surface,
                        MaterialTheme.colorScheme.primary.copy(alpha = 0.08f)
                    )
                )
            )
            .padding(contentPadding)
            .padding(20.dp)
    ) {
        Column(
            modifier = Modifier.fillMaxWidth(),
            verticalArrangement = Arrangement.spacedBy(18.dp)
        ) {
            Text(
                text = routine.dayTitle,
                style = MaterialTheme.typography.headlineMedium,
                fontWeight = FontWeight.Bold
            )
            Text(
                text = "Enfoque del entrenamiento: ${routine.focus}",
                style = MaterialTheme.typography.titleMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(28.dp),
                colors = CardDefaults.cardColors(
                    containerColor = MaterialTheme.colorScheme.secondaryContainer
                )
            ) {
                Column(
                    modifier = Modifier.padding(20.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    Text(
                        text = if (routineCompleted) "Rutina de hoy completada" else "Rutina pendiente",
                        style = MaterialTheme.typography.titleLarge,
                        fontWeight = FontWeight.SemiBold
                    )
                    Text(
                        text = if (routineCompleted) {
                            "Rutina de Pecho y Triceps completado, hasta pasado mañana."
                        } else {
                            "Rutina pendiente de Pecho y Triceps para el dia de hoy, completala ahora."
                        },
                        style = MaterialTheme.typography.bodyLarge
                    )
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        Surface(
                            modifier = Modifier.size(14.dp),
                            shape = RoundedCornerShape(50),
                            color = if (routineCompleted) {
                                MaterialTheme.colorScheme.tertiary
                            } else {
                                MaterialTheme.colorScheme.primary
                            }
                        ) {}
                        Text(
                            text = if (routineCompleted) "Estado: completada" else "Estado: pendiente",
                            style = MaterialTheme.typography.bodyMedium
                        )
                    }
                }
            }
            Button(
                onClick = { routineCompleted = !routineCompleted },
                modifier = Modifier.fillMaxWidth(),
                shape = actionShape,
                colors = actionColors
            ) {
                Text(
                    text = if (routineCompleted) "Rutina Completada!" else "Marcar como Completada",
                    style = MaterialTheme.typography.titleMedium
                )
            }
            TextButton(
                onClick = onViewExercises,
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(
                    text = "Ver Ejercicios",
                    style = MaterialTheme.typography.titleMedium
                )
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun HomeScreenPreview() {
    GymTrackTheme {
        HomeScreen(
            routine = WorkoutRoutineProvider.mondayRoutine,
            contentPadding = PaddingValues(),
            onViewExercises = {}
        )
    }
}
