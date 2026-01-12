package com.example.quiz.logger;

import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class Logging {

//		@Before("execution(* com.example.demo.service.*.*(..))")
//	    public void logBefore(JoinPoint joinPoint) {
//	        String methodName = joinPoint.getSignature().getName();
//	        System.out.println("Entering method " + methodName);
//	    }
	//
//	    @After("execution(* com.example.demo.service.*.*(..))")
//	    public void logAfter(JoinPoint joinPoint) {
//	        String methodName = joinPoint.getSignature().getName();
//	        System.out.println("Exiting method " + methodName);
//	    }

	private static final Logger log = LoggerFactory.getLogger(Logging.class);

	@Around("execution(* com.example.quiz.*.*.*(..))")
	public Object logAround(ProceedingJoinPoint joinPoint) throws Throwable {
		String className = joinPoint.getSignature().getDeclaringType().getSimpleName();
		String methodName = joinPoint.getSignature().getName();

		log.info("Entering method {}::{}", className, methodName);

		Object result = joinPoint.proceed();

		log.info("Exiting method {}::{}", className, methodName);
		return result;
	}

}
