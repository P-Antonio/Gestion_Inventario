package com.Keycloak.Oauth2.Controller;

import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/test")
public class TestController {
    @GetMapping("/admin")
    @PreAuthorize("hasRole('Admin')")
    public String helloAdmin (){
        return "hola admin";
    }

    @GetMapping("/user")
    @PreAuthorize("hasRole('User') or ('Admin')")
    public String helloUser (){
        return "hola user";
    }
}
