package com.anil.anilozogluozmaraton4.model.dto.response;

import java.util.List;

public record QuestionResponseDto(
         String content,
        List<String>answers
) {
}
