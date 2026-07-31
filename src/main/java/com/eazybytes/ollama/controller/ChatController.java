package com.eazybytes.ollama.controller;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.client.advisor.SimpleLoggerAdvisor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
@CrossOrigin(origins = "*")
public class ChatController {

    private final ChatClient chatClient;

    public ChatController(ChatClient.Builder chatClientBuilder) {
        this.chatClient = chatClientBuilder.defaultSystem("this llm will only answer questions related to HR policies and procedures").
        defaultUser("You are a helpful assistant.")
        .build();
        //this is default system prompt. You can change it to any other prompt as per your requirement. You can also set the system prompt for each request by using .systemPrompt() method in the request.
    }

    @GetMapping("/chat")
    String chat(@RequestParam("message") String message) {
        return this.chatClient.
                prompt(message)
                .advisors(new SimpleLoggerAdvisor())
                //we use advisors to log the request and response. You can also use other advisors like RateLimitAdvisor, RetryAdvisor, etc. to handle rate limiting, retries, etc.
                //we can create custom advisor to handle the request and response. For example, we can create a custom advisor to log the request and response to a database or a file.
                .call()
                .content();
        /**
         * return this.chatClient.
         * .prompt()
         * .system("this llm will only answer questions related to HR policies and procedures")// here  we are overriding mentioned in above constuctor default.
         * .user(message)
         * .call()
         *  .content();
         *
         *  what is defaults
         *  refer to ppt
         *
         *
         *
         */
    }

    @GetMapping("/health")
    public String health() {
        return "Ollama Chat Service is running";
    }
}
