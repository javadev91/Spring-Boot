package com.anil.anilozogluozmaraton4.service;

import com.anil.anilozogluozmaraton4.exception.QuizException;
import com.anil.anilozogluozmaraton4.model.dto.response.QuestionDetailDTO;
import com.anil.anilozogluozmaraton4.model.dto.response.QuestionResponseDto;
import com.anil.anilozogluozmaraton4.model.entity.Answer;
import com.anil.anilozogluozmaraton4.model.entity.Question;
import com.anil.anilozogluozmaraton4.repository.QuestionRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

import static com.anil.anilozogluozmaraton4.exception.ErrorType.ResourceNotFoundException;

@RequiredArgsConstructor
@Service
public class QuestionService {
    private final QuestionRepository questionRepository;
    private final AnswerService answerService;


    public List<QuestionResponseDto> getAllQuestionsWithAnswers() {
        List<Question> questions = questionRepository.findAll();

        return questions.stream().map(question -> {
            List<String> answerTexts = answerService.findByQuestionId(question.getId())
                    .stream()
                    .map(Answer::getAnswerContent)
                    .toList();

            return new QuestionResponseDto(question.getQuestionContent(), answerTexts);
        }).toList();
    }


    public QuestionDetailDTO getQuestionDetails(Long questionId) {
        Question question = questionRepository.findById(questionId)
                .orElseThrow(() -> new QuizException(ResourceNotFoundException));

        List<Answer> answers = answerService.findByQuestionId(questionId);

        List<String> answerTexts = answers.stream()
                .map(Answer::getAnswerContent)
                .toList();

        String correctAnswer = answers.stream()
                .filter(Answer::isCorrect)
                .map(Answer::getAnswerContent)
                .findFirst()
                .orElse("No correct answer");

        return new QuestionDetailDTO(
                question.getQuestionContent(),
                answerTexts,
                correctAnswer
        );
    }
}
