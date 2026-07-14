package com.anil.anilozogluozmaraton4.model.dto.response;

import lombok.Builder;

import java.util.List;

@Builder
public record QuestionDetailDTO (

        String question,
         List<String> answers,
         String correctAnswer

) {
}
