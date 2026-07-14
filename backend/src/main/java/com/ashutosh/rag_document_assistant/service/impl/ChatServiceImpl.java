package com.ashutosh.rag_document_assistant.service.impl;

import com.ashutosh.rag_document_assistant.dto.AskRequest;
import com.ashutosh.rag_document_assistant.dto.AskResponse;
import com.ashutosh.rag_document_assistant.entity.ChatMessage;
import com.ashutosh.rag_document_assistant.service.*;
import dev.langchain4j.model.chat.ChatModel;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ChatServiceImpl implements ChatService {

        private final EmbeddingService embeddingService;
        private final SearchService searchService;
        private final ChatModel chatModel;
        private final ConversationMemoryService memoryService;
        private final PromptService promptService;

        @Override
        public AskResponse ask(AskRequest request) {

            //Save user message
            memoryService.saveUserMessage(request.getSessionId(), request.getQuestion());

            //Build RAG message
            String prompt = promptService.buildPrompt(request);

            String answer = chatModel.chat(prompt);

            memoryService.saveAssistantMessage(request.getSessionId(), answer);

            return AskResponse.builder()
                    .answer(answer)
                    .build();
        }

        //Helper method to convert history to text
        private String buildConversation(List<ChatMessage> history) {

            StringBuilder builder = new StringBuilder();

            for (ChatMessage message : history) {

                builder.append(message.getRole())
                        .append(": ")
                        .append(message.getContent())
                        .append("\n");
            }

            return builder.toString();
        }
}
