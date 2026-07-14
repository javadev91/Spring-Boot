package com.anil.anilozogluozmaraton4.service;

import com.anil.anilozogluozmaraton4.model.entity.Answer;
import com.anil.anilozogluozmaraton4.repository.AnswerRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@RequiredArgsConstructor
@Service
public class AnswerService {
    private final AnswerRepository answerRepository;


    public List<Answer> findByQuestionId(Long id) {
        return answerRepository.findByQuestionId(id);
    }
}
