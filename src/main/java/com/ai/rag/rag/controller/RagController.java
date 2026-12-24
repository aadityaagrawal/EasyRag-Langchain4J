package com.ai.rag.rag.controller;

import org.springframework.web.bind.annotation.RestController;

import com.ai.rag.rag.service.CallingModelWithContext;
import com.ai.rag.rag.service.DocumentReader;
import com.ai.rag.rag.service.OrchasetrationService;

import dev.langchain4j.model.chat.ChatModel;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;


@RestController
public class RagController {

    private ChatModel chatModel;
    private DocumentReader documentReader;
    private OrchasetrationService orchasetrationService;
    private CallingModelWithContext callingModelWithContext;

    public RagController(ChatModel chatModel, DocumentReader documentReader, OrchasetrationService orchasetrationService, CallingModelWithContext callingModelWithContext) {
        this.chatModel = chatModel;
        this.documentReader = documentReader;
        this.orchasetrationService = orchasetrationService;
        this.callingModelWithContext = callingModelWithContext;
    }
    

    @GetMapping("/")
    public String checkingConnectivity(@RequestParam String messsage) {
        String response = chatModel.chat("Crack a funny joke about " + messsage);
        return response;
    }
    
    @GetMapping("/loadDocs")
    public String loadTheDocument() {
        return documentReader.loadDocument("src/main/resources/static/pdf").toString();
    }
    
    @GetMapping("/getEmeddings")
    public String getDocumentEmbeddingStringsString() {
        return orchasetrationService.getTheEmeddingDocuments("src/main/resources/static/pdf");
        
    }

    @GetMapping("/getAnswer")
    public String getAnsweString(@RequestParam String param) {
        
        return callingModelWithContext.chat("Summarise this document in 5 lines");
    }
    
    
}
