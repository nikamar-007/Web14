package repository

interface Lab1ResultRepository {
    fun save(source: String, delimiter: String, result: String)
}
