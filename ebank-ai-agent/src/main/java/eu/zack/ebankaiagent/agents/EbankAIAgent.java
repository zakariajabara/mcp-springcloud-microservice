package eu.zack.ebankaiagent.agents;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.tool.ToolCallbackProvider;
import org.springframework.stereotype.Component;

@Component
public class EbankAIAgent {
    private final ChatClient chatClient;

    public EbankAIAgent(ChatClient.Builder chatClient, ToolCallbackProvider tools){
        this.chatClient= chatClient
                .defaultTools(tools)
                .build();
    }

    public String chat(String query){
        return chatClient.prompt(query).call().content();
    }
}
