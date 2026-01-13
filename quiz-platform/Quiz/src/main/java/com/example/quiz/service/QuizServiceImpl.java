package com.example.quiz.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.quiz.client.QuestionClient;
import com.example.quiz.dao.QuizDao;
import com.example.quiz.exception.AllExceptions.NoQuizzesFoundException;
import com.example.quiz.exception.AllExceptions.QuizNotFoundException;
import com.example.quiz.model.Questions;
import com.example.quiz.model.Quiz;

@Service
public class QuizServiceImpl implements QuizService{
	
	@Autowired
	private QuizDao quizDao;
	
	@Autowired
	private QuestionClient questionClient;
	
	
	public Quiz addQuiz(Quiz quiz) {
		return quizDao.save(quiz);
	}
	
	public Questions addQuestion(Questions question) {
		return questionClient.create(question);
	}
	//Exception type 1
	public List<Quiz> getAll(){
		List<Quiz> quizzes= quizDao.findAll();
		
		if(quizzes.isEmpty()) {
			throw new NoQuizzesFoundException("None Found");
		}

		return quizzes.stream()
			.map(quiz->
		{
			quiz.setQuestions(questionClient.getAllquestionsByQuizId(quiz.getId())
					);
			return quiz;
		})
		.toList();
	}
	//Exception type 2
	public Quiz getQuiz(long id) {
		Quiz old= quizDao.findById(id).orElseThrow(()->new QuizNotFoundException("Quiz not found with the given id"+id));
		old.setQuestions(questionClient.getAllquestionsByQuizId(id));
		return old;
		//here since we are passing a parameter, an error will be thrown when id not found, hence we can write exception for it in
	//the same line as code.
	}
	public Quiz updateQuiz(Quiz quiz,long id) {
		Quiz old=quizDao.findById(id).orElseThrow(()->new QuizNotFoundException("Quiz not found to update"));
		old.setTitle(quiz.getTitle());
		return quizDao.save(old);
	}
	
	public Questions updateQuestion(Questions questions, long id) {
		return questionClient.updateQuestion(questions, id);
	}
	public String deleteQuiz(long id) {
		Quiz old=quizDao.findById(id).orElseThrow(()->new QuizNotFoundException("Quiz not found to delete"));
		quizDao.deleteById(old.getId());
		return "Deleted successfully";
	}
	
	public String deleteQuestion(long id) {
		return questionClient.delete(id);
	}
}
