package com.ai.rag.rag.service;

import java.util.List;

import org.hibernate.validator.internal.util.logging.Log_.logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import ch.qos.logback.classic.Logger;
import dev.langchain4j.data.document.Document;
import dev.langchain4j.data.segment.TextSegment;
import dev.langchain4j.store.embedding.EmbeddingStore;
import dev.langchain4j.store.embedding.inmemory.InMemoryEmbeddingStore;


@Service
public class OrchasetrationService {
    final DocumentReader documentReader;

    final ConvertingToEmbedding convertingToEmbedding;

    OrchasetrationService(ConvertingToEmbedding convertingToEmbedding, DocumentReader documentReader) {
        this.convertingToEmbedding = convertingToEmbedding;
        this.documentReader = documentReader;
    }

    public String getTheEmeddingDocuments(String path)
    {
        try{

        List<Document> documents = documentReader.loadDocument(path);

       convertingToEmbedding.convertDocumentToEmbedding(documents);
       return "Successfully loaded the embeddings";
        }
        catch(Exception e)
        {
            return "Failed to loaded the embeddings because of : " + e.toString();
            
        
        }

        
    }
}
