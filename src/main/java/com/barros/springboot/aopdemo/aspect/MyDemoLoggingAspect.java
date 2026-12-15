package com.barros.springboot.aopdemo.aspect;

import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.aspectj.lang.annotation.Pointcut;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class MyDemoLoggingAspect {
    // This is where we add all of our related advices for logging

    //let's start with a @Before advice
    @Pointcut("execution(* com.barros.springboot.aopdemo.dao.*.*(..))")
    private void forDAOPackage(){}

    @Before("forDAOPackage()")
    public void beforeAddAccountAdvice(){
        System.out.println("\n====>>> Executing @Before advice on method");
    }

    @Before("forDAOPackage()")
    public void performApoiAnalytics(){
        System.out.println("====>>> Performing API analytics");
    }
}