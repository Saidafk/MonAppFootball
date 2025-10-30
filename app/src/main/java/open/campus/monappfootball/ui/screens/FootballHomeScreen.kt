package open.campus.monappfootball.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import open.campus.monappfootball.ui.components.*

// Écran d'accueil de l'application
@Composable
fun FootballHomeScreen(onSeeDetailsClick: () -> Unit) {
    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFF0A1929))
    ) {
        // En-tête
        item { HeaderSection() }

        // Équipes populaires
        item {
            Spacer(Modifier.height(24.dp))
            SectionTitle("Équipes Populaires")
            FavoriteTeamsRow()
        }

        // Joueurs vedettes
        item {
            Spacer(Modifier.height(24.dp))
            SectionTitle("Joueurs Vedettes")
            PlayersGrid()
        }

        // Actualités
        item {
            Spacer(Modifier.height(24.dp))
            SectionTitle("Actualités Football")
            NewsSection()
        }

        // Bouton vers le classement
        item {
            Spacer(Modifier.height(24.dp))
            Button(
                onClick = onSeeDetailsClick,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp)
            ) {
                Text(text = "Voir le classement")
            }
        }
    }
}