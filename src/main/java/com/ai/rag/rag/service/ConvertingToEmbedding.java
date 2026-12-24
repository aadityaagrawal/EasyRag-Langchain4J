package com.ai.rag.rag.service;

import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import dev.langchain4j.data.document.Document;
import dev.langchain4j.data.segment.TextSegment;
import dev.langchain4j.model.embedding.EmbeddingModel;
import dev.langchain4j.store.embedding.EmbeddingStore;
import dev.langchain4j.store.embedding.EmbeddingStoreIngestor;

@Service
public class ConvertingToEmbedding {
    
    Logger logger = LoggerFactory.getLogger(ConvertingToEmbedding.class);
    
    private final EmbeddingStore<TextSegment> embeddingStore;

    private final EmbeddingModel embeddingModel;


    ConvertingToEmbedding(EmbeddingStore embeddingStore, EmbeddingModel embeddingModel) {
        this.embeddingStore = embeddingStore;
        this.embeddingModel = embeddingModel;
    }


    public void convertDocumentToEmbedding(List<Document> documents) {
       try{
        logger.info("Converting documents to embeddings...");

        EmbeddingStoreIngestor ingestor =  EmbeddingStoreIngestor.builder()
        .embeddingModel(embeddingModel)
        .embeddingStore(embeddingStore)
        .build();
        logger.info("Document embedding model: {}", embeddingModel.getClass().getName());

        logger.info("Document embedding dimension: {}",
        embeddingModel.embed("Testing document").content().vector().length);
        embeddingStore.removeAll();
        
        ingestor.ingest(documents);

    }
    catch(Exception e){
        logger.error("Error while converting documents to embeddings: {}", e.getMessage());
        throw new RuntimeException("Error while converting documents to embeddings: " + e.getMessage(), e);
    }
    }
}
