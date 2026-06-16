package gregortheland.mtgcardbackend.cardNote

import jakarta.persistence.Column
import jakarta.persistence.Entity
import jakarta.persistence.GeneratedValue
import jakarta.persistence.GenerationType
import jakarta.persistence.Id
import jakarta.persistence.SequenceGenerator
import jakarta.persistence.Table
import org.hibernate.annotations.CreationTimestamp
import org.hibernate.annotations.UpdateTimestamp
import java.time.OffsetDateTime

@Entity
@Table(name = "card_notes")
class CardNote(
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "card_note_seq")
    @SequenceGenerator(name = "card_note_seq", sequenceName = "card_note_id_seq", allocationSize = 50000)
    var id: Long? = null,
    var cardId: Long,
    @Column(name = "note", columnDefinition = "TEXT")
    var note: String,
    @CreationTimestamp
    @Column(name = "created_at", updatable = false)
    var createdAt: OffsetDateTime? = null,
    @UpdateTimestamp
    @Column(name = "updated_at")
    var updatedAt: OffsetDateTime? = null,
) {
}