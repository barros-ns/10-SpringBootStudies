package com.barros.springboot.aopdemo.aspect;

import com.barros.springboot.aopdemo.enitity.Account;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.Signature;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.aspectj.weaver.patterns.ArgsPointcut;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

import java.lang.classfile.MethodSignature;

@Aspect
@Component
@Order(2)
public class MyDemoLoggingAspect {
    // This is where we add all of our related advices for logging

    @Before("com.barros.springboot.aopdemo.aspect.ExpressionsUtils.forDAOPackageNoGetterSetter()")
    public void beforeAddAccountAdvice(JoinPoint theJoinPoint){
        System.out.println("\n====>>> Executing @Before advice on method");

        //display the method signature
        Signature methodSignature = theJoinPoint.getSignature();
        System.out.println("Method signature: " + methodSignature);

        //display method arguments

        //get args

        Object[] args = theJoinPoint.getArgs();

        for(Object arg : args) {
            System.out.println("Arg: " + arg);
        }
        //loop through args

    }




}