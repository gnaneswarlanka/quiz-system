package com.example.quiz.controller;

import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.quiz.exception.AllExceptions.NoQuizzesFoundException;
import com.example.quiz.exception.AllExceptions.QuizNotFoundException;
import com.example.quiz.model.Questions;
import com.example.quiz.model.Quiz;
import com.example.quiz.service.QuizService;
import com.example.quiz.service.QuizServiceImpl;

@RestController
@RequestMapping("quiz")
public class QuizController {
	
	@Autowired
	private QuizServiceImpl quizService;
	
	
private static final Logger log = LoggerFactory.getLogger(QuizController.class);

	
	@GetMapping("/")
	public ResponseEntity<List<Quiz>> getAll(){
		log.info("Inside Get Method");
		return ResponseEntity.ok(quizService.getAll());
	}
	@GetMapping("/{id}")
	public ResponseEntity<Quiz> getQuiz(@PathVariable long id) {
		return ResponseEntity.ok(quizService.getQuiz(id));
	}
	@PostMapping("/create")
	public ResponseEntity<Quiz> createQuiz(@RequestBody Quiz  quiz) {
		return ResponseEntity.ok().body(quizService.addQuiz(quiz));
	}
	@PutMapping("/update/{id}")
	public ResponseEntity<Quiz> updateQuiz(@RequestBody Quiz quiz,@PathVariable long id) {
		return new ResponseEntity<>(quizService.updateQuiz(quiz, id),HttpStatus.OK);
	}
	@DeleteMapping("/delete/{id}")
	public ResponseEntity<String> deleteQuiz(@PathVariable long id) {
		return new ResponseEntity<>(quizService.deleteQuiz(id),HttpStatus.OK);
	}	
	@PostMapping("/questions")
	public Questions addQuestion(@RequestBody Questions question) {
	    return quizService.addQuestion(question);
	}

	@PutMapping("/question/update/{id}")
	public Questions updateQuestion(@RequestBody Questions question, @PathVariable long id) {
		return quizService.updateQuestion(question, id);
	}

	@DeleteMapping("/question/delete/{id}")
	public String delete(@PathVariable long id) {
		return quizService.deleteQuestion(id);
	}
}
