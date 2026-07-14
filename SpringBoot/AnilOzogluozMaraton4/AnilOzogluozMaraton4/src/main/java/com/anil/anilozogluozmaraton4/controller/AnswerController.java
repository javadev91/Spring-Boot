package com.anil.anilozogluozmaraton4.controller;

import com.anil.anilozogluozmaraton4.service.QuestionService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import static com.anil.anilozogluozmaraton4.constant.EndPoints.QUESTION;


@RestController
@RequestMapping(QUESTION)
@RequiredArgsConstructor
public class AnswerController {
    private final QuestionService questionService;

//    @GetMapping
//    public ResponseEntity<List<QuestionWithAnswersDto>> getAllQuestions() {
//        return ResponseEntity.ok(questionService.getAllQuestionsWithAnswers());
//    }
//
//    @GetMapping("/{id}")
//    public ResponseEntity<QuestionWithAnswersDto> getQuestionDetails(@PathVariable Long id) {
//        return ResponseEntity.ok(questionService.getQuestionWithCorrectAnswer(id));
//    }
}
