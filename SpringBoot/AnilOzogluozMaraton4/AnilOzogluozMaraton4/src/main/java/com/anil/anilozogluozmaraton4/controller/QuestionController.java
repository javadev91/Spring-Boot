package com.anil.anilozogluozmaraton4.controller;

import com.anil.anilozogluozmaraton4.model.dto.response.BaseResponse;
import com.anil.anilozogluozmaraton4.model.dto.response.QuestionDetailDTO;
import com.anil.anilozogluozmaraton4.model.dto.response.QuestionResponseDto;
import com.anil.anilozogluozmaraton4.service.QuestionService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

import static com.anil.anilozogluozmaraton4.constant.EndPoints.QUESTION;

@RestController
@RequestMapping(QUESTION)
@RequiredArgsConstructor
public class QuestionController {
    private final QuestionService questionService;

    @GetMapping
    public ResponseEntity<BaseResponse<List<QuestionResponseDto>>> getAllQuestions() {
        List<QuestionResponseDto> questions = questionService.getAllQuestionsWithAnswers();
        return ResponseEntity.ok(
                BaseResponse.<List<QuestionResponseDto>>builder()
                        .code(200)
                        .success(true)
                        .message("Tüm sorular başarıyla listelendi")
                        .data(questions)
                        .build()
        );
    }

    @GetMapping("/{id}/answers")
    public ResponseEntity<BaseResponse<QuestionDetailDTO>> getQuestionDetails(@PathVariable Long id) {
        QuestionDetailDTO detail = questionService.getQuestionDetails(id);
        return ResponseEntity.ok(
                BaseResponse.<QuestionDetailDTO>builder()
                        .code(200)
                        .success(true)
                        .message("Soru detayları başarıyla getirildi")
                        .data(detail)
                        .build()
        );
    }
}
