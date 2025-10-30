package open.campus.monappfootball.ui.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import open.campus.monappfootball.model.Team
import open.campus.monappfootball.R

@Composable
fun FavoriteTeamsRow() {
    val teams = listOf(
        Team("PSG", R.drawable.psgdom, R.drawable.psgext, Color(0xFF004170)),
        Team("OM", R.drawable.omdom, R.drawable.omext, Color(0xFF004170)),
        Team("Lyon", R.drawable.lyondom, R.drawable.lyonext, Color(0xFF004170)),
    )

    LazyRow(
        contentPadding = PaddingValues(horizontal = 16.dp),
        horizontalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        items(teams) { team -> TeamCard(team) }
    }
}

@Composable
fun TeamCard(team: Team) {
    // État pour savoir si la carte est sélectionnée
    var isSelected by remember { mutableStateOf(false) }

    Card(
        modifier = Modifier
            .width(120.dp)
            .height(140.dp)
            .clickable { isSelected = !isSelected }, // inverse l'état au clic
        colors = CardDefaults.cardColors(
            containerColor = if (isSelected) team.color else Color(0xFF1E2A38)
        )
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(8.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            // On affiche une image différente selon l'état
            val imageRes = if (isSelected) team.imageResSelected else team.imageRes

            Image(
                painter = painterResource(id = imageRes),
                contentDescription = "${team.name} maillot",
                modifier = Modifier.size(64.dp)
            )

            Spacer(modifier = Modifier.height(8.dp))
            Text(
                team.name,
                color = Color.White,
                fontWeight = FontWeight.Bold,
                fontSize = 16.sp
            )
        }
    }
}
