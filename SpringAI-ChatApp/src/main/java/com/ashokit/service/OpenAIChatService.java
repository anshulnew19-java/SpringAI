package com.ashokit.service;

import com.ashokit.repo.ChatServiceRepo;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.metadata.Usage;
import org.springframework.ai.chat.model.ChatResponse;
import org.springframework.stereotype.Service;

@Service
public class OpenAIChatService implements ChatServiceRepo {

    public ChatClient chatClient;

    public OpenAIChatService(ChatClient.Builder builder){
        this.chatClient = builder.build();
    }

    @Override
    public String userPromptAnswer(String question) {
        String response = chatClient.prompt()
                .user(question)
                .call()
                .content();
        return response;
    }

    @Override
    public String systemPromptAnswer(String question) {
        String response = chatClient.prompt()
                .system("""
                             You are an experienced java developer.
                             Explain concepts using:
                             1.real-world examples.
                             2.generate the Java code.
                             3.step-by-step explaination.
                             Assume that the user is beginner.   
                             """)
                .user(question)
                .call()
                .content();
        return response;
    }

    @Override
    public String answer(String question) {
        ChatResponse chatResponse =  chatClient.prompt()
                .user(question)
                .call()
                .chatResponse();

        String response = chatResponse.getResult().getOutput().getText();
        var usage = chatResponse.getMetadata().getUsage();
        System.out.println("Input Tokens : " + usage.getPromptTokens());
        System.out.println("Output Tokens : " + usage.getCompletionTokens());
        System.out.println("Total Tokens : " + usage.getTotalTokens());
        return response;
    }
}
