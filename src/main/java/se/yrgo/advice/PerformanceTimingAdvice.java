package se.yrgo.advice;

import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class PerformanceTimingAdvice {

	@Around("execution(* se.yrgo.services..*(..)) || execution(* se.yrgo.dataaccess..*(..))")
	public Object timeMethod(ProceedingJoinPoint method) throws Throwable {
		long startTime = System.nanoTime();

		Object result = method.proceed();

		long endTime = System.nanoTime();
		double timeTaken = (endTime - startTime) / 1000000.0;

		System.out.println("Time taken for the method "
				+ method.getSignature().getName()
				+ " from the class "
				+ method.getTarget().getClass().getName()
				+ " took "
				+ timeTaken
				+ "ms");

		return result;
	}
}