package com.eazybytes.ollama.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.client.advisor.SimpleLoggerAdvisor;
import org.springframework.ai.tool.ToolCallbackProvider;
import org.springframework.core.io.ClassPathResource;
import org.springframework.web.bind.annotation.*;
import java.util.Map;
import java.util.Optional;

@RestController
@RequestMapping("/api/mcp")
public class MCPClientController {

    private final ChatClient chatClient;

    public MCPClientController(ChatClient.Builder chatClientBuilder,
                               Optional<ToolCallbackProvider> toolCallbackProvider) {
        var builder = chatClientBuilder
                .defaultSystem(buildSystemPrompt())
                .defaultAdvisors(new SimpleLoggerAdvisor());
        
        if (toolCallbackProvider.isPresent()) {
            builder = builder.defaultTools(toolCallbackProvider.get());
        }
        
        this.chatClient = builder.build();
    }

    private String buildSystemPrompt() {
        StringBuilder prompt = new StringBuilder();
        prompt.append("You are a helpful assistant with access to multiple MCP (Model Context Protocol) servers. ");
        
        try {
            ObjectMapper mapper = new ObjectMapper();
            ClassPathResource resource = new ClassPathResource("mcp-servers.json");
            
            if (resource.exists()) {
                Map<String, Object> config = mapper.readValue(resource.getInputStream(), Map.class);
                Map<String, Object> mcpServers = (Map<String, Object>) config.get("mcpServers");
                
                if (mcpServers != null && !mcpServers.isEmpty()) {
                    prompt.append("You have access to the following MCP servers: ");
                    String serverNames = String.join(", ", mcpServers.keySet());
                    prompt.append(serverNames).append(". ");
                    prompt.append("Use these tools when they are relevant to answer user questions accurately. ");
                } else {
                    prompt.append("No MCP servers are currently configured. ");
                }
            }
        } catch (Exception e) {
            prompt.append("Error loading MCP server configuration. ");
        }
        
        prompt.append("Always use available tools to provide accurate and helpful information.");
        return prompt.toString();
    }

    @GetMapping("/chat")
    public String chat(@RequestHeader(value="username", required=false) String username,
                       @RequestParam("message") String message) {
        return chatClient.prompt()
                .user(message + (username != null ? " (User: " + username + ")" : ""))
                .call()
                .content();
    }
}
