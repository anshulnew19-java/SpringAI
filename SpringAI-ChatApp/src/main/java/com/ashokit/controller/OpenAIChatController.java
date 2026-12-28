package com.ashokit.controller;

import com.ashokit.dto.ChatRequest;
import com.ashokit.repo.ChatServiceRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class OpenAIChatController {

    @Autowired
    public ChatServiceRepo chatServiceRepo;

    @PostMapping("/user/chat")
    public String userPromptChat(@RequestBody ChatRequest request){
        return chatServiceRepo.userPromptAnswer(request.question());
    }

    @PostMapping("/system/chat")
    public String systemPromptChat(@RequestBody ChatRequest request){
        return chatServiceRepo.systemPromptAnswer(request.question());
    }

    @PostMapping("/chatresponse/chat")
    public String chatResponse(@RequestBody ChatRequest request){
        return chatServiceRepo.answer(request.question());
    }
}
