package com.ai.chatbot.service;

import com.ai.chatbot.ConversationStore;
import com.ai.chatbot.dto.Message;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ToolAgentService {
    private final ToolRegistry toolRegistry;
    private final LlmService llmService;
    private final ConversationStore store;


    public String ask(String sessionId, String prompt) {

        String selectedTool = decideTool(prompt);

        System.out.println("Selected tool "+ selectedTool);

        if(!"NONE".equalsIgnoreCase(selectedTool)) {
            String toolResult = executeTool(selectedTool);

            if (toolResult != null) {
                String finalPrompt = """
You are an AI assistant.

The user asked a question.

Question:
%s

The following information was retrieved from a tool:

%s

Using that information, provide a friendly answer.
Do not mention tools.
"""
                        .formatted(prompt, toolResult);

                System.out.println("Selected Tool = " + selectedTool);
                System.out.println("Tool Result = " + toolResult);

                return llmService.call(finalPrompt);

            }
        }

        List<Message> history =
                store.getConversation(sessionId);

        history.add(
                new Message(
                        "user",
                        prompt
                )
        );
// build complete conversation
        String conversation =
                history.stream()
                        .map(message ->
                                message.role()
                                        + ": "
                                        + message.content()
                        )
                        .collect(Collectors.joining("\n"));

        System.out.println("instruction Sent To LLM:");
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

    private String buildPrompt(String userPrompt){
        StringBuilder builder = new StringBuilder();
        builder.append("""
                You are a tool selector.
                Available tools:
                
                """);

        toolRegistry.getAllTools()
                .forEach(tool ->{
                    builder.append(tool.getName())
                            .append(":")
                            .append(tool.getDescription())
                            .append("\n");
                });

        builder.append("""
                
                Return ONLY:
                -Tool Name
                -NONE if no tool needed
                
                Question:
                """);
        builder.append(userPrompt);
        return builder.toString();
    }

    private String decideTool(String userPrompt) {

        String prompt = buildPrompt(userPrompt);

        return llmService.call(prompt).trim();
    }

    private String executeTool(String toolName) {

        AgentTool tool = toolRegistry.getTool(toolName);

        if(tool == null){
            return null;
        }
        return tool.execute(null);
    }
}
