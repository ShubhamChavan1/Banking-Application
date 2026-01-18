package com.shubham.Banking.Application.DTO;

import com.shubham.Banking.Application.Models.Account;

import lombok.Data;

@Data
public class AccountResponseDTO {
    private Long id;
    private String accountNumber;
    private String holderName;
    private Double balance;


     public AccountResponseDTO(Account account) {
        this.id = account.getId();
        this.accountNumber = account.getAccountNumber();
        this.holderName = account.getHolderName();
        this.balance = account.getBalance();
    }
}
