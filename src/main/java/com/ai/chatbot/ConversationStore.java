package com.ai.chatbot;

import com.ai.chatbot.dto.Message;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

@Service
public class ConversationStore {
    private final Map<String, List<Message>> conversations =
            new ConcurrentHashMap<>();

    public List<Message> getConversation(String sessionId) {

        return conversations.computeIfAbsent(
                sessionId,
                id -> new ArrayList<>()
        );
    }

    public List<Message> getHistory(String sessionId){
        return conversations.getOrDefault(
                sessionId,
                Collections.emptyList()
        );
    }

    public void deleteHistory(String sessionId){
        conversations.remove(sessionId);
    }
}
