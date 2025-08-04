package com.example.CabinetDentaire.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.example.CabinetDentaire.Service.UserService;
import com.example.CabinetDentaire.entities.User;

@RestController
@RequestMapping(path = "test")
public class TestController {

    @Autowired
    private UserService userService ;

    @GetMapping(path = "imane")
    public String get()
    {
        return "hello imane " ;
    }

    @GetMapping(path = "getall")
    public List<User> getAll()
    {
        return this.userService.GetAll();
    }

    
}
