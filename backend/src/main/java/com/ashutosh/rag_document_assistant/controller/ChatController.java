package com.ashutosh.rag_document_assistant.controller;

import com.ashutosh.rag_document_assistant.dto.AskRequest;
import com.ashutosh.rag_document_assistant.dto.AskResponse;
import com.ashutosh.rag_document_assistant.service.ChatService;
import com.ashutosh.rag_document_assistant.service.StreamingChatService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.method.annotation.StreamingResponseBody;

@RestController
@RequestMapping("/api/chat")
@RequiredArgsConstructor
public class ChatController {

    private final ChatService chatService;
    private final StreamingChatService streamingChatService;

    @PostMapping
    public ResponseEntity<AskResponse> sendMessage(@Valid @RequestBody AskRequest request) {

        return ResponseEntity.ok(chatService.ask(request));
    }

    @PostMapping(value = "/stream", produces = MediaType.TEXT_PLAIN_VALUE)
    public ResponseEntity<StreamingResponseBody> stream(
            @RequestBody AskRequest request) {

        StreamingResponseBody body =
                outputStream ->
                {
                    try {
                        streamingChatService.stream(request, outputStream);
                    } catch (InterruptedException e) {
                        throw new RuntimeException(e);
                    }
                };

        return ResponseEntity.ok(body);
    }
}
