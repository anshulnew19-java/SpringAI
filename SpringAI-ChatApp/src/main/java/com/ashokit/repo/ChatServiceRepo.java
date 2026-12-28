package com.ashokit.repo;

public interface ChatServiceRepo {
    public String userPromptAnswer(String question);
    public String systemPromptAnswer(String question);
    public String answer(String question);
}
