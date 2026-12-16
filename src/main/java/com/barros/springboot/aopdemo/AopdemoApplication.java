package com.barros.springboot.aopdemo;

import com.barros.springboot.aopdemo.dao.AccountDAO;
import com.barros.springboot.aopdemo.dao.MembershipDAO;
import com.barros.springboot.aopdemo.enitity.Account;
import com.barros.springboot.aopdemo.service.TrafficFortuneService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import java.util.List;

@SpringBootApplication
public class AopdemoApplication {

    public static void main(String[] args) {
        SpringApplication.run(AopdemoApplication.class, args);
    }

    @Bean
    public CommandLineRunner commandLineRunner(AccountDAO theAccountDAO,
                                               MembershipDAO theMembershipDAO,
                                               TrafficFortuneService theTrafficFortuneService){
        return runner ->{
//            demoTheBeforeAdvice(theAccountDAO,theMembershipDAO);

//            demoTheAfterReturningAdvice(theAccountDAO);

//            demoTheAfterThrowingAdvice(theAccountDAO);

//            demoTheAfterAdvice(theAccountDAO);

//            demoTheAroundAdvice(theTrafficFortuneService);

//            demoTeAroundAdviceHandleException(theTrafficFortuneService);
            
            demoTheAroundAdviceRethrowException(theTrafficFortuneService);
        };
    }

    private void demoTheAroundAdviceRethrowException(TrafficFortuneService theTrafficFortuneService) {
        System.out.println("\nMain Program: demoTheAroundAdviceRethrowException");

        System.out.println("Calling getFortune()");

        boolean tripWire = true;
        String data = theTrafficFortuneService.getFortune(tripWire);

        System.out.println("\nMy fortune is: " + data);

        System.out.println("Finished");
    }

    private void demoTeAroundAdviceHandleException(TrafficFortuneService theTrafficFortuneService) {
        System.out.println("\nMain Program: demotTeAroundAdviceHandleException");

        System.out.println("Calling getFortune()");

        boolean tripWire = true;

        String data = theTrafficFortuneService.getFortune(tripWire);

        System.out.println("\nMy fortune is: " + data);

        System.out.println("Finished");
    }

    private void demoTheAroundAdvice(TrafficFortuneService theTrafficFortuneService) {
        System.out.println("\nMain Program: demoTheAroundAdvice");

        System.out.println("Calling getFortune()");

        String data = theTrafficFortuneService.getFortune();

        System.out.println("\nMy fortune is: " + data);

        System.out.println("Finished");
    }

    private void demoTheAfterAdvice(AccountDAO theAccountDAO) {
        //call method to retrieve accounts
        List<Account> theAccounts = null;

        try{
            //add a boolean flag to simulate exception
            boolean tripWire = false;
            theAccounts = theAccountDAO.findAccounts(tripWire);
        }
        catch (Exception exc){
            System.out.println("\n\nMain program: ... caught exception: " + exc);
        }

        // Print results
        System.out.println("\nMain Program: demoTheAfterReturningAdvice " );
        System.out.println("----");
        System.out.println(theAccounts);
    }

    private void demoTheAfterThrowingAdvice(AccountDAO theAccountDAO) {
        //call method to retrieve accounts
        List<Account> theAccounts = null;

        try{
            //add a boolean flag to simulate exception
            boolean tripWire = true;
            theAccounts = theAccountDAO.findAccounts(tripWire);
        }
        catch (Exception exc){
            System.out.println("\n\nMain program: ... caught exception: " + exc);
        }

        // Print results
        System.out.println("\nMain Program: demoTheAfterReturningAdvice " );
        System.out.println("----");
        System.out.println(theAccounts);
    }

    private void demoTheAfterReturningAdvice(AccountDAO theAccountDAO) {
        //call method to retrieve accounts
        List<Account> theAccounts = theAccountDAO.findAccounts();

        // Print results
        System.out.println("\nMain Program: demoTheAfterReturningAdvice " );
        System.out.println("----");
        for(Account account : theAccounts){
            System.out.println(account);
        }
    }

    private void demoTheBeforeAdvice(AccountDAO theAccountDAO, MembershipDAO theMembershipDAO) {

        Account myAccount = new Account();
        myAccount.setName("TEST");
        myAccount.setLevel("200");

        //call the business method
        theAccountDAO.addAccount(myAccount, true);
        theAccountDAO.doWork();

        //call the accountDAO gett/setter methods
        theAccountDAO.setName("TEST");
        theAccountDAO.setServiceCode("123");

        theAccountDAO.getName();
        theAccountDAO.getServiceCode();

        //call the membership business method
        theMembershipDAO.addSillyMember();
        theMembershipDAO.goToSleep();

    }

}
