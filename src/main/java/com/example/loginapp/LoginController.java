package com.example.loginapp;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;



@Controller
public class LoginController {

    @Autowired
    UserService service;

    @GetMapping("/")
    public String loginPage(){
        return "login";
    }

    @PostMapping("/login")
    public String login(String username,String password,Model model){

        User user = service.login(username,password);

        if(user!=null){
            return "dashboard";
        }

        model.addAttribute("error","Invalid Login");
        return "login";
    }
}