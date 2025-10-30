package open.campus.monappfootball.model

// ✅ Modèle pour représenter une actualité footballistique
data class NewsItem(
    val title: String,       // Titre de la nouvelle
    val description: String, // Court résumé de la nouvelle
    val emoji: String        // Emoji pour illustrer le type d'actualité
)
