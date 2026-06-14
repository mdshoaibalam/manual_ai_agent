package com.ai.chatbot;

import com.ai.chatbot.dto.Message;
import com.ai.chatbot.dto.OllamaRequest;
import com.ai.chatbot.dto.OllamaResponse;
import com.ai.chatbot.dto.OpenAIRequest;
import com.ai.chatbot.service.AgentTool;
import com.ai.chatbot.service.LlmService;
import com.ai.chatbot.service.ToolRegistry;
import com.ai.chatbot.service.ToolService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatusCode;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Mono;

import java.util.List;
import java.util.stream.Collectors;

@RequiredArgsConstructor
@Service
public class ChatService {

    @Value("${openai.api.key}")
    private String apiKey;

    @Autowired
    private ConversationStore store;

    private final LlmService llmService;




    public String ask(String sessionId, String prompt) {


        List<Message> history =
                store.getConversation(sessionId);

        history.add(
                new Message(
                        "user",
                        prompt
                )
        );

        String conversation =
                history.stream()
                        .map(message ->
                                message.role()
                                        + ": "
                                        + message.content()
                        )
                        .collect(Collectors.joining("\n"));

        System.out.println("Conversation Sent To LLM:");
        System.out.println(conversation);





                String response = llmService.call(conversation);

                history.add(
                        new Message("assistant", response)
                );

                while(history.size() > 10) {
                    history.remove(0);
                }

                

                return response;
    }







}