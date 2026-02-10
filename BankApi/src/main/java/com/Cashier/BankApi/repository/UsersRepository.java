package com.Cashier.BankApi.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.Cashier.BankApi.models.User;

public interface UsersRepository extends JpaRepository<User, Long> {

}
