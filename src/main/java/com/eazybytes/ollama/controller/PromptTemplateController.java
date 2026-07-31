package com.eazybytes.ollama.controller;


import org.springframework.ai.chat.client.ChatClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/")
public class PromptTemplateController {

    //why should we use
    //why do we need prompt templatte?
    //prompt template is a way to create a prompt that can be reused with different inputs. It allows you to define a prompt with placeholders for variables, and then fill in those placeholders with specific values when you call the prompt. This is useful for creating prompts that can be used in different contexts or with different data, without having to rewrite the entire prompt each time.
//what are the advantages of using prompt templates?
    //1. Reusability: Prompt templates allow you to create a prompt once and reuse it with different inputs, saving time and effort.
    //2. Consistency: Using prompt templates ensures that the prompts are consistent across different contexts, which can help maintain a coherent user experience.
    //3. Flexibility: Prompt templates allow you to easily change the inputs without having to rewrite the entire prompt, making it easier to adapt to different situations.
    //4. Maintainability: Prompt templates make it easier to maintain and update prompts, as changes can be made in one place
    //5. Personalization: Prompt templates allow you to create personalized prompts for different users or scenarios, enhancing the user experience.
    //6. Efficiency: Prompt templates can help streamline the process of creating prompts, making it more efficient and less error-prone.
    //7. Scalability: Prompt templates can be used to create prompts for a large number of users or scenarios, making it easier to scale the application.
    //8. Improved user engagement: Prompt templates can help create more engaging and relevant prompts for users, leading to improved user engagement and satisfaction.
    //9. Better data collection: Prompt templates can be used to collect data from users in a structured and consistent manner,
    //10. Enhanced user experience: Prompt templates can help create a more seamless and intuitive user experience, as users can interact with prompts that are tailored to their needs and preferences.
    private final ChatClient chatClient;

    public PromptTemplateController(ChatClient.Builder chatClientBuilder) {
        this.chatClient = chatClientBuilder.build();
    }

    String promptTemplate= """
            A Customer named {customerName} has sent the following message: {customerMessage}.""";

    @GetMapping("/prompt-template")
    String emailResponse(@RequestParam("customerName") String customerName, @RequestParam("customerMessage") String customerMessage) {
        String filledPrompt = promptTemplate
                .replace("{customerName}", customerName)
                .replace("{customerMessage}", customerMessage);
        System.out.println("=== PROMPT BEING SENT ===");
        System.out.println(filledPrompt);
        System.out.println("========================");
        
        return this.chatClient.
                prompt()
                .system("""
                        you are a customer support agent for a company that sells electronic products. 
                        You have received the following message from a customer:
                        """).
                user(promptTemplateSpec -> promptTemplateSpec.text(promptTemplate).param("customerName", customerName).param("customerMessage", customerMessage))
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
}
