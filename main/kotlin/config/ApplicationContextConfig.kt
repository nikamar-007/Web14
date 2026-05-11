package config

import impls.FunctionsImpl
import interfaces.Functions
import model.FunctionRequestModel
import org.springframework.context.annotation.Bean
import org.springframework.context.annotation.Configuration
import org.springframework.context.annotation.ScopedProxyMode
import org.springframework.web.context.annotation.SessionScope

/**
 * Конфигурация ApplicationContext.
 * Модель вынесена в контекст приложения и хранится в HTTP-сессии.
 */
@Configuration
class ApplicationContextConfig {
    @Bean
    @SessionScope(proxyMode = ScopedProxyMode.TARGET_CLASS)
    fun functionRequestModel(): FunctionRequestModel = FunctionRequestModel()

    @Bean
    fun functions(): Functions = FunctionsImpl()
}
