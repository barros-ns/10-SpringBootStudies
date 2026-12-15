package com.barros.springboot.aopdemo.aspect;

import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class MyDemoLoggingAspect {
    // This is where we add all of our related advices for logging

    //let's start with a @Before advice
    @Before("execution(* com.barros.springboot.aopdemo.dao.*.*(..))")
    public void beforeAddAccountAdvice(){
        System.out.println("\n====>>> Executing @Before advice on method");
    }
}

// QUICK NOTE
// the recommended is using a package to narrow which methods will be executed, bounding only to the package, ...
// IntelliJ sometimes use additional packages and crashes the app cause AOP tries to execute every method that has ...
// "add" to it, so it crashes. If you want to test it out, remove the com.barros.. and let it be only (* add*(..))
// it may crash. :]