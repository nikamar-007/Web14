package services

import interfaces.Functions
import model.FunctionRequestModel
import org.springframework.stereotype.Service

/**
 * Сервис работает с моделью, полученной из ApplicationContext.
 */
@Service
class FunctionsService(
    private val functions: Functions,
    private val model: FunctionRequestModel,
    private val lab1ResultService: Lab1ResultService
) {
    fun getUniqueParts(): Map<String, Int> {
        val result = functions.uniqueCounter(model.source, model.delimiter)
        lab1ResultService.saveResult(model.source, model.delimiter, result.toString())
        return result
    }

    fun isSourcePalindrome(): Boolean {
        return functions.isPalindrome(model.source)
    }

    fun invertSource(): String {
        return functions.invert(model.source)
    }
}
