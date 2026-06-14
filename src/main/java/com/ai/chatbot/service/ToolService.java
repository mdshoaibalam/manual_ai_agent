package com.ai.chatbot.service;

import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
public class ToolService {
    public String getCurrentTime(){
        return LocalDateTime.now().toString();
    }

    public String getJavaVersion(){
        return System.getProperty("java.version");
    }

    public String getLocation(){
        return "London";
    }
}
