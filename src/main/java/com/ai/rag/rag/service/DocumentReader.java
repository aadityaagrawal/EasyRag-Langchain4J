package com.ai.rag.rag.service;

import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import dev.langchain4j.data.document.Document;
import dev.langchain4j.data.document.loader.FileSystemDocumentLoader;

@Service
public class DocumentReader {

    Logger log = LoggerFactory.getLogger(DocumentReader.class);

    // Function to load documents and get them in structured format of {"text" : "document text", "metadata" : {"source" : "document source"}}
    public List<Document> loadDocument(String documentPath) {

        try{
        log.info("Loading document from path: {}", documentPath);

        List<Document> documents = FileSystemDocumentLoader.loadDocuments(documentPath);

        return documents;
    }
    catch(Exception e){
        log.error("Error while loading the document: {}", e.getMessage());
        throw new RuntimeException("Error while loading the document: " + e.getMessage(), e);

    }
}

}
