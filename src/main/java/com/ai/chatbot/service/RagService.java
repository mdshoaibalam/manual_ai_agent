package com.ai.chatbot.service;

import com.ai.chatbot.dto.SearchResult;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class RagService {

    private final VectorSearchService vectorSearchService;
    private final LlmService llmService;

    public String ask(String question) {

        List<SearchResult> results =
                vectorSearchService.search(question);

        String context =
                results.stream()
                        .map(SearchResult::content)
                        .collect(Collectors.joining("\n"));

        String prompt = """
                Answer the question using ONLY the context below.

                Context:
                %s

                Question:
                %s

                If the answer is not in the context,
                say:
                "I could not find that information."
                """
                .formatted(
                        context,
                        question
                );

        System.out.println(prompt);

        return llmService.call(prompt);
    }
}
