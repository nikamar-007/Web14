package services

import model.TicketModel
import org.springframework.stereotype.Service
import repository.TicketRepository

@Service
class TicketService(
    private val ticketRepository: TicketRepository
) {
    fun getUserTickets(userId: Int): List<TicketModel> {
        return ticketRepository.findByUserId(userId)
    }
}
