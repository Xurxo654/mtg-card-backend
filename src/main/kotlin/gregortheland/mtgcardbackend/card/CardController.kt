package gregortheland.mtgcardbackend.card

import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.PathVariable
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.RequestBody
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RestController

@RestController
@RequestMapping("/api/v1/cards")
class CardController(val cardService: CardService) {

    @PostMapping
    fun createCard(@RequestBody request: CardCreateRequest) = cardService.createCard(request)

    @GetMapping
    fun getAllCards() = cardService.getAllCards()

    @GetMapping("/{id}")
    fun getCardById(@PathVariable id: Long) = cardService.getCardById(id)

    @PostMapping("/{id}/review")
    fun setCardReviewStatus(@PathVariable id: Long, @RequestBody reviewStatus: ReviewStatus) = cardService.setCardReviewStatus(id, reviewStatus)
    

}