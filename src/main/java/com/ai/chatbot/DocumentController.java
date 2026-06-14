package com.ai.chatbot;

import com.ai.chatbot.service.DocumentIngestionService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

@RestController
@RequestMapping("/documents")
@RequiredArgsConstructor
public class DocumentController {
    private final DocumentIngestionService documentIngestionService;

    @PostMapping
    public String upload(@RequestParam MultipartFile file) throws Exception{
        documentIngestionService.ingest(file);
        return "Document Uploaded Successfully";
    }
}
