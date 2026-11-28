package com.example.intquo.questions;

import com.example.intquo.flags.FeatureFlags;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.Map;

@RestController
public class QuestionController {
    @Autowired
    private QuestionRepository questionRepository;

    @Autowired
    private QuestionService questionService;

    @Autowired
    private FeatureFlags featureFlags;

    @PostMapping("/questions/ai-answer")
    public Map<String, String> getAiAnswer(@RequestBody Map<String, String> body) {
        if (!featureFlags.isAiAnswerEnabled()) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "AI answers are not enabled");
        }
        return Map.of("answer", questionService.getAIAnswer(body.getOrDefault("question", "")));
    }

    @GetMapping("/questions")
    public List<Question> getAllQuestions(){
        return questionRepository.findAll();
    }

    @GetMapping("/questions/topic/{topic}")
    public List<Question> getQuestionsByTopic(@PathVariable String topic){
        return questionRepository.findByTopic(topic);
    }

    @GetMapping("/questions/company/{company}")
    public List<Question> getQuestionsByCompany(@PathVariable String company){
        return questionRepository.findByCompany(company);
    }

    @GetMapping("/questions/college/{college}")
    public List<Question> getQuestionsByCollege(@PathVariable String college){
        return questionRepository.findByCollege(college);
    }
}
