package com.ai.chatbot.service;

import java.util.Map;

public interface AgentTool {

    String getName();
    String getDescription();
    String execute(Map<String, String> args);
}
