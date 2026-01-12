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
	
	public Questions addQuestionToQuiz(long quizId,Questions question ) {
		//call question service to create question
		Questions createdQuestion= questionClient.create(question);
		//call the quiz associated with the given id
		Quiz quiz=quizDao.findById(quizId).orElseThrow(()->new QuizNotFoundException("No quiz with the given ID found"));
		// add it up 
		if (quiz.getQuestions() == null) {
			quiz.setQuestions(new ArrayList<>()); 
			}
		quiz.getQuestions().add(createdQuestion);
		quizDao.save(quiz);
		return createdQuestion;
	}
	//Exception type 1
	public List<Quiz> getAll(){
		List<Quiz> quizzes= quizDao.findAll();
		
		if(quizzes.isEmpty()) {
			throw new NoQuizzesFoundException("None Found");
		}
//		List<Quiz> updatedQuizzes =new ArrayList<>();
//		for(Quiz quiz:quizzes) {
//			quiz.setQuestions(questionClient.getAllquestionsByQuizId(quiz.getId()));
//			updatedQuizzes.add(quiz);
//		}                                                                                                                                                                   
		//it denotes an empty set [] if none found, hence a seperate throw exception code is req.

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
	public String deleteQuiz(long id) {
		Quiz old=quizDao.findById(id).orElseThrow(()->new QuizNotFoundException("Quiz not found to delete"));
		quizDao.deleteById(old.getId());
		return "Deleted successfully";
	}
}
