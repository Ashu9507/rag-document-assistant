package com.ashutosh.rag_document_assistant.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class AskRequest {

    private String sessionId;
    @NotBlank
    private String question;

}
