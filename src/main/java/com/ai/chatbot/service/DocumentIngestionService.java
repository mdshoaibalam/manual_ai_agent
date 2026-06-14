package com.ai.chatbot.service;

import com.ai.chatbot.model.DocumentChunk;
import lombok.RequiredArgsConstructor;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.text.PDFTextStripper;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class DocumentIngestionService {
    private final EmbeddingService embeddingService;
    private final InMemoryVectorStore vectorStore;

    public void ingest(
            MultipartFile file
    ) throws IOException {
        PDDocument document = PDDocument.load(file.getInputStream());
        PDFTextStripper stripper = new PDFTextStripper();
        String text = stripper.getText(document);
        document.close();
        String[] chunks = text.split("\\.");

        int index = 1;

        for(String chunk: chunks){
            if(chunk.isBlank()){
                continue;
            }

            List<Double> embedding = embeddingService.generateEmbedding(chunk);


            vectorStore.add(
                    new DocumentChunk(
                            UUID.randomUUID().toString(),
                            file.getOriginalFilename(),
                            chunk.trim(),
                            embedding
                    )
            );
        }
    }

}
