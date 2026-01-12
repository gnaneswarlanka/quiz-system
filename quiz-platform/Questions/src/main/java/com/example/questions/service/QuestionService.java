package com.example.questions.service;

import java.util.List;

import org.springframework.http.ResponseEntity;

import com.example.questions.model.Questions;

public interface QuestionService {
	
	Questions create(Questions question);
	List<Questions> getAll();
	Questions getQuestion(long id);
	Questions update(Questions question,long id);
	String delete(long id) ;
	List<Questions> getAllQuestionsByQuizId(long quizId);

}
