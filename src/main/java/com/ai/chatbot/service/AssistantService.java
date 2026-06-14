package com.ai.chatbot.service;

import com.ai.chatbot.ChatService;
import com.ai.chatbot.dto.RouteType;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AssistantService {
    private final RouterService routerService;
    private final ChatService chatService;
    private final RagService ragService;
    private final ToolAgentService toolAgentService;

    public String ask(String sessionId, String question){
        RouteType routeType = routerService.decideRoute(question);

        System.out.println("Selected Route : " + routeType);

        return switch (routeType){
            case TOOL ->
                toolAgentService.ask(
                        sessionId,
                        question
                );
            case RAG -> ragService.ask(
                    question
            );
            case CHAT -> chatService.ask(
                    sessionId,
                    question
            );
        };
    }

}
