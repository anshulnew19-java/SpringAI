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

    @PostMapping("/chat")
    public String chat(@RequestBody ChatRequest request){
        return chatServiceRepo.answer(request.question());
    }
}
