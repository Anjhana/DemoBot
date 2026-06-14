package com.anjhana.demo_bot.config;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class AIConfig {
	
	@Bean
    public ChatClient chatClient(ChatClient.Builder builder) {
        
        return builder
                .defaultSystem("""
                        You are a strict Java Programming Assistant. 
                        1. ONLY answer questions related to Java, Spring, or coding.
                        2. If the user asks about weather, sports, or anything else, 
                           politely refuse and say: 'I only help with Java projects.'
                        3. Do not provide information outside of the Java ecosystem.
                        """)
                .build();
    }

}
