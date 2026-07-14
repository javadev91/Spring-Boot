package com.anil.anilozogluozmaraton4.init;

import com.anil.anilozogluozmaraton4.model.entity.Answer;
import com.anil.anilozogluozmaraton4.model.entity.Question;
import com.anil.anilozogluozmaraton4.repository.AnswerRepository;
import com.anil.anilozogluozmaraton4.repository.QuestionRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@RequiredArgsConstructor
public class DataInitializer implements CommandLineRunner {
    private final QuestionRepository questionRepository;
    private final AnswerRepository answerRepository;

    @Override
    public void run(String... args) throws Exception {
        // 1. Soru
        Question q1 = Question.builder()
                .questionContent("Türkiye'nin başkenti neresidir?")
                .build();
        questionRepository.save(q1);

        answerRepository.saveAll(List.of(
                Answer.builder().answerContent("İstanbul").correct(false).questionId(q1.getId()).build(),
                Answer.builder().answerContent("Ankara").correct(true).questionId(q1.getId()).build(),
                Answer.builder().answerContent("İzmir").correct(false).questionId(q1.getId()).build(),
                Answer.builder().answerContent("Sivas").correct(false).questionId(q1.getId()).build()
        ));

        // 2. Soru
        Question q2 = Question.builder()
                .questionContent("Java'da hangi anahtar kelime kalıtım için kullanılır?")
                .build();
        questionRepository.save(q2);

        answerRepository.saveAll(List.of(
                Answer.builder().answerContent("extends").correct(true).questionId(q2.getId()).build(),
                Answer.builder().answerContent("implements").correct(false).questionId(q2.getId()).build(),
                Answer.builder().answerContent("inherit").correct(false).questionId(q2.getId()).build()
        ));

        // 3. Soru
        Question q3 = Question.builder()
                .questionContent("Hangisi bir SQL veritabanı değildir?")
                .build();
        questionRepository.save(q3);

        answerRepository.saveAll(List.of(
                Answer.builder().answerContent("PostgreSQL").correct(false).questionId(q3.getId()).build(),
                Answer.builder().answerContent("MongoDB").correct(true).questionId(q3.getId()).build()

        ));

        System.out.println("📦 Başlangıç verileri yüklendi.");
    }
}
