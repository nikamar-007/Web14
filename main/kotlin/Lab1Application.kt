package ru.web.lab1

import org.springframework.boot.autoconfigure.SpringBootApplication
import org.springframework.boot.runApplication

@SpringBootApplication(scanBasePackages = ["config", "controllers", "impls", "interfaces", "model", "repository", "services"])
class Lab1Application

fun main(args: Array<String>) {
    runApplication<Lab1Application>(*args)
}
