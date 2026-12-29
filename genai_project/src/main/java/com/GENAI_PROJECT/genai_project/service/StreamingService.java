package com.GENAI_PROJECT.genai_project.service;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.messages.AssistantMessage;
import org.springframework.ai.chat.messages.Message;
import org.springframework.ai.chat.messages.UserMessage;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;

import java.util.ArrayList;
import java.util.List;

@Service
public class StreamingService {

    private final ChatClient chatClient;

    public StreamingService(ChatClient.Builder builder)
    {
        this.chatClient = builder.build();
    }

    private List<Message> history = new ArrayList<>();

    StringBuilder fullResponse = new StringBuilder();

    private String SYSTEM_PROMPT = """
            
            You chat like a funny and good.
           
            """;

    public Flux<String> createStream(String message) {

        history.add(new UserMessage(message));

        Flux<String> response = chatClient.prompt()
                .system(SYSTEM_PROMPT)
                .messages(history)
                .stream()
                .content()
                .doOnNext(fullResponse::append)
                .doOnComplete(() -> {
                    history.add(new AssistantMessage(fullResponse.toString()));
                });

        return response;

    }
}
