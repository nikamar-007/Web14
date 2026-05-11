package impls

import interfaces.Functions

/**
 * Класс, реализующий интерфейс Functions
 */
class FunctionsImpl : Functions {
    override fun calculate(a: Int, b: Int) = a + b

    override fun substringCounter(s: String, sub: String): Int {
        if (s.isEmpty() || sub.isEmpty()) return 0

        var count = 0
        var startIndex = 0

        while (true) {
            val foundIndex = s.indexOf(sub, startIndex)
            if (foundIndex == -1) break

            count++
            startIndex = foundIndex + sub.length
        }

        return count
    }

    override fun splitterSorter(s: String, sub: String): List<String> {
        if (sub.isEmpty()) return listOf(s)
        return s.split(sub).sorted()
    }

    override fun uniqueCounter(s: String, sub: String): Map<String, Int> {
        return splitterSorter(s, sub)
            .groupingBy { it }
            .eachCount()
    }

    override fun isPalindrome(s: String): Boolean {
        if (s.isEmpty()) return false
        return s == invert(s)
    }

    override fun invert(s: String): String {
        return s.reversed()
    }
}
