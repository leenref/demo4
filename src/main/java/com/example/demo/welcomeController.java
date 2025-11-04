package com.example.demo;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class welcomeController {


    @GetMapping("/name")
    public String getName(){
        return "Leen";
    }

    @GetMapping("/age")
    public String getAge(){
        return "23";
    }

    @GetMapping("/check/status")
    public String check(){
        return "Everything OK";
    }

    @GetMapping("/health")
    public String getHealth(){
        return "Server health is up and running";
    }

    @GetMapping("/allNames")
    public String[] getAllnames(){
        return new String[]{"sara", "Leen","Nada"};
    }


}
