package com.ichaabane.spring_gemini_ai.controller;

import com.ichaabane.spring_gemini_ai.service.ChatService;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/ai")
public class ChatController {

    private  final ChatService chatService;

    public ChatController(ChatService chatService) {
        this.chatService = chatService;
    }

    @GetMapping("/chat")
    public ResponseEntity<String> sendMessage(@RequestParam String message){

        if (message == null || message.isBlank()) {
            return ResponseEntity.badRequest().build();
        }

        String response  = chatService.ask(message);
        return ResponseEntity.ok(response);
    }
}
