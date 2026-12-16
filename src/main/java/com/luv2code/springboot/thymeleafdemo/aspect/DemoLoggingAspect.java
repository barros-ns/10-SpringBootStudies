package com.luv2code.springboot.thymeleafdemo.aspect;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.Signature;
import org.aspectj.lang.annotation.AfterReturning;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.aspectj.lang.annotation.Pointcut;
import org.springframework.stereotype.Component;

import java.util.logging.Logger;

@Aspect
@Component
public class DemoLoggingAspect {

    //Setup logger
    private Logger myLogger = Logger.getLogger(getClass().getName());

    //Setup pointcut declarations
    @Pointcut("execution(* com.luv2code.springboot.thymeleafdemo.controller.*.*(..))")
    private void forControllerPackage(){}

    @Pointcut("execution(* com.luv2code.springboot.thymeleafdemo.service.*.*(..))")
    private void forServicePackage(){}

    @Pointcut("execution(* com.luv2code.springboot.thymeleafdemo.dao.*.*(..))")
    private void forDAOPackage(){}

    @Pointcut("forDAOPackage() || forControllerPackage() || forServicePackage()")
    private void forAppFlow(){}

    @Before("forAppFlow()")
    public void before(JoinPoint joinPoint){
        //Display the method
        Signature signature = joinPoint.getSignature();
        myLogger.info("====>> in @Before: Calling method: " + signature);

        //display the arguments

        //get arguments
        Object[] args = joinPoint.getArgs();

        //loop through
        for(Object arg : args){
            myLogger.info("====>> argument: " + arg);
        }
    }

    @AfterReturning(
            pointcut = "forAppFlow()",
            returning = "result"
    )
    public void afterReturning(JoinPoint joinPoint, Object result){

        //Display method returned
        String method = joinPoint.getSignature().toShortString();
        myLogger.info("====>> In @AfterReturning: from method: " + method);

        //display data returned
        myLogger.info("====>> result: " + result);
    }


}
