package com.barros.springboot.aopdemo.aspect;

import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class MyDemoLoggingAspect {
    // This is where we add all of our related advices for logging

    //let's start with a @Before advice

//    @Before("execution(public void addAccount())")
    @Before("execution(public void com.barros.springboot.aopdemo.dao.AccountDAOImpl.addAccount())")
    public void beforeAddAccountAdvice(){
        System.out.println("\n====>>> Executing @Before advice on method");
    }
}
