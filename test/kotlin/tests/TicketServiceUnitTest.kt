package tests

import model.TicketModel
import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Test
import repository.TicketRepository
import services.TicketService

class TicketServiceUnitTest {
    @Test
    fun getUserTicketsReturnsTicketsFromRepositoryTest() {
        val service = TicketService(object : TicketRepository {
            override fun findByUserId(userId: Int): List<TicketModel> {
                return listOf(
                    TicketModel(
                        id = 1,
                        userId = userId,
                        title = "Лабораторная работа 1",
                        description = "UnitTest по примеру 4 лабораторной",
                        status = "OPEN"
                    )
                )
            }
        })

        val tickets = service.getUserTickets(10)

        assertEquals(1, tickets.size)
        assertEquals(10, tickets[0].userId)
        assertEquals("OPEN", tickets[0].status)
    }
}
