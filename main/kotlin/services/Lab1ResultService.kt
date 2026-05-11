package services

import org.springframework.stereotype.Service
import repository.Lab1ResultRepository

@Service
class Lab1ResultService(
    private val repository: Lab1ResultRepository
) {
    fun saveResult(source: String, delimiter: String, result: String) {
        repository.save(source, delimiter, result)
    }
}
