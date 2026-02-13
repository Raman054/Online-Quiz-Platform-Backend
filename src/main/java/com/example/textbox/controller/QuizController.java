package com.example.textbox.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.example.textbox.entity.Question;
import com.example.textbox.service.QuestionService;

@RestController
@RequestMapping("/api")
@CrossOrigin(origins = "http://localhost:5173")
public class QuizController {

    @Autowired
    private QuestionService service;

    @GetMapping("/questions")
    public List<Question> getAllQuestions() {
        return service.getAllQuestions();
    }

    @PostMapping("/add")
    public Question addQuestion(@RequestBody Question question) {
        return service.addQuestion(question);
    }
}
