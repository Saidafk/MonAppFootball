package open.campus.monappfootball.ui.components

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import open.campus.monappfootball.model.Player

@Composable
fun PlayersGrid() {
    val players = listOf(
        Player("Aubameyang", "Attaquant", "⚡"),
        Player("Vitinha", "Milieu", "⭐"),
        Player("Dembele", "Attaquant", "👑"),
        Player("Tolisso", "Milieu", "💪")
    )

    Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
        players.chunked(2).forEach { row ->
            Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                row.forEach { player -> PlayerCard(player, Modifier.weight(1f)) }
            }
        }
    }
}

@Composable
fun PlayerCard(player: Player, modifier: Modifier = Modifier) {
    Card(
        modifier = modifier.height(120.dp),
        colors = CardDefaults.cardColors(containerColor = Color(0xFF263238))
    ) {
        Column(
            modifier = Modifier.fillMaxSize().padding(12.dp),
            verticalArrangement = Arrangement.Center
        ) {
            Text(player.emoji, fontSize = 36.sp)
            Text(player.name, color = Color.White, fontWeight = FontWeight.Bold)
            Text(player.position, color = Color(0xFFB0BEC5), fontSize = 12.sp)
        }
    }
}