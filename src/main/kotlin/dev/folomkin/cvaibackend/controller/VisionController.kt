package dev.folomkin.cvaibackend.controller

import org.springframework.ai.chat.client.ChatClient
import org.springframework.core.io.ByteArrayResource
import org.springframework.util.MimeTypeUtils
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.RequestParam
import org.springframework.web.bind.annotation.RestController
import org.springframework.web.multipart.MultipartFile


@RestController
class VisionController(private val chatClientBuilder: ChatClient.Builder) {

    private val chatClient: ChatClient = chatClientBuilder.build()


    @PostMapping("/ai/vision")
    fun analisePrompt(
        @RequestParam(value = "file") file: MultipartFile,
        @RequestParam(
            value = "prompt",
            defaultValue = "Что изображено на этой картинке?"
        ) prompt: String,
    ): String? {
        // Превращаем байты загруженного файла в ресурс для Spring AI
        val imageResource = ByteArrayResource(file.bytes)


        // Отправляем запрос в Ollama
        return chatClient.prompt()
            .user { userSpec ->
                userSpec
                    .text(prompt) // Текстовый вопрос к картинке
                    .media(MimeTypeUtils.IMAGE_JPEG, imageResource) // Сама картинка
            }
            .call()
            .content() // Возвращаем текстовый ответ от нейросети

    }
}