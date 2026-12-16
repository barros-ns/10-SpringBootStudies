package com.barros.springboot.aopdemo.aspect;

import com.barros.springboot.aopdemo.enitity.Account;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.Signature;
import org.aspectj.lang.annotation.*;
import org.aspectj.weaver.patterns.ArgsPointcut;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

import java.lang.classfile.MethodSignature;
import java.util.List;

@Aspect
@Component
@Order(2)
public class MyDemoLoggingAspect {
    // This is where we add all of our related advices for logging

    @Around("execution(* com.barros.springboot.aopdemo.service.*.getFortune(..))")
    public Object aroundGetFortune(ProceedingJoinPoint proceedingJoinPoint) throws Throwable{
        //print out method we are advising on
        String method = proceedingJoinPoint.getSignature().toShortString();
        System.out.println("\n====>>> Advising on: " + method);

        //get begin timestamp
        long begin  = System.currentTimeMillis();

        // execute the method
        Object result = null;
        try {
            result = proceedingJoinPoint.proceed();
        }
        catch (Exception exc){
            //log the exception
            System.out.println(exc.getMessage());

            //give user a custom message
            result = "major accident! No worries, your private AOP helicopter is on the way";
        }

        //get end timestamp
        long end = System.currentTimeMillis();

        //compute duration
        long duration =  end - begin;
        System.out.println("\n====>>> Durantion: " + duration/1000.0 + "seconds");

        return result;
    }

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

    @After("execution(* com.barros.springboot.aopdemo.dao.AccountDAO.findAccounts(..))")
    public void afterFinallyFindAccountsAdvice(JoinPoint joinPoint){
        //print out which method we are advising on
        String method = joinPoint.getSignature().toShortString();
        System.out.println("\n=====>>> Executing @After (finally) on Method: " + method);
    }

    @AfterThrowing(
            pointcut = "execution(* com.barros.springboot.aopdemo.dao.AccountDAO.findAccounts(..))",
            throwing = "exc"
    )
    public void afterThrowingFindAccountsAdvice(JoinPoint theJoinPoint, Throwable exc){
        //print out which method we are advising on
        String method = theJoinPoint.getSignature().toShortString();
        System.out.println("\n=====>>> Executing @AfterThrowing on Method: " + method);

        //log the exception
        System.out.println("\n=====>>> The exception is: " + exc);

    }

    //add a new advice for @AfterReturning on te findAccounts method
    @AfterReturning(
            pointcut = "execution(* com.barros.springboot.aopdemo.dao.AccountDAO.findAccounts(..))",
            returning = "result"
    )
    public void afterReturningFindAccountsAdvice(JoinPoint joinPoint, List<Account> result){

        //print out which method we are advising on
        String method = joinPoint.getSignature().toShortString();
        System.out.println("\n=====>>> Executing @AfterReturning on Method: " + method);

        //print out results of the method call
        System.out.println("=====>>> Result is: " + result);

        //Post Process the data
        //Convert the account names to uppercase
        convertAccountNamesToUpperCase(result);

        //Post Processed results
        System.out.println("=====>>> Result is: " + result);
    }

    private void convertAccountNamesToUpperCase(List<Account> result) {

        for(Account account : result){
            account.setName(account.getName().toUpperCase());
        }
    }


}