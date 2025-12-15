package com.example.demo;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.messages.UserMessage;
import org.springframework.ai.chat.prompt.Prompt;
import org.springframework.ai.chat.prompt.SystemPromptTemplate;
import org.springframework.ai.document.Document;
import org.springframework.ai.vectorstore.SearchRequest;
import org.springframework.ai.vectorstore.VectorStore;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.Resource;
import org.springframework.stereotype.Service;

@Service
public class PenpotDesignService {

    private final ChatClient chatClient;
    private final VectorStore vectorStore;

    @Value("classpath:/prompts/penpot-design-prompt.st")
    private Resource penpotPromptTemplate;

    public PenpotDesignService(ChatClient.Builder chatClientBuilder, VectorStore vectorStore) {
        this.chatClient = chatClientBuilder.build();
        this.vectorStore = vectorStore;
    }

    public String generateDesignCode(String userRequest) {
        // 1. Retrieve design system context (retrieve more documents for comprehensive design system info)
        List<Document> designSystemDocs = vectorStore.similaritySearch(
            SearchRequest.builder()
                .query(userRequest + " design system colors fonts styles buttons sections")
                .topK(10) // Get more design system documents
                .build()
        );
        
        String designSystem = designSystemDocs.stream()
                .map(Document::getText)
                .filter(text -> text.contains("Design System") || 
                               text.contains("Ollca") ||
                               text.contains("color") ||
                               text.contains("font") ||
                               text.contains("button") ||
                               text.contains("spacing"))
                .collect(Collectors.joining("\n"));

        // 2. Create prompt with design system context
        SystemPromptTemplate systemPromptTemplate = new SystemPromptTemplate(penpotPromptTemplate);
        Prompt prompt = new Prompt(List.of(
                systemPromptTemplate.createMessage(Map.of(
                    "designSystem", designSystem,
                    "userRequest", userRequest
                )),
                new UserMessage("Generate the Penpot plugin code for: " + userRequest)));
        
        // 3. Generate the response
        return chatClient.prompt(prompt).call().content();
    }
}
