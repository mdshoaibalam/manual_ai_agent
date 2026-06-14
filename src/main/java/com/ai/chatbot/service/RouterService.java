package com.ai.chatbot.service;


import com.ai.chatbot.dto.RouteType;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class RouterService {
    private final LlmService llmService;

    public RouteType decideRoute(String question){
        String prompt = """
                You are a classifier.
                
                Classify the user question into exactly one category.
                
                TOOL:
                - current time
                - java version
                - node version
                - calculator
                
                RAG:
                - company policy
                - employee leave
                - employee benefits
                - internal company information
                - health insurance
                - annual leave
                - casual leave
                - paternity leave
                - maternity leave
                
                CHAT:
                - programming
                - general knowledge
                - explanations
                - learning topics
                
                Rules:
                Return ONLY one word.
                
                Valid responses:
                TOOL
                RAG
                CHAT
                
                Question:
                %s
                """.formatted(question);

        String lower = question.toLowerCase();

        if(lower.contains("leave")
                || lower.contains("insurance")
                || lower.contains("employee")
                || lower.contains("policy")) {

            return RouteType.RAG;
        }


        String response = llmService.call(prompt);
        System.out.println("Router Response = " + response);
        String route =
                response.toUpperCase();


        if(route.contains("TOOL"))
            return RouteType.TOOL;

        if(route.contains("RAG"))
            return RouteType.RAG;

        return RouteType.CHAT;
    }
}
