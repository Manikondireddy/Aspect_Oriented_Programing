package com.luv2code.aoepdemo.dao;

import com.luv2code.aoepdemo.Account;
import org.springframework.stereotype.Repository;

@Repository
public class MembershipDAOImpl implements MembershipDAO {


    public void addAccount() {
        System.out.println("MembershipDAOImpl: Doing my DB work adding a membership account");
    }


    public boolean addskillMembers() {
        return false;
    }

    @Override
    public void addAccount(Account account, boolean vipFlag) {

    }
}


