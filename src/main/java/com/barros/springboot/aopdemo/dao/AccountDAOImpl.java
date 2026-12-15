package com.barros.springboot.aopdemo.dao;

import com.barros.springboot.aopdemo.enitity.Account;
import org.springframework.stereotype.Repository;

@Repository
public class AccountDAOImpl implements AccountDAO{

    @Override
    public void addAccount(Account theAccount, boolean vipFlag) {
        System.out.println(getClass() + ": DOING MY DB WORK: ADDING AN ACCOUNT ");
    }

    @Override
    public boolean doWork() {
        System.out.println(getClass() + ":  doWork()");
        return false;
    }
}
