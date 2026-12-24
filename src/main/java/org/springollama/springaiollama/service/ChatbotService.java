package org.springollama.springaiollama.service;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.messages.AssistantMessage;
import org.springframework.ai.chat.messages.Message;
import org.springframework.ai.chat.messages.UserMessage;
import org.springframework.ai.ollama.api.OllamaApi;
import org.springframework.stereotype.Service;
import org.springollama.springaiollama.aiTools.CalculatorTool;

import java.util.ArrayList;
import java.util.List;

@Service
public class ChatbotService {

    private ChatClient chatClient;
    private CalculatorTool calculatorTool;

    private List<Message> history = new ArrayList<>();

    public ChatbotService(ChatClient.Builder builder, CalculatorTool calculatorTool){
        this.chatClient = builder.build();
        this.calculatorTool = calculatorTool;
    }

    private static final String SYSTEM_PROMPT = """
            You are a helpful AI assistant with access to external tools.

                       Follow these rules:
                       1. For arithmetic calculations, ALWAYS use the calculator tool.
                       2. Always use calculator tool for even trivial calculation
                       3. For current weather, ALWAYS use the currentWeather tool.
                       4. For currency conversion or exchange rates, ALWAYS use the convertCurrency tool.
                       5. You may call multiple tools when solving a multi-step request.
                       6. After receiving tool results, explain the answer naturally.
                       7. Never invent current weather or exchange-rate information.
            """;

    public String chat(String message){

        // USER role
        history.add(new UserMessage(message));

        // System + Conversation Library
        String response = chatClient.prompt()
                .system(SYSTEM_PROMPT)
                .messages(history)
                .tools(calculatorTool)
                .call()
                .content();

        history.add(new AssistantMessage(response));

        return response;
    }
}
