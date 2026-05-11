package controllers

import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RestController
import services.FunctionsService

/**
 * Контроллер обращается к сервису, а сервис использует модель из ApplicationContext.
 */
@RestController
@RequestMapping("/lab1")
class FunctionsController(
    private val functionsService: FunctionsService
) {
    @GetMapping("/unique")
    fun getUniquePartsResponse(): Map<String, Int> {
        return functionsService.getUniqueParts()
    }

    @GetMapping("/palindrome")
    fun getPalindromeResponse(): Boolean {
        return functionsService.isSourcePalindrome()
    }

    @GetMapping("/invert")
    fun getInvertResponse(): String {
        return functionsService.invertSource()
    }
}
