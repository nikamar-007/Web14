package repository

import model.TicketModel

interface TicketRepository {
    fun findByUserId(userId: Int): List<TicketModel>
}
