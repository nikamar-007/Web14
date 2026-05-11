package model

/**
 * Модель тикета добавлена для UnitTest по примеру 4 лабораторной работы.
 */
data class TicketModel(
    val id: Int,
    val userId: Int,
    val title: String,
    val description: String,
    val status: String
)
