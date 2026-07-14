package com.ashutosh.rag_document_assistant.dto;

import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class SourceDto {

    private String filename;
    private Integer chunkIndex;
}
