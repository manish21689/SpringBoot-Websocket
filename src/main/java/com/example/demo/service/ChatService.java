package com.example.demo.service;

import java.time.LocalTime;

import org.springframework.stereotype.Service;

import com.example.demo.entity.ChatMessage;

@Service
public class ChatService {
    public ChatMessage enrichMessage(ChatMessage msg) {
        msg.setTime(LocalTime.now().toString());
        return msg;
    }
}

