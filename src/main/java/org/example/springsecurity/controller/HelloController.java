package org.example.springsecurity.controller;


import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.security.Principal;

@RestController
public class HelloController {

    @GetMapping("/")
    public String hello() {
        return "Hello";
    }

    @GetMapping("/user")
    public String user(Principal principal) {
        return "Hello User " + principal.getName();
    }

    @GetMapping("/admin")
    public String admin(Principal principal) {
        return "Hello Admin " + principal.getName();
    }

}