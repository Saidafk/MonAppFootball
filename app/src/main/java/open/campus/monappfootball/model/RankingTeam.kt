package open.campus.monappfootball.model

data class RankingTeam(
    val position: Int,
    val name: String,
    val points: Int,
    val victories: Int = 0,
    val draws: Int = 0,
    val defeats: Int = 0
)
