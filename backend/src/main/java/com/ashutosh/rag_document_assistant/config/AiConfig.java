package com.ashutosh.rag_document_assistant.config;

import dev.langchain4j.model.chat.ChatModel;
import dev.langchain4j.model.chat.StreamingChatModel;
import dev.langchain4j.model.embedding.EmbeddingModel;
import dev.langchain4j.model.ollama.OllamaChatModel;
import dev.langchain4j.model.ollama.OllamaEmbeddingModel;
import dev.langchain4j.model.ollama.OllamaStreamingChatModel;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.time.Duration;

@Configuration
public class AiConfig {

    @Value("${ollama.base-url}")
    private String baseUrl;

    @Value("${ollama.chat.model}")
    private String chatModel;

    @Value("${ollama.embedding.model}")
    private String embeddingModel;

    @Bean
    public EmbeddingModel embeddingModel() {

        return OllamaEmbeddingModel.builder()
                .baseUrl(baseUrl)
                .modelName(embeddingModel)
                .timeout(Duration.ofMinutes(2))
                .build();
    }

    @Bean
    public ChatModel chatModel() {

        return OllamaChatModel.builder()
                .baseUrl(baseUrl)
                .modelName(chatModel)
                .temperature(0.2)
                .timeout(Duration.ofMinutes(5))
                .build();
    }

    @Bean
    public StreamingChatModel streamingChatModel() {

        return OllamaStreamingChatModel.builder()
                .baseUrl(baseUrl)
                .modelName(chatModel)
                .temperature(0.2)
                .timeout(Duration.ofMinutes(5))
                .build();
    }
}