package gregortheland.mtgcardbackend.cardNote

import org.springframework.data.jpa.repository.JpaRepository

interface CardNoteRepository: JpaRepository<CardNote, Long> {
    fun findByCardId(cardId: Long): List<CardNote>
}