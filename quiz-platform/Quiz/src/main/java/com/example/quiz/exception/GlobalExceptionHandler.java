package com.example.quiz.exception;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

import com.example.quiz.exception.AllExceptions.NoQuizzesFoundException;

@ControllerAdvice
public class GlobalExceptionHandler {
	
//	@ExceptionHandler(QuizNotFoundException.class)
//	public String handleQuizNotFoundException(QuizNotFoundException ex) {
//		return ex.getMessage();
//	}
	@ExceptionHandler(NoQuizzesFoundException.class)
	public ResponseEntity<String> handleNoQuizzesFoundException(NoQuizzesFoundException ex){
		return ResponseEntity.internalServerError().body(ex.getMessage());
	}
	@ExceptionHandler(Exception.class)
	//superclass of exceptions for those exceptions we don't see coming
	public ResponseEntity<String> handleGenericExceptions(Exception ex){
		return ResponseEntity.badRequest().body(ex.getMessage());
	}
	
}
