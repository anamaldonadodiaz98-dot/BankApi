package com.Cashier.BankApi.Controller;

import org.springframework.web.bind.annotation.RestController;

import com.Cashier.BankApi.models.BankAccount;
import com.Cashier.BankApi.service.BankAccountsService;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;


@RestController
public class BankAccountsController {

    private final BankAccountsService bankAccountService;

    public BankAccountsController(BankAccountsService bankAccountService) {
        this.bankAccountService = bankAccountService;
    }

    @GetMapping("/BankAccounts")
    public List<BankAccount> getBankAccounts() {
        return bankAccountService.getAllBankAccounts();
    }
    @PostMapping("/BankAccounts")
    public BankAccount postCreateNewBankAccount(@RequestBody BankAccount entity) {
        return bankAccountService.postCreateNewBankAccount(entity);
    }
    
}