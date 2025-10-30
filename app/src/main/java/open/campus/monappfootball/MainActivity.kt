package open.campus.monappfootball

import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.material3.*
import androidx.compose.ui.Modifier
import open.campus.monappfootball.ui.screens.FootballHomeScreen
import open.campus.monappfootball.ui.theme.MonAppFootballTheme

// Écran principal
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            MonAppFootballTheme {
                Surface(
                    modifier = Modifier,
                    color = MaterialTheme.colorScheme.background
                ) {
                    // Appel de l’écran principal
                    FootballHomeScreen(
                        onSeeDetailsClick = {
                            // Ouvrir la nouvelle activité League1RankingActivity
                            val intent = Intent(this, League1RankingActivity::class.java)
                            startActivity(intent)
                        }
                    )
                }
            }
        }
    }
}
