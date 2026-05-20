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

    @Before("execution(* laba.CommandExecutor.*(..))")
    public void logBeforeCommandExecutor(JoinPoint joinPoint) {
        String methodName = joinPoint.getSignature().getName();

        Object[] args = joinPoint.getArgs();
        Command cmd = (Command) args[0];

        System.out.println("[BEFORE] CommandExecutor." + methodName
                + cmd.getClass().getSimpleName());
    }

    @After("execution(* laba.CommandExecutor.*(..))")
    public void logAfterCommandExecutor(JoinPoint joinPoint) {
        String methodName = joinPoint.getSignature().getName();
        System.out.println("[AFTER] CommandExecutor." + methodName);
    }

    @Around("execution(* laba.CommandExecutor.executeCommand(..))")
    public Object logAround(ProceedingJoinPoint joinPoint) throws Throwable {
        long start = System.currentTimeMillis();

        Command command = (Command) joinPoint.getArgs()[0];
        System.out.println("[START] CommandExecutor." + command.getClass().getSimpleName());

        Object result = joinPoint.proceed();

        long end = System.currentTimeMillis();

        System.out.println("[END] CommandExecutor." + command.getClass().getSimpleName()
                + " | " + (end - start) + "ms");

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