package dev.folomkin.cvaibackend

import org.springframework.boot.autoconfigure.SpringBootApplication
import org.springframework.boot.runApplication

@SpringBootApplication
class CvAiBackendApplication

fun main(args: Array<String>) {
    runApplication<CvAiBackendApplication>(*args)
}
