package com.Cashier.BankApi.service;

import java.util.List;

import com.Cashier.BankApi.models.BankAccount;

public interface BankAccountsService {

    List<BankAccount> getAllBankAccounts();

    BankAccount postCreateNewBankAccount(BankAccount entity);

}
