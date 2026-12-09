package org.springollama.springaiollama.service;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.stereotype.Service;

@Service
public class SummaryService {

    private final ChatClient chatClient;

    public SummaryService(ChatClient.Builder builder) {
        this.chatClient = builder.build();
    }

    public String summarize(String text) {
        return this.chatClient.prompt()
               // .system("Summarize the following text clearly and concisely.")
                .user(text)
                .call()
                .content();
    }
}
