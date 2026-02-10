package com.Cashier.BankApi.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.Cashier.BankApi.models.BankAccount;

public interface BankAccounts extends JpaRepository<BankAccount, Long> {

}
