package com.ai.chatbot.service;

import org.springframework.stereotype.Service;

import java.util.*;

@Service
public class ToolRegistry {

    private final Map<String, AgentTool> tools = new HashMap<>();

    public ToolRegistry(List<AgentTool> toolList){
        toolList.forEach(tool ->
                tools.put(
                        tool.getName(),
                        tool
                ));
    }
    public AgentTool getTool(String toolName){
        return tools.get(toolName);
    }

    public Collection<AgentTool> getAllTools(){
        return tools.values();
    }
}
