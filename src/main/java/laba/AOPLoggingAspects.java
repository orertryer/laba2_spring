package laba;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.*;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class AOPLoggingAspects {

    @Before("execution(* laba.DocFactory.*(..))")
    public void logBefore(JoinPoint joinPoint) {
        System.out.println("[BEFORE] DocFabric." + joinPoint.getSignature().getName());
    }

    @After("execution(* laba.DocFactory.*(..))")
    public void logAfter(JoinPoint joinPoint) {
        System.out.println("[AFTER] DocFabric." + joinPoint.getSignature().getName());
    }

    @Around("execution(* laba.DocFactory.*(..))")
    public Object logAroundDocFactory(ProceedingJoinPoint joinPoint) throws Throwable {
        String methodName = joinPoint.getSignature().getName();

        System.out.println("[START] DocFactory." + methodName);

        long start = System.currentTimeMillis();
        Object result = joinPoint.proceed();
        long end = System.currentTimeMillis();

        System.out.println("[END] DocFactory." + methodName + " | " + (end - start) + "ms");

        return result;
    }

    @Before("execution(* laba.CommandFactory.*(..))")
    public void logBeforeCommandFactory(JoinPoint joinPoint) {
        System.out.println("[BEFORE] CommandFactory." + joinPoint.getSignature().getName());
    }

    @After("execution(* laba.CommandFactory.*(..))")
    public void logAfterCommandFactory(JoinPoint joinPoint) {
        System.out.println("[AFTER] CommandFactory." + joinPoint.getSignature().getName());
    }

    @Around("execution(* laba.CommandFactory.*(..))")
    public Object logAroundCommandFactory(ProceedingJoinPoint joinPoint) throws Throwable {
        String methodName = joinPoint.getSignature().getName();

        System.out.println("[START] CommandFactory." + methodName);

        long start = System.currentTimeMillis();
        Object result = joinPoint.proceed();
        long end = System.currentTimeMillis();

        System.out.println("[END] CommandFactory." + methodName + " | " + (end - start) + "ms");

        return result;
    }

    @Before("execution(* laba.DocObserverLogger.*(..))")
    public void logBeforeDocObserverLogger(JoinPoint joinPoint) {
        String methodName = joinPoint.getSignature().getName();
        System.out.println("[BEFORE] DocObserverLogger." + methodName);
    }

    @After("execution(* laba.DocObserverLogger.*(..))")
    public void logAfterDocObserverLogger(JoinPoint joinPoint) {
        String methodName = joinPoint.getSignature().getName();
        System.out.println("[AFTER] DocObserverLogger." + methodName);
    }

    @Around("execution(* laba.DocObserverLogger.*(..))")
    public Object logAroundDocObserverLogger(ProceedingJoinPoint joinPoint) throws Throwable {
        String methodName = joinPoint.getSignature().getName();
        System.out.println("[START] DocObserverLogger." + methodName);

        long start = System.currentTimeMillis();
        Object result = joinPoint.proceed();
        long end = System.currentTimeMillis();

        System.out.println("[END] DocObserverLogger." + methodName + " | " + (end - start) + "ms");

        return result;
    }
}