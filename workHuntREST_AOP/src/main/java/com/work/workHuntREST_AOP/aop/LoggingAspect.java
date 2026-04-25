package com.work.workHuntREST_AOP.aop;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.After;
import org.aspectj.lang.annotation.AfterReturning;
import org.aspectj.lang.annotation.AfterThrowing;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

@Component
@Aspect
public class LoggingAspect {
	
	private static final Logger Logger1= LoggerFactory.getLogger(LoggingAspect.class);
	
	// return type, class name, method name, args
	
	// return_type class_name.method_name(args)
	
	 //* means for all .. as per above signature 
	
	/*
	   @Before("execution(* *.*(..))")  
	*/
	
	@Before("execution(* com.work.workHuntREST_AOP.service.JobService.*(..)) || execution(* com.work.workHuntREST_AOP.model.JobPost.*(..))")
	public void logMethodCall(JoinPoint jp) {
		Logger1.info("Method invoked : "+ jp.getSignature().getName());
	}
	
	@After("execution(* com.work.workHuntREST_AOP.service.JobService.getJob(..)) || execution(* com.work.workHuntREST_AOP.service.JobService.updateJob(..))")
	public void logMethodExecuted(JoinPoint jp) {
		Logger1.info("Method executed : "+ jp.getSignature().getName());
	}
	
	@AfterThrowing("execution(* com.work.workHuntREST_AOP.service.JobService.getJob(..)) || execution(* com.work.workHuntREST_AOP.service.JobService.updateJob(..))")
	public void logMethodCrash(JoinPoint jp) {
		Logger1.info("Method crashed : "+ jp.getSignature().getName());
	}
	
	@AfterReturning("execution(* com.work.workHuntREST_AOP.service.JobService.getJob(..)) || execution(* com.work.workHuntREST_AOP.service.JobService.updateJob(..))")
	public void logMethodExecutedSuccess(JoinPoint jp) {
		Logger1.info("Method Executed Successfully : "+ jp.getSignature().getName());
	}
	
	// @After acts like @AfterFinally but there is no such annotation. It acts like finally
	
	/*
	 * AOP CONCEPTS:
	 * 
	 * 1) Join Point
	 * 2) Advice
	 * 3) Aspect
	 * 4) Pointcut
	 * 5) Target Object
	 * 6) Proxy
	 * 7) Weaving
	 * 8) Type of Advice 
	 *    ->Before
	 *    ->After
	 *    ->AfterThrowing
	 *    ->AfterReturning
	 */
	
	/*
	 * Aspect is like class here, Advice is like method here, Pointcut is like annotation parameter here
	 * Weaving is Runtime binding
	 */
	
}
