package com.eazybytes.ollama.service;

import com.eazybytes.ollama.dto.ChatResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.ai.chat.model.ChatModel;
import org.springframework.ai.chat.prompt.Prompt;
import org.springframework.ai.chat.messages.UserMessage;

@Service
public class ChatService {

    @Autowired
    private ChatModel chatModel;

    public ChatResponse chat(String message) {
        Prompt prompt = new Prompt(new UserMessage(message));
        String response = chatModel.call(prompt).getResult().getOutput().getText();
        return new ChatResponse(message, response);
    }
}
