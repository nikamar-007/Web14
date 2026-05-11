package controllers

import model.TicketModel
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.PathVariable
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RestController
import services.TicketService

@RestController
@RequestMapping("/lab1/tickets")
class TicketController(
    private val ticketService: TicketService
) {
    @GetMapping("/{userId}")
    fun getTickets(@PathVariable userId: Int): List<TicketModel> {
        return ticketService.getUserTickets(userId)
    }
}
