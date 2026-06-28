package dev.scorpio.springai.springaidemo.controller;

import dev.scorpio.springai.springaidemo.service.GeminiService;
import lombok.RequiredArgsConstructor;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
@RequiredArgsConstructor
public class GeminiController {

    private final GeminiService geminiService;
    private final ChatClient chatClient;

    @GetMapping("/ask")
    public String ask(@RequestParam String prompt) {
        return geminiService.askGemini(prompt);
    }

    @GetMapping("/ask1")
    public String ask1(@RequestParam String question) {
        return chatClient.prompt().system("""
                        You are an expert Java developer. Keep answers under 100 words.
                        """)
                .user(question)
                .call()
                .content();
    }

}
