package com.Cashier.BankApi.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.Cashier.BankApi.models.User;
import com.Cashier.BankApi.repository.UsersRepository;

@Service
public class UsersServiceImpl implements UsersService {

    private final UsersRepository usersRepository;
    
    public UsersServiceImpl(UsersRepository usersRepository) {
        this.usersRepository = usersRepository;
    }

    @Override
    public List<User> getAllUsers() {
        return usersRepository.findAll();
    }
    @Override
    public User postCreateNewUser(User entity) {
        return usersRepository.save(entity);
    }
    
}
