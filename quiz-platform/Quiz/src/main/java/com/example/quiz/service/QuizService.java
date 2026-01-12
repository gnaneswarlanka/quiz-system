package com.example.quiz.service;

import java.util.List;

import com.example.quiz.model.Questions;
import com.example.quiz.model.Quiz;

public interface QuizService {

	Quiz addQuiz(Quiz quiz);
	
	List<Quiz> getAll();
	
	Quiz getQuiz(long id);
	
	Quiz updateQuiz(Quiz quiz,long id);
	
	String deleteQuiz(long id);
	
	Questions addQuestionToQuiz(long quizId,Questions question );

	
}
