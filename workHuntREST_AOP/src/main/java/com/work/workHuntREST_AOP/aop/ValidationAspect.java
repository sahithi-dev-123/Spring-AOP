package com.work.workHuntREST_AOP.aop;

import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

@Component
@Aspect
public class ValidationAspect {
	
	private static final Logger Logger1= LoggerFactory.getLogger(ValidationAspect.class);
	
	@Around("execution(* com.work.workHuntREST_AOP.service.JobService.getJob(..)) && args(postId)")
	public Object validateAndUpdate(ProceedingJoinPoint jp, int postId) throws Throwable {
		
		if(postId<0) {
			Logger1.info("PostId is negative, updating it");
			postId = - postId;
			Logger1.info("New Value "+ postId);
		}
		
		Object obj = jp.proceed(new Object[] {postId});
		
		return obj;
	}

}
