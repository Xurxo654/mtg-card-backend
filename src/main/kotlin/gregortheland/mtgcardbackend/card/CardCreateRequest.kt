package gregortheland.mtgcardbackend.card

data class CardCreateRequest(
    val scryfallId: String,
    val name: String,
    val manaCost: String,
    val cmc: Int,
    val colors: String,
    val type: String,
    val oracleText: String,
    val power: String,
    val toughness: String,
    val keywords: String,
    val frontImageUrl: String,
    val backImageUrl: String
)
