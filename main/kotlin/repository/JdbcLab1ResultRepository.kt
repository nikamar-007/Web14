package repository

import org.springframework.jdbc.core.JdbcTemplate
import org.springframework.stereotype.Repository

@Repository
class JdbcLab1ResultRepository(
    private val jdbcTemplate: JdbcTemplate
) : Lab1ResultRepository {
    override fun save(source: String, delimiter: String, result: String) {
        jdbcTemplate.update(
            "INSERT INTO lab1_results(source_text, delimiter, result_text) VALUES (?, ?, ?)",
            source,
            delimiter,
            result
        )
    }
}
