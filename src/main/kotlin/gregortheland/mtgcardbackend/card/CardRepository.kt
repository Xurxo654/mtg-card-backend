package gregortheland.mtgcardbackend.card

import org.springframework.data.jpa.repository.JpaRepository

interface CardRepository : JpaRepository<Card, Long> {
    fun existsByScryfallId(scryfallId: String): Boolean
}