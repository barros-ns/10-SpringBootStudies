package com.barros.springboot.aopdemo.aspect;

import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class MyApiAnalyticsAspect {

    @Before("com.barros.springboot.aopdemo.aspect.ExpressionsUtils.forDAOPackageNoGetterSetter()")
    public void performApoiAnalytics(){
        System.out.println("\n====>>> Performing API analytics");
    }



}
