package com.luv2code.aoepdemo.dao;

import com.luv2code.aoepdemo.Account;
import org.springframework.stereotype.Repository;

@Repository
public class AccountDAOImpl implements AccountDAO {

    @Override
    public void addAccount(Account account, boolean vipFlag) {

        System.out.println("AccountDAOImpl: Doing my DB work adding an account");
        System.out.println("Account Name: " + account.getName());
        System.out.println("Account Level: " + account.getLevel());
        System.out.println("VIP Flag: " + vipFlag);
    }
}

