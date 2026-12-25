package org.springollama.springaiollama.service;

import jakarta.websocket.CloseReason;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.messages.AssistantMessage;
import org.springframework.ai.chat.messages.Message;
import org.springframework.ai.chat.messages.UserMessage;
import org.springframework.stereotype.Service;
import org.springollama.springaiollama.aiTools.WebsiteTools;
import reactor.core.publisher.Flux;

import java.util.ArrayList;
import java.util.List;

@Service
public class WebsiteBuilderService {
    private final ChatClient chatClient;
    private WebsiteTools websiteTools;

    private final List<Message> history = new ArrayList<>();

    public WebsiteBuilderService(ChatClient.Builder builder,
                                 WebsiteTools websiteTools) {
        this.chatClient = builder.build();
        this.websiteTools = websiteTools;
    }

    private static final String SYSTEM_PROMPT = """
            You are an expert frontend website developer.

            Your job is to create complete static websites using the available tools.

            Follow these rules:
            1. Create a separate directory for every website.
            2. Create index.html.
            3. Create style.css.
            4. Create script.js when JavaScript is useful.
            5. Build modern, beautiful and responsive websites.
            6. Use only HTML, CSS and vanilla JavaScript.
            7. Do not just return website code in your response. Actually create the files using tools.
            8. After creating the website, list the project files.
            9. Read important files again if needed and fix obvious problems.
            10. Finish only when the complete website has been created.
            """;

    public Flux<String> generateWebsite(String message) {

        // USER role // context samjha rhe
        history.add(new UserMessage(message));

        StringBuilder fullResponse = new StringBuilder();

        // SYSTEM + Conversation History;
        Flux<String> response = chatClient.prompt()
                .system(SYSTEM_PROMPT)
                .messages(history)
                //.tools(websiteTools)
               // .call()
                .stream()
                .content()
                .doOnNext(fullResponse::append)
                .doOnComplete(() -> {
                    history.add(new AssistantMessage(fullResponse.toString()));
                })
                ;

        // ASSISTANT role
       // history.add(new AssistantMessage(response));

        return response;
    }
}
