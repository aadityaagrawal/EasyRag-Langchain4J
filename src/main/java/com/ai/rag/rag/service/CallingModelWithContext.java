package com.ai.rag.rag.service;

import org.springframework.stereotype.Service;

import dev.langchain4j.data.segment.TextSegment;
import dev.langchain4j.model.chat.ChatModel;
import dev.langchain4j.model.embedding.EmbeddingModel;
import dev.langchain4j.rag.content.retriever.ContentRetriever;
import dev.langchain4j.rag.content.retriever.EmbeddingStoreContentRetriever;
import dev.langchain4j.service.AiServices;
import dev.langchain4j.store.embedding.EmbeddingStore;

@Service
public class CallingModelWithContext {
    
    final ConvertingToEmbedding convertingToEmbedding;
    
    private final ChatModel chatModel;

    private final EmbeddingStore<TextSegment> embeddingStore;

    private final EmbeddingModel embeddingModel;
    
    public CallingModelWithContext(ChatModel chatModel, ConvertingToEmbedding convertingToEmbedding, EmbeddingStore embeddingStore, EmbeddingModel embeddingModel) {
        this.chatModel = chatModel;
        this.convertingToEmbedding = convertingToEmbedding;
        this.embeddingStore = embeddingStore;
        this.embeddingModel = embeddingModel;
    }

    public String chat(String question) {

        if (embeddingStore == null) {
            System.out.println("The embedding is null");    
        }
        System.out.println("Query embedding model: " + embeddingModel.getClass().getName());

System.out.println("Query embedding dimension: " +
    embeddingModel.embed("Testing query").content().vector().length);
    
        ContentRetriever contentRetriever =
                EmbeddingStoreContentRetriever.builder()
                        .embeddingStore(embeddingStore)
                        .embeddingModel(embeddingModel)
                        .maxResults(3)
                        .build();

        Assistant assistant = AiServices.builder(Assistant.class)
                .chatModel(chatModel)
                .contentRetriever(contentRetriever)
                .build();

        return assistant.chat(question);
    }
}
