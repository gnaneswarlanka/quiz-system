package com.example.questions.dao;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.questions.model.Questions;

@Repository
public interface QuestionDao extends JpaRepository<Questions, Long>{
	
	List<Questions> findByQuizId(Long quizId);
}
