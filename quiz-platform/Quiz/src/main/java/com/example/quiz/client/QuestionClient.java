package com.example.quiz.client;

import java.util.List;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;

import com.example.quiz.model.Questions;


@FeignClient(url="http://localhost:8080/",name="QuestionClient")
public interface QuestionClient {
	@GetMapping("/question/quizId/{quizId}")
	List<Questions> getAllquestionsByQuizId(@PathVariable long quizId);
	
	@PostMapping("/question/create")
	public Questions create(@RequestBody Questions question);
	
	@PutMapping("/question/update/{id}")
	public Questions updateQuestion(@RequestBody Questions question, @PathVariable long id);
	
	@DeleteMapping("/question/delete/{id}")
	public String delete(@PathVariable long id);
}


