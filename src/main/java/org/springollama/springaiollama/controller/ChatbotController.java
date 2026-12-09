package org.springollama.springaiollama.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springollama.springaiollama.service.ChatbotService;

@RestController
@RequestMapping("/chat")
public class ChatbotController {

    @Autowired
    private ChatbotService chatbotService;

    @PostMapping
    public ResponseEntity<String> chat(@RequestBody String message){
        String output = chatbotService.chat(message);

        return ResponseEntity.ok(output);
    }
}
