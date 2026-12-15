package com.barros.springboot.aopdemo.dao;

import com.barros.springboot.aopdemo.enitity.Account;

public interface AccountDAO {
    void addAccount(Account theAccount, boolean vipFlag);

    boolean doWork();

    public String getName() ;

    public void setName(String name);

    public String getServiceCode() ;


    public void setServiceCode(String serviceCode);
}
