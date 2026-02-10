package com.Cashier.BankApi.Controller;

import org.springframework.web.bind.annotation.RestController;

import com.Cashier.BankApi.models.User;
import com.Cashier.BankApi.service.UsersService;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;



@RestController
public class UsersController {

    private final UsersService usersService;

    public UsersController(UsersService usersService) {
        this.usersService = usersService;
    }

    @GetMapping("/")
    public String hello() {
        return "Hello from UsersController!";
    }
    
    @GetMapping("/users")
    public List<User> getAllUsers() {
        return usersService.getAllUsers();
    }
    @PostMapping("/users")
    public User postCreateNewUser(@RequestBody User entity) {
        return usersService.postCreateNewUser(entity);
    }
    
}
