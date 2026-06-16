package gregortheland.mtgcardbackend.cardNote

import org.slf4j.LoggerFactory
import org.springframework.stereotype.Service

@Service
class CardNoteService(private val cardNoteRepository: CardNoteRepository) {
    private val logger = LoggerFactory.getLogger(CardNoteService::class.java)

    fun createCardNote(request: NoteRequest): CardNote {
        logger.info("Creating card note from request: {}", request)
        val note = cardNoteRepository.save(CardNote(cardId = request.id, note = request.note))
        logger.info("Card note created: {}", note)
        return note
    }

    fun getNotes(cardId: Long): List<CardNote> = cardNoteRepository.findByCardId(cardId)
}