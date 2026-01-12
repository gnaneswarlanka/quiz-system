package com.example.questions.service;

import java.util.List;

import org.hibernate.annotations.Cache;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.CachePut;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.cache.annotation.Caching;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.example.questions.dao.QuestionDao;
import com.example.questions.model.Questions;

@Service
public class QuestionServiceImpl implements QuestionService {
	
	@Autowired
	private QuestionDao questionDao;
	
	@CacheEvict(value="questCache",allEntries = true)
	public Questions create(Questions question) {
		return questionDao.save(question);
	}
	
	@Cacheable(value="questCache")
	public List<Questions> getAll(){
	    return questionDao.findAll(); 
	}
	@CacheEvict(value="questCache")
	public List<Questions> getAllQuestionsByQuizId(long quizId){
		return questionDao.findByQuizId(quizId);
	}

	@Cacheable(value="questCache",key="#id")
	public Questions getQuestion(long id) {
		return questionDao.findById(id).orElse(null);
	}
	@CacheEvict(value="questCache",allEntries=true)
	public Questions update(Questions question,long id) {
		Questions old=questionDao.findById(id).orElse(null);
		old.setQuizId(question.getQuizId());
		old.setQuestion(question.getQuestion());
		return questionDao.save(old);
	}
	@CacheEvict(value="questCache",allEntries=true)
	public String delete(long id) {
		Questions old=questionDao.findById(id).orElse(null);
		questionDao.deleteById(old.getId());
		return "Deleted successfully";
	}

}
