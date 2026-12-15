package com.barros.springboot.aopdemo.aspect;

import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Pointcut;

@Aspect
public class ExpressionsUtils {
    //let's start with a @Before advice
    @Pointcut("execution(* com.barros.springboot.aopdemo.dao.*.*(..))")
    public void forDAOPackage(){}

    //Create a pointCut for getter
    @Pointcut("execution(* com.barros.springboot.aopdemo.dao.*.get*(..))")
    public void getters(){}
    //Create a pointCut for setter
    @Pointcut("execution(* com.barros.springboot.aopdemo.dao.*.set*(..))")
    public void setters(){}

    //create pointcut: include package ... exclude getter/setter methods
    @Pointcut("forDAOPackage() && !(getters() || setters())")
    public void forDAOPackageNoGetterSetter(){}
}
