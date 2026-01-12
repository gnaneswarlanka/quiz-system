package com.example.questions.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.questions.model.Questions;
import com.example.questions.service.QuestionService;
import com.example.questions.service.QuestionServiceImpl;

@RestController
@RequestMapping("question")
public class QuestionController {

	@Autowired
	QuestionService questionService;

	@PostMapping(value="/create",consumes= {MediaType.APPLICATION_JSON_VALUE,MediaType.APPLICATION_XML_VALUE},produces= {MediaType.APPLICATION_JSON_VALUE,MediaType.APPLICATION_XML_VALUE})
	public Questions create(@RequestBody Questions question) {
		return questionService.create(question);
	}
	@GetMapping(value="/",produces= {MediaType.APPLICATION_JSON_VALUE,MediaType.APPLICATION_XML_VALUE})
	public ResponseEntity<List<Questions>> getall() {
		List<Questions> questions = questionService.getAll();
		
		if (questions.isEmpty()) {
			return ResponseEntity.noContent().build();
		}
		
		return ResponseEntity.ok(questions);
	}
	@GetMapping("/quizId/{quizId}")
	public List<Questions> getAllquestionsByQuizId(@PathVariable long quizId){
		return questionService.getAllQuestionsByQuizId(quizId);
	}

	@GetMapping(value="/{id}",produces= {MediaType.APPLICATION_JSON_VALUE,MediaType.APPLICATION_XML_VALUE})
	public Questions getQuestion(@PathVariable long id) {
		return questionService.getQuestion(id);
	}
	
	@PutMapping(path="/update/{id}",consumes= {MediaType.APPLICATION_JSON_VALUE,MediaType.APPLICATION_XML_VALUE},produces= {MediaType.APPLICATION_JSON_VALUE,MediaType.APPLICATION_XML_VALUE})
	public Questions updateQuestion(@RequestBody Questions question, @PathVariable long id) {
		return questionService.update(question, id);
	}
	
	@DeleteMapping(path="/delete/{id}",produces= {MediaType.APPLICATION_JSON_VALUE,MediaType.APPLICATION_XML_VALUE})
	public String delete(@PathVariable long id) {
		return questionService.delete(id);
	}
}
