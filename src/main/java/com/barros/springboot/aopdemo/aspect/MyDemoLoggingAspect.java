package com.barros.springboot.aopdemo.aspect;

import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.aspectj.lang.annotation.Pointcut;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class MyDemoLoggingAspect {
    // This is where we add all of our related advices for logging

    @Before("com.barros.springboot.aopdemo.aspect.ExpressionsUtils.forDAOPackageNoGetterSetter()")
    public void beforeAddAccountAdvice(){
        System.out.println("\n====>>> Executing @Before advice on method");
    }




}