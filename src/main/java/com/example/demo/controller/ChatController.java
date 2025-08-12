package com.example.demo.controller;

import java.time.LocalTime;
import java.util.HashMap;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.messaging.Message;
import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.messaging.handler.annotation.SendTo;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.ResponseBody;

import com.example.demo.entity.ChatMessage;
import com.example.demo.service.ChatService;

@Controller
public class ChatController {
    @Autowired
    private SimpMessagingTemplate template;

    @Autowired
    private ChatService chatService;
    @GetMapping("/myform")  
    public String getForm() {
    	
    return "websoc";	
    }
    
//    @MessageMapping("/chat.send") //jo bhi message karega es per aayeaga
//    @SendTo("/topic/public") //brodcasting
//    public ChatMessage send(ChatMessage message) {
//        return chatService.enrichMessage(message);
//        
//    }

    // Optional direct send
    @MessageMapping("/chat.send") //jo bhi message karega es per aayeaga voh /topic/public ko send ho jayea
    public void notify(String sender, String message) {
        template.convertAndSend("/topic/public", new ChatMessage(sender, message, LocalTime.now().toString()));
    }
    
    @ResponseBody 
    @PostMapping("/wsend")
    public Map<String, String> sendMessage(@RequestBody ChatMessage msg) {
        // Simulate processing
        String responseText = "Hello " + msg.getSender() + ", your message: '" + msg.getContent() + "' was received!";
        Map<String, String> response = new HashMap<>();
        response.put("response", responseText);
        return response;
    }
}

