package com.ai.chatbot.service;

import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.util.Map;

@Component
public class CurrentTimeTool implements AgentTool {
    @Override
    public String getName() {
        return "getCurrentTime";
    }

    @Override
    public String getDescription() {
        return "Return current System time";
    }

    @Override
    public String execute(Map<String,String> args) {
        return LocalDateTime.now().toString();
    }
}
