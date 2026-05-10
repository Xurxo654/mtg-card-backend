package gregortheland.mtgcardbackend

import org.springframework.boot.autoconfigure.SpringBootApplication
import org.springframework.boot.runApplication

@SpringBootApplication
class MtgCardBackendApplication

fun main(args: Array<String>) {
    runApplication<MtgCardBackendApplication>(*args)
}
