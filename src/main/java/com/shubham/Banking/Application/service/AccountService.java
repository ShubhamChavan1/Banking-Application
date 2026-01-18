package com.shubham.Banking.Application.service;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import com.shubham.Banking.Application.DTO.AccountResponseDTO;
import com.shubham.Banking.Application.DTO.AmountRequestDTO;
import com.shubham.Banking.Application.DTO.CreateAccountRequestDTO;
import com.shubham.Banking.Application.DTO.TransactionResponseDTO;
import com.shubham.Banking.Application.Models.Account;
import com.shubham.Banking.Application.Models.Transactions;
import com.shubham.Banking.Application.Repository.AccountRepository;
import com.shubham.Banking.Application.Repository.TransactionRepository;

@Service
public class AccountService {

    private final AccountRepository accountRepository;
    private final TransactionRepository transactionRepository;

    public AccountService(AccountRepository accountRepository,
            TransactionRepository transactionRepository) {

        this.accountRepository = accountRepository;
        this.transactionRepository = transactionRepository;
    }

    // create acocunt
    public AccountResponseDTO createAccount(CreateAccountRequestDTO dto) {

        // * generate acc no for user
        String accountNumber = UUID.randomUUID().toString();

        Account account = Account.builder()
                .accountNumber(accountNumber)
                .emailAddress(dto.getEmailAddress())
                .phoneNo(dto.getPhone())
                .holderName(dto.getHolderName())
                .build();

        Account saved = accountRepository.save(account);
        return new AccountResponseDTO(saved);
    }

    // Deposit
    public AccountResponseDTO deposit(Long accountId, AmountRequestDTO dto) {

        Account account = accountRepository.findById(accountId)
                .orElseThrow(() -> new RuntimeException("Account not Found"));

        account.setBalance(account.getBalance() + dto.getAmount());
        accountRepository.save(account);

        transactionRepository.save(
                new Transactions(account, dto.getAmount(), "DEPOSIT")
        );
        return new AccountResponseDTO(account);
    }

    // withdraw
    public AccountResponseDTO withdraw(Long accountId, AmountRequestDTO dto) {
        Account account = accountRepository.findById(accountId)
                .orElseThrow(() -> new RuntimeException("Account not Found"));

        if (account.getBalance() < dto.getAmount()) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Insufficient balance"
            );
        }

        account.setBalance(account.getBalance() - dto.getAmount());
        accountRepository.save(account);

        transactionRepository.save(
                new Transactions(account, dto.getAmount(), "WITHDRAW")
        );

        return new AccountResponseDTO(account);
    }

    // show Transactions for an account id
    public List<TransactionResponseDTO> getTransactions(Long accountId) {

        List<Transactions> transactions = transactionRepository.findByAccountId(accountId);
        
        if (transactions.isEmpty()) {
            throw new ResponseStatusException(
                    HttpStatus.NOT_FOUND,
                    "No transactions found for this account"
            );
        }

        return transactions.stream()
                .map(transaction
                        -> new TransactionResponseDTO(
                        transaction.getAmount(),
                        transaction.getType(),
                        transaction.getCreatedAt()
                ))
                .toList();
    }

}
