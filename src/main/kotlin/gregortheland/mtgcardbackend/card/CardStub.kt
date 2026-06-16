package gregortheland.mtgcardbackend.card

data class CardStub(
    val id: Long,
    val scryfallId: String,
    val name: String,
    val frontImageUrl: String
)
