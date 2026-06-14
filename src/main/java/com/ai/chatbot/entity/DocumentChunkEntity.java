package com.ai.chatbot.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;
import java.util.UUID;

@Entity
@Table(name = "document_chunks")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class DocumentChunkEntity {

    @Id
    private UUID id;

    @Column(name = "document_name")
    private String documentName;

    @Column(columnDefinition = "TEXT")
    private String content;

    @Transient
    private List<Double> embedding;
}
