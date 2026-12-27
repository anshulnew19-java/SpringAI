package com.ashokit.service;

import com.ashokit.repo.ChatServiceRepo;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.stereotype.Service;

@Service
public class OpenAIChatService implements ChatServiceRepo {

    public ChatClient chatClient;

    public OpenAIChatService(ChatClient.Builder builder){
        this.chatClient = builder.build();
    }

    @Override
    public String answer(String question) {
        String response = chatClient.prompt()
                .user(question)
                .call()
                .content();
        return response;
    }
}
