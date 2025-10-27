package com.example.controller;
import org.springframework.stereotype.Controller;
import com.example.service.UserService;

import java.util.List;

@Controller
public class UserController {

    private UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    public  void createUSer(String name){
        userService.addUser(name);
        System.out.println("User Added :" + name);
    }

    public  void listUser(){
        List<String> users = userService.getaAllUser();
        System.out.println("All Users : "+ users);

    }
}
