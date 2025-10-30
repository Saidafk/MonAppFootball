package open.campus.monappfootball.ui.screens

import android.app.Activity
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import open.campus.monappfootball.model.RankingTeam

/**
 * Écran qui affiche le classement de la Ligue 1
 * C'est la fonction principale qui construit toute l'interface
 */
@Composable
fun League1RankingScreen() {
    // Liste de toutes les équipes avec leurs statistiques
    // RankingTeam contient : position, nom, points, victoires, nuls, défaites
    val teams = listOf(
        RankingTeam(1, "Paris SG", 20, victories = 6, draws = 2, defeats = 1),
        RankingTeam(2, "Lens", 19, victories = 6, draws = 1, defeats = 2),
        RankingTeam(3, "Marseille", 18, victories = 6, draws = 0, defeats = 3),
        RankingTeam(4, "Lyon", 18, victories = 6, draws = 0, defeats = 3),
        RankingTeam(5, "Lille", 17, victories = 5, draws = 2, defeats = 2),
        RankingTeam(6, "Monaco", 17, victories = 5, draws = 2, defeats = 2),
        RankingTeam(7, "Strasbourg", 16, victories = 5, draws = 1, defeats = 3),
        RankingTeam(8, "Nice", 14, victories = 4, draws = 2, defeats = 3),
        RankingTeam(9, "Toulouse", 13, victories = 4, draws = 1, defeats = 4),
        RankingTeam(10, "Rennes", 11, victories = 2, draws = 5, defeats = 2),
        RankingTeam(11, "Paris FC", 10, victories = 3, draws = 1, defeats = 5),
        RankingTeam(12, "Brest", 9, victories = 2, draws = 3, defeats = 4),
        RankingTeam(13, "Nantes", 9, victories = 2, draws = 3, defeats = 4),
        RankingTeam(14, "Le Havre", 9, victories = 2, draws = 3, defeats = 4),
        RankingTeam(15, "Angers", 9, victories = 2, draws = 0, defeats = 7),
        RankingTeam(16, "Lorient", 8, victories = 2, draws = 2, defeats = 5),
        RankingTeam(17, "Auxerre", 7, victories = 2, draws = 1, defeats = 6),
        RankingTeam(18, "Metz", 2, victories = 0, draws = 2, defeats = 7)
    )

    // Récupère l'activité en cours pour pouvoir la fermer avec le bouton retour
    val activity = LocalContext.current as? Activity

    // Colonne principale qui contient tout l'écran
    Column(
        modifier = Modifier
            .fillMaxSize() // Prend toute la taille de l'écran
            .background(Color(0xFF0A1929)) // Couleur de fond bleu foncé
            .padding(16.dp) // Marge intérieure de 16dp
    ) {
        // Titre de l'écran avec emoji trophée
        Text(
            text = "🏆 Classement Ligue 1 (2024-2025)",
            color = Color.White, // Texte blanc
            style = MaterialTheme.typography.headlineMedium.copy(fontWeight = FontWeight.Bold),
            modifier = Modifier.padding(bottom = 16.dp) // Espace en bas du titre
        )

        // LazyColumn = liste scrollable (comme RecyclerView)
        // Elle affiche uniquement les éléments visibles à l'écran (optimisé)
        LazyColumn(
            modifier = Modifier
                .weight(1f) // Prend tout l'espace disponible entre le titre et le bouton
                .padding(bottom = 16.dp) // Espace en bas
        ) {
            // Boucle sur chaque équipe de la liste
            items(teams) { team ->
                // Affiche une ligne pour chaque équipe
                League1TeamRow(team)
                // Ligne de séparation entre les équipes
                Divider(color = Color(0xFF1E2A38))
            }
        }

        // Bouton pour revenir à l'écran précédent
        Button(
            onClick = {
                // Ferme l'activité actuelle quand on clique
                activity?.finish()
            },
            modifier = Modifier
                .fillMaxWidth() // Bouton prend toute la largeur
                .height(50.dp) // Hauteur fixe de 50dp
                .padding(top = 8.dp), // Petit espace au-dessus
            colors = ButtonDefaults.buttonColors(
                containerColor = Color(0xFF1E88E5) // Couleur bleue pour le bouton
            )
        ) {
            Text(
                text = "← Retour à l'accueil",
                color = Color.White,
                fontSize = 16.sp,
                fontWeight = FontWeight.Bold
            )
        }
    }
}

/**
 * Affiche une ligne du classement pour une équipe
 * @param team L'équipe à afficher avec toutes ses infos
 */
@Composable
fun League1TeamRow(team: RankingTeam) {
    // Row = ligne horizontale qui aligne les éléments côte à côte
    Row(
        modifier = Modifier
            .fillMaxWidth() // Prend toute la largeur disponible
            .padding(vertical = 10.dp), // Espace vertical entre les lignes
        horizontalArrangement = Arrangement.SpaceBetween, // Espace maximum entre gauche et droite
        verticalAlignment = Alignment.CenterVertically // Centre verticalement les éléments
    ) {
        // PARTIE GAUCHE : Position + Nom de l'équipe
        Row(verticalAlignment = Alignment.CenterVertically) {
            // Numéro de position (1, 2, 3, etc.)
            Text(
                text = "${team.position}", // Convertit le nombre en texte
                color = Color(0xFF03DAC5), // Couleur cyan/turquoise
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.width(32.dp) // Largeur fixe pour aligner tous les numéros
            )

            // Nom de l'équipe
            Text(
                text = team.name,
                color = Color.White,
                fontSize = 18.sp,
                modifier = Modifier.padding(start = 8.dp) // Petit espace à gauche
            )
        }

        // PARTIE DROITE : Points et statistiques V/N/D
        Column(horizontalAlignment = Alignment.End) { // Aligne à droite
            // Nombre de points
            Text(
                text = "${team.points} pts",
                color = Color(0xFFBB86FC), // Couleur violette
                fontSize = 18.sp,
                fontWeight = FontWeight.Medium
            )

            // Victoires / Nuls / Défaites
            // V = Victoires, N = Nuls (match nul), D = Défaites
            Text(
                text = "${team.victories}V ${team.draws}N ${team.defeats}D",
                color = Color.White,
                fontSize = 16.sp,
                fontWeight = FontWeight.SemiBold
            )
        }
    }
}