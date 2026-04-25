package com.work.workHuntREST_AOP.aop;

import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

@Component
@Aspect
public class PerformanceMonitorAspect {
	
	private static final Logger Logger1= LoggerFactory.getLogger(PerformanceMonitorAspect.class);
	
	@Around("execution(* com.work.workHuntREST_AOP.service.JobService.getJob(..)) || execution(* com.work.workHuntREST_AOP.service.JobService.*(..)) ")
	public Object monitorTime(ProceedingJoinPoint jp) throws Throwable {
		long start = System.currentTimeMillis();
		
		Object obj = jp.proceed();
		
		long end = System.currentTimeMillis();
		
		Logger1.info("Time Taken by " + jp.getSignature().getName()+ " is "+(end-start)+" ms");
		
		return obj;
	}

}
