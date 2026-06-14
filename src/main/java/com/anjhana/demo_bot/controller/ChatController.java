package com.anjhana.demo_bot.controller;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class ChatController {

	private final ChatClient chatClient;
	
	 public ChatController(ChatClient chatClient) {
	        this.chatClient = chatClient;
	 }
	 
	 @GetMapping("/ai/chat")
	 public String generate(@RequestParam String message) {
		System.out.println("processing request");
		return chatClient.prompt().user(message).call().content() ;
		 
	 }
	
}
