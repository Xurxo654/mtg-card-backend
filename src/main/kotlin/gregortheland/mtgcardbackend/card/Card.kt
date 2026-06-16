package gregortheland.mtgcardbackend.card

import jakarta.persistence.Column
import jakarta.persistence.Entity
import jakarta.persistence.EnumType
import jakarta.persistence.Enumerated
import jakarta.persistence.GeneratedValue
import jakarta.persistence.GenerationType
import jakarta.persistence.Id
import jakarta.persistence.SequenceGenerator
import jakarta.persistence.Table
import org.hibernate.annotations.CreationTimestamp
import org.hibernate.annotations.UpdateTimestamp
import java.time.OffsetDateTime

@Entity
@Table(name = "cards")
class Card(
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "card_seq")
    @SequenceGenerator(name = "card_seq", sequenceName = "card_id_seq", allocationSize = 50000)
    @Column(name = "id")
    var id: Long? = null,
    @Column(name = "scryfall_id")
    var scryfallId: String,
    @Column(name = "name")
    var name: String,
    @Column(name = "mana_cost")
    var manaCost: String,
    @Column(name = "cmc")
    var cmc: Int,
    @Column(name = "colors")
    var colors: String,
    @Column(name = "type_line")
    var typeLine: String,
    @Column(name = "oracle_text", columnDefinition = "TEXT")
    var oracleText: String,
    @Column(name = "power")
    var power: String,
    @Column(name = "toughness")
    var toughness: String,
    @Column(name = "keywords")
    var keywords: String = "",
    @Column(name = "front_image_url")
    var frontImageUrl: String = "",
    @Column(name = "back_image_url")
    var backImageUrl: String = "",
    @CreationTimestamp
    @Column(name = "created_at", updatable = false)
    var createdAt: OffsetDateTime? = null,
    @UpdateTimestamp
    @Column(name = "updated_at")
    var updatedAt: OffsetDateTime? = null,
    @Enumerated(EnumType.STRING)
    @Column(name = "status")
    var status: ReviewStatus = ReviewStatus.UNREVIEWED,

) {
    fun toStub() = CardStub(id!!, scryfallId, name, frontImageUrl)

    fun toDto() = CardDto(id!!, scryfallId, name, status, frontImageUrl, backImageUrl, status)
}

enum class ReviewStatus {
    UNREVIEWED,
    WANT_TO_USE,
    NOT_INTERESTED,
    IN_DECK
}