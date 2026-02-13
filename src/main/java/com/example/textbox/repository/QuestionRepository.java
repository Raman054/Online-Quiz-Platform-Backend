package com.example.textbox.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.textbox.entity.Question;

public interface QuestionRepository extends JpaRepository<Question, Long> {
}
