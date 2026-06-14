package com.ai.chatbot.service;

import com.ai.chatbot.model.DocumentChunk;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class InMemoryVectorStore {
    private final List<DocumentChunk> chunks = new ArrayList<>();

    public void add(DocumentChunk chunk){
        chunks.add(chunk);
    }
    public List<DocumentChunk>getChunks(){
        return chunks;
    }
}
