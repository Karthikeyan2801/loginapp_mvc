package com.example.loginapp;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;



@Controller
public class TransactionController {

    @Autowired
    TransactionService service;

    @GetMapping("/transactions")
    public String transactions(Model model){

        model.addAttribute("transactions",service.getTransactions());

        return "transactions";
    }
}