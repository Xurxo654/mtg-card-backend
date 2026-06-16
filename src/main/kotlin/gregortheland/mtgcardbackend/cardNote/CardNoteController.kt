package gregortheland.mtgcardbackend.cardNote

import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.PathVariable
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.RequestBody
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RestController

@RestController
@RequestMapping("/api/v1/card-notes")
class CardNoteController(private val service: CardNoteService) {

    @PostMapping
    fun createCardNote(@RequestBody request: NoteRequest): CardNote = service.createCardNote(request)

    @GetMapping("/cards/{id}")
    fun getCardNotes(@PathVariable id: Long): List<CardNote> {
        return service.getNotes(id)
    }
}