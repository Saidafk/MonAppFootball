package open.campus.monappfootball

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.sp
import open.campus.monappfootball.ui.theme.MonAppFootballTheme

class DetailActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MonAppFootballTheme {
                Surface(color = MaterialTheme.colorScheme.background) {
                    DetailScreen()
                }
            }
        }
    }
}

@Composable
fun DetailScreen() {
    Box(
        modifier = Modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = "Statistiques détaillées à venir ⚽",
            fontSize = 20.sp
        )
    }
}
