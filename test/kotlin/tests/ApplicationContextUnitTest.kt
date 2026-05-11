package tests

import impls.FunctionsImpl
import model.FunctionRequestModel
import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Test
import repository.Lab1ResultRepository
import services.FunctionsService
import services.Lab1ResultService

class ApplicationContextUnitTest {
    @Test
    fun serviceUsesModelFromApplicationContextTest() {
        val model = FunctionRequestModel()
        val service = FunctionsService(
            FunctionsImpl(),
            model,
            Lab1ResultService(object : Lab1ResultRepository {
                override fun save(source: String, delimiter: String, result: String) {
                    // UnitTest не подключается к БД, здесь проверяется взаимодействие сервиса с моделью.
                }
            })
        )

        assertEquals(mapOf("a" to 3, "b" to 1, "c" to 1), service.getUniqueParts())
    }
}
