package com.ashutosh.rag_document_assistant.service.impl;

import com.ashutosh.rag_document_assistant.dto.AskRequest;
import com.ashutosh.rag_document_assistant.service.PromptService;
import com.ashutosh.rag_document_assistant.service.StreamingChatService;
import dev.langchain4j.model.chat.StreamingChatModel;
import dev.langchain4j.model.chat.response.ChatResponse;
import dev.langchain4j.model.chat.response.StreamingChatResponseHandler;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.io.OutputStream;
import java.nio.charset.StandardCharsets;
import java.util.concurrent.CountDownLatch;

@Service
@RequiredArgsConstructor
public class StreamingChatServiceImpl
        implements StreamingChatService {

    private final StreamingChatModel streamingChatModel;
    private final PromptService promptService;

    @Override
    public void stream(AskRequest request, OutputStream outputStream) throws InterruptedException {

        String prompt = promptService.buildPrompt(request);

        CountDownLatch countDownLatch = new CountDownLatch(1);

        streamingChatModel.chat(prompt, new StreamingChatResponseHandler() {

            @Override
            public void onPartialResponse(String token) {

                try {

                    outputStream.write(token.getBytes(StandardCharsets.UTF_8));
                    outputStream.flush();

                } catch (IOException e) {

                    throw new RuntimeException(e);

                }

            }

            @Override
            public void onCompleteResponse(ChatResponse response) {

                countDownLatch.countDown();

            }

            @Override
            public void onError(Throwable error) {

                countDownLatch.countDown();

            }

        });

        countDownLatch.await();

    }
}
