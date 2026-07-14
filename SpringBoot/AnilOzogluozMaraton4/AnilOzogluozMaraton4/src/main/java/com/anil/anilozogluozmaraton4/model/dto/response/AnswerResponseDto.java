package com.anil.anilozogluozmaraton4.model.dto.response;

import lombok.Builder;

@Builder
public record AnswerResponseDto(

        String answerContent,
        boolean correct

) {
}
