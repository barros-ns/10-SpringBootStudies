package com.barros.springboot.aopdemo.dao;

import com.barros.springboot.aopdemo.enitity.Account;

import java.util.List;

public interface AccountDAO {
    void addAccount(Account theAccount, boolean vipFlag);

    boolean doWork();

     String getName() ;

     void setName(String name);

     String getServiceCode() ;

     void setServiceCode(String serviceCode);

     List<Account> findAccounts();

    List<Account> findAccounts(boolean tripWire);
}
