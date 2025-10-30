package open.campus.monappfootball.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import open.campus.monappfootball.model.NewsItem


@Composable
fun NewsSection() {

    val news = listOf(
        NewsItem("Match du siècle", "PSG vs OM ce soir", "🏆"),
        NewsItem("Transfert", "Nouveau joueur annoncé", "📰"),
        NewsItem("Victoire", "L'équipe de France gagne", "🎉")
    )

    Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
        news.forEach { item -> NewsCard(item) }
    }
}

@Composable
fun NewsCard(news: NewsItem) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(containerColor = Color(0xFF1E2A38))
    ) {
        Row(
            modifier = Modifier.fillMaxWidth().padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier
                    .size(50.dp)
                    .clip(CircleShape)
                    .background(Color(0xFF0D47A1)),
                contentAlignment = Alignment.Center
            ) {
                Text(news.emoji, fontSize = 24.sp)
            }
            Spacer(Modifier.width(16.dp))
            // Titre et description
            Column {
                Text(news.title, color = Color.White, fontSize = 16.sp)
                Text(news.description, color = Color(0xFFB0BEC5), fontSize = 14.sp)
            }
        }
    }
}