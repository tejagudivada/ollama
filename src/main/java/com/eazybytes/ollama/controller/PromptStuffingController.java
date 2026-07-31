package com.eazybytes.ollama.controller;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.Resource;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import java.io.IOException;
import java.nio.charset.StandardCharsets;

@RestController
@RequestMapping("/api/")
public class PromptStuffingController {

    private final ChatClient chatClient;
    private String systemPromptTemplate;

    //advantages for prompt stuffing
    //1. Improved user experience: Prompt stuffing can help create a more seamless and intuitive user experience, as users can interact with prompts that are tailored to their needs and preferences.
    //2. Better data collection: Prompt stuffing can be used to collect data from users in a structured and consistent manner, which can help improve the quality of the data collected and make it easier to analyze.
    //3. Enhanced user engagement: Prompt stuffing can help create more engaging and relevant prompts for users, leading to improved user engagement and satisfaction.
    //4. Increased efficiency: Prompt stuffing can help streamline the process of creating prompts, making it more efficient and less error-prone.
    //5. Personalization: Prompt stuffing allows you to create personalized prompts for different users or scenarios, enhancing the user experience.
    //6. Flexibility: Prompt stuffing allows you to easily change the inputs without having to rewrite the entire prompt, making it easier to adapt to different situations.
    //7. Reusability: Prompt stuffing allows you to create a prompt once and reuse it with different inputs, saving time and effort.
    //8. Consistency: Using prompt stuffing ensures that the prompts are consistent across different contexts, which can help maintain a coherent user experience.
    //9. Maintainability: Prompt stuffing makes it easier to maintain and update prompts, as changes can be made in one place.
    //10. Scalability: Prompt stuffing can be used to create prompts for a large number of users or scenarios, making it easier to scale the application.
    //11. Improved accuracy: Prompt stuffing can help improve the accuracy of the prompts, as they can be tailored to specific user needs and preferences, leading to more relevant and accurate responses.
    //12. Better context: Prompt stuffing allows you to provide additional context to the prompts, which can help improve the quality of the responses
    //13. Reduced cognitive load: Prompt stuffing can help reduce the cognitive load on users,
    //14. Improved accessibility: Prompt stuffing can help improve the accessibility of the prompts, making it easier for users with different abilities to interact with the system.
    //15. Better user retention: Prompt stuffing can help improve user retention, as users are more likely to return to a system that provides relevant and engaging prompts that meet their needs and preferences.
    //16. Improved brand perception: Prompt stuffing can help improve brand perception, as users are more likely to view a system positively if it provides relevant and engaging prompts that meet their needs and preferences.
    //17. Better decision-making: Prompt stuffing can help improve decision-making, as users are more likely to make informed decisions if they have access to relevant and engaging prompts that provide the necessary information and context.
    //18. Improved learning outcomes: Prompt stuffing can help improve learning outcomes, as users are more likely to retain information if they have access to relevant and engaging prompts that provide the necessary information and context.
    //19. Better collaboration: Prompt stuffing can help improve collaboration, as users are more likely to work together effectively if they have access to relevant and engaging prompts that provide the necessary information and context.
    //20. Improved problem-solving: Prompt stuffing can help improve problem-solving, as users are more likely to find effective solutions

//it can only be used only for small data. like 100 lines of code. if you have large data, then you can use prompt chaining. Prompt chaining is a technique that involves breaking down a complex prompt into smaller, more manageable prompts that can be processed sequentially. This allows for more efficient processing of large amounts of data, as each prompt can be processed independently before moving on to the next one. By using prompt chaining, you can effectively handle larger datasets without overwhelming the system or causing performance issues.
    //if you send lot of data to llm, the cost will be high. we can use RAG (Retrieval-Augmented Generation) technique to reduce the cost. RAG is a technique that involves retrieving relevant information from a knowledge base or external source and using it to augment the generation of responses by a language model. This allows for more efficient processing of large amounts of data, as the model can focus on generating responses based on the most relevant information rather than processing all available data. By using RAG, you can effectively reduce the cost of processing large datasets while still providing accurate and relevant responses.
    public PromptStuffingController(ChatClient.Builder chatClientBuilder) {
        this.chatClient = chatClientBuilder.build();
    }

    @Value("classpath:promptTemplates/systemPromptTemplate.st")
    public void setSystemPromptTemplate(Resource resource) throws IOException {
        this.systemPromptTemplate = new String(resource.getInputStream().readAllBytes(), StandardCharsets.UTF_8);
    }

    @GetMapping("/prompt-stuffing")
    String promptStuffing( @RequestParam("message") String customerMessage) {
        return this.chatClient.
                prompt()
                        .system(systemPromptTemplate).user(customerMessage)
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
