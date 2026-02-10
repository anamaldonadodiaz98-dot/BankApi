package com.Cashier.BankApi.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.Cashier.BankApi.models.BankAccount;
import com.Cashier.BankApi.repository.BankAccounts;

@Service
public class BankAccountsServiceImpl implements BankAccountsService {

    private final BankAccounts bankAccounts;

    public BankAccountsServiceImpl(BankAccounts bankAccounts) {
        this.bankAccounts = bankAccounts;
    }

    @Override
    public List<BankAccount> getAllBankAccounts() {
        return bankAccounts.findAll();
    }   
    @Override
    public BankAccount postCreateNewBankAccount(BankAccount entity) {
        return bankAccounts.save(entity);
    }

}
