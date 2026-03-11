package com.example.loginapp;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;


@Service
public class TransactionService {

    @Autowired
    TransactionRepository repo;

    public List<Transaction> getTransactions(){
        return repo.findAll();
    }
}