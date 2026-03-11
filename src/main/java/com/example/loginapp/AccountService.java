
package com.example.loginapp;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;


@Service
public class AccountService {

    @Autowired
    AccountRepository repo;

    public List<Account> getAccounts(){
        return repo.findAll();
    }
}