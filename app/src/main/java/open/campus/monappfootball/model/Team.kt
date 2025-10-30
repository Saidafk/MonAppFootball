package open.campus.monappfootball.model

import androidx.compose.ui.graphics.Color

data class Team(
    val name: String,
    val imageRes: Int,
    val imageResSelected: Int,
    val color: Color
)

