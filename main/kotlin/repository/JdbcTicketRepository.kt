package repository

import model.TicketModel
import org.springframework.jdbc.core.JdbcTemplate
import org.springframework.stereotype.Repository

@Repository
class JdbcTicketRepository(
    private val jdbcTemplate: JdbcTemplate
) : TicketRepository {
    override fun findByUserId(userId: Int): List<TicketModel> {
        return jdbcTemplate.query(
            "SELECT id, user_id, title, description, status FROM tickets WHERE user_id = ?",
            { rs, _ ->
                TicketModel(
                    id = rs.getInt("id"),
                    userId = rs.getInt("user_id"),
                    title = rs.getString("title"),
                    description = rs.getString("description") ?: "",
                    status = rs.getString("status")
                )
            },
            userId
        )
    }
}
