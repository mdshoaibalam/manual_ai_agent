package com.ai.chatbot.service;

import org.springframework.stereotype.Component;

import java.util.Map;

@Component
public class NodeVersionTool implements AgentTool {
    @Override
    public String getName() {
        return "getNodeVersion";
    }

    @Override
    public String getDescription() {
        return "get Current NodeJS version";
    }

    @Override
    public String execute(Map<String,String> args) {
        return "Node v22.0.1";
    }
}
