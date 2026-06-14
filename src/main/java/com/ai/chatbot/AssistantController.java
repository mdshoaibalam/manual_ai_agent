package com.ai.chatbot;

import com.ai.chatbot.dto.ChatRequest;
import com.ai.chatbot.service.AssistantService;
import com.ai.chatbot.service.EmbeddingService;
import com.ai.chatbot.service.PgVectorStoreService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/assistant")
@RequiredArgsConstructor
public class AssistantController {

    private final AssistantService assistantService;
    private final PgVectorStoreService pgVectorStoreService;
    private final EmbeddingService embeddingService;

    @PostMapping
    public String ask(@RequestBody ChatRequest request){
        return assistantService.ask(
                request.sessionId(),
                request.message()
        );
    }

    @GetMapping("/test-vector")
    public String test() {

        pgVectorStoreService.saveChunk(
                "test.pdf",
                "Health insurance after 90 days",
                embeddingService.generateEmbedding(
                        "Health insurance after 90 days"
                )
        );

        return "saved";
    }
}
