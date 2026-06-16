package gregortheland.mtgcardbackend.card

import gregortheland.mtgcardbackend.exceptions.CardNotFoundException
import org.slf4j.LoggerFactory
import org.springframework.stereotype.Service

@Service
class CardService( private val cardRepository: CardRepository) {
    private val logger = LoggerFactory.getLogger(CardService::class.java)

    fun createCard(request: CardCreateRequest) : Boolean {
        if (cardRepository.existsByScryfallId(request.scryfallId)) {
            logger.info("Card already exists: {}", request)
            return false
        }
        logger.info("Creating card: {}", request)
        val card = cardRepository.save(Card(
            scryfallId = request.scryfallId,
            name = request.name,
            manaCost = request.manaCost,
            cmc = request.cmc,
            colors = request.colors,
            typeLine = request.type,
            oracleText = request.oracleText,
            power = request.power,
            toughness = request.toughness,
            keywords = request.keywords,
            frontImageUrl = request.frontImageUrl,
            backImageUrl = request.backImageUrl)
        )
        logger.info("Card created: {}", card)
        return true
    }

    fun getAllCards() = cardRepository.findAll().map { it.toStub() }

    fun getCardById(id: Long): CardDto = cardRepository.findById(id).get().toDto()

    fun setCardReviewStatus(id: Long, reviewStatus: ReviewStatus): CardDto {
        val card = cardRepository.findById(id).orElseThrow{ CardNotFoundException("Card with id $id not found.") }
        card.status = reviewStatus
        return cardRepository.save(card).toDto()
    }
}