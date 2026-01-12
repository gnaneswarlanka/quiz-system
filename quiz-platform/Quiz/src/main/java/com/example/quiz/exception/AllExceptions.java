package com.example.quiz.exception;


@SuppressWarnings("serial")
public class AllExceptions {

	// we write static because this is a class inside another class, which needs an object to be created if static isn't cleared
	public static class NoQuizzesFoundException extends RuntimeException {
		
		public NoQuizzesFoundException(String msg) {
			super(msg);
		}
	}
	public static class QuizNotFoundException extends RuntimeException{
		
		public QuizNotFoundException(String msg){
			super(msg);
		}

	}
	
}
