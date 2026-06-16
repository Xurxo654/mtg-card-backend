package gregortheland.mtgcardbackend.card

data class CardDto(
    val id: Long,
    val scryfallId: String,
    val name: String,
    val status: ReviewStatus,
    val frontImageUrl: String,
    val backImageUrl: String,
    val reviewStatus: ReviewStatus
)
