package com.Cashier.BankApi.service;

import java.util.List;

import com.Cashier.BankApi.models.User;

public interface UsersService {

    List<User> getAllUsers();

    User postCreateNewUser(User entity);
}
