package com.ai.rag.rag.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import dev.langchain4j.data.segment.TextSegment;
import dev.langchain4j.model.chat.ChatModel;
import dev.langchain4j.model.embedding.EmbeddingModel;
import dev.langchain4j.model.google.genai.GoogleGenAiChatModel;
import dev.langchain4j.model.google.genai.GoogleGenAiEmbeddingModel;
import dev.langchain4j.store.embedding.EmbeddingStore;
import dev.langchain4j.store.embedding.inmemory.InMemoryEmbeddingStore;

@Configuration
public class GemimiConfig {
    
    @Value("${langchain.gemini.apiKey}")
    private String apiKey;
    @Value("${langchain.gemini.modelName}")
    private String modelName;

    @Bean ChatModel chatModel() {
        ChatModel chatModel = GoogleGenAiChatModel.builder()
                .apiKey(apiKey)
                .modelName(modelName)
                .build();

        return chatModel;
    }

    @Bean
    EmbeddingStore<TextSegment> embeddingStore() {
        return new InMemoryEmbeddingStore<>();
    }

    @Bean
     EmbeddingModel embeddingModel() {
        return GoogleGenAiEmbeddingModel.builder()
                .apiKey(apiKey)
                .modelName("gemini-embedding-2")
                .build();
    }

}
