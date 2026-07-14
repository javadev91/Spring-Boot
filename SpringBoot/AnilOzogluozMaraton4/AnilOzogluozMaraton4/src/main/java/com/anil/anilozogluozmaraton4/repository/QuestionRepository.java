package com.anil.anilozogluozmaraton4.repository;

import com.anil.anilozogluozmaraton4.model.entity.Question;
import org.springframework.data.jpa.repository.JpaRepository;

public interface QuestionRepository extends JpaRepository<Question, Long> {

}
