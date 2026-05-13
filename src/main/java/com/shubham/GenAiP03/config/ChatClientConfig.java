package com.shubham.GenAiP03.config;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class ChatClientConfig {

    @Bean
    public ChatClient chatClient(ChatClient.Builder chatClientBuilder){

        return chatClientBuilder
                .defaultSystem("\"you areEmail expert assistent+\" +\n" +
                        "                        \"Answer dynamically based on query only and give email body in short(1-5 lines)\"")
                .defaultUser("How can you help me ?")
                .build();


    }
}
