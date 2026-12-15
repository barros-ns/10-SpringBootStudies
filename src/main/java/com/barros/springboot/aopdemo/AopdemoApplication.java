package com.barros.springboot.aopdemo;

import com.barros.springboot.aopdemo.dao.AccountDAO;
import com.barros.springboot.aopdemo.dao.MembershipDAO;
import com.barros.springboot.aopdemo.enitity.Account;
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
    public CommandLineRunner commandLineRunner(AccountDAO theAccountDAO, MembershipDAO theMembershipDAO){
        return runner ->{
//            demoTheBeforeAdvice(theAccountDAO,theMembershipDAO);

            demoTheAfterReturningAdvice(theAccountDAO);
        };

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
