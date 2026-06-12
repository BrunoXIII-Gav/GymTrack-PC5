package upch.bpaolo.gymtrack.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import upch.bpaolo.gymtrack.data.WorkoutRoutine
import upch.bpaolo.gymtrack.data.WorkoutRoutineProvider
import upch.bpaolo.gymtrack.ui.theme.GymTrackTheme

@Composable
fun DetailsScreen(
    routine: WorkoutRoutine,
    contentPadding: PaddingValues,
    onBackToSummary: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(contentPadding)
            .padding(20.dp),
        verticalArrangement = Arrangement.spacedBy(18.dp)
    ) {
        Text(
            text = "Detalle del entrenamiento",
            style = MaterialTheme.typography.headlineSmall,
            fontWeight = FontWeight.Bold
        )
        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(24.dp),
            colors = CardDefaults.cardColors(
                containerColor = MaterialTheme.colorScheme.surfaceVariant
            )
        ) {
            Column(
                modifier = Modifier.padding(20.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Text(
                    text = "Lista de ejercicios",
                    style = MaterialTheme.typography.titleLarge
                )
                Text(
                    text = routine.exercises.joinToString(separator = "\n"),
                    style = MaterialTheme.typography.bodyLarge
                )
            }
        }
        Button(
            onClick = onBackToSummary,
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(16.dp)
        ) {
            Text(
                text = "Regresar al Resumen",
                style = MaterialTheme.typography.titleMedium
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun DetailsScreenPreview() {
    GymTrackTheme {
        DetailsScreen(
            routine = WorkoutRoutineProvider.mondayRoutine,
            contentPadding = PaddingValues(),
            onBackToSummary = {}
        )
    }
}
