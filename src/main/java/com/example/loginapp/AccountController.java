
package com.example.loginapp;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;


@Controller
public class AccountController {

    @Autowired
    AccountService service;

    @GetMapping("/accounts")
    public String accounts(Model model){

        model.addAttribute("accounts",service.getAccounts());

        return "accounts";
    }
}