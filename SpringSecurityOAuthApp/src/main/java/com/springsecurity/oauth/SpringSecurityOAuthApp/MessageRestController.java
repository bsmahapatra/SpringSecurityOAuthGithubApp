package com.springsecurity.oauth.SpringSecurityOAuthApp;


import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class MessageRestController {

    @GetMapping("/")
    public String welcome(){
        return "Welcome to SpringSecurityOAuthApp ...";
    }
}
