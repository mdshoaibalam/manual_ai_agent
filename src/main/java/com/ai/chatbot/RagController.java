package com.ai.chatbot;

import com.ai.chatbot.dto.SearchResult;
import com.ai.chatbot.model.DocumentChunk;
import com.ai.chatbot.service.RagService;
import com.ai.chatbot.service.VectorSearchService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/rag")
public class RagController {
    private final VectorSearchService vectorSearchService;
    private final RagService ragService;

    @GetMapping("/search")
    public List<SearchResult> search(
            @RequestParam String q
    ) {

        return vectorSearchService.search(q);
    }

    @GetMapping("/ask")
    public String ask(
            @RequestParam String q
    ) {
        return ragService.ask(q);
    }


}
