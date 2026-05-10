package gregortheland.mtgcardbackend.card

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
        cardRepository.save(Card(0, request.scryfallId, request.name, request.manaCost, request.cmc, request.colors, request.type, request.oracleText, request.power, request.toughness, request.keywords, request.frontImageUrl, request.backImageUrl))
        logger.info("Card created: {}", request)
        return true
    }

    fun getAllCards() = cardRepository.findAll()

}