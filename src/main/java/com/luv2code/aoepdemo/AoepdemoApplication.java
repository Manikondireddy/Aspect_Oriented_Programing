package com.luv2code.aoepdemo;

import com.luv2code.aoepdemo.dao.AccountDAO;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class AoepdemoApplication {

    public static void main(String[] args) {
        SpringApplication.run(AoepdemoApplication.class, args);
    }

    @Bean
    public CommandLineRunner commandLineRunner(AccountDAO accountDAO) {

        return runner -> {

            Account account = new Account();
            account.setName("Manikondireddy");
            account.setLevel("Gold");
            accountDAO.addAccount(account, true);
        };
    }
}

