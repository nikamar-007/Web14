package model

/**
 * Модель запроса для выполнения операций со строками через ApplicationContext.
 */
open class FunctionRequestModel(
    var source: String = "a, a, a, b, c",
    var delimiter: String = ", "
)
