package com.shubham.Banking.Application.controller;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.shubham.Banking.Application.DTO.AccountResponseDTO;
import com.shubham.Banking.Application.DTO.AmountRequestDTO;
import com.shubham.Banking.Application.DTO.CreateAccountRequestDTO;
import com.shubham.Banking.Application.DTO.TransactionResponseDTO;
import com.shubham.Banking.Application.service.AccountService;

@RestController
@RequestMapping("/api/v1/accounts")
public class AccountController {

    private final AccountService accountService;

    public AccountController(AccountService accountService) {
        this.accountService = accountService;
    }

    @PostMapping
    public AccountResponseDTO createAccount(
            @RequestBody CreateAccountRequestDTO dto) {
        return accountService.createAccount(dto);
    }

    @PostMapping("/{id}/deposit")
    public AccountResponseDTO deposit(
            @PathVariable Long id,
            @RequestBody AmountRequestDTO dto) {
        return accountService.deposit(id, dto);
    }

    @PostMapping("/{id}/withdraw")
    public AccountResponseDTO withdraw(
            @PathVariable Long id,
            @RequestBody AmountRequestDTO dto) {
        return accountService.withdraw(id, dto);
    }

    @GetMapping("/{id}/transactions")
    public List<TransactionResponseDTO> getTransactions(@PathVariable Long id) {
        return accountService.getTransactions(id);
    }

}
