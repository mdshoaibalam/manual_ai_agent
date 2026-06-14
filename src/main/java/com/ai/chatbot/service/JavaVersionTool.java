package com.ai.chatbot.service;

import org.springframework.stereotype.Component;

import java.util.Map;

@Component
public class JavaVersionTool implements AgentTool{
    @Override
    public String getName() {
        return "getJavaVersion";
    }

    @Override
    public String getDescription() {
        return "Return installed java version";
    }

    @Override
    public String execute(Map<String,String> args) {

        return System.getProperty("java.version");
    }
}
