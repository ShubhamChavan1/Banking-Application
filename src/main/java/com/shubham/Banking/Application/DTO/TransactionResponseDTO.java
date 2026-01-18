package com.shubham.Banking.Application.DTO;

import java.time.LocalDateTime;

import lombok.Data;

@Data
public class TransactionResponseDTO {

    private Double amount;
    private String type;
    private LocalDateTime createdAt;

    public TransactionResponseDTO(Double amount, String type, LocalDateTime createdAt) {
        this.amount = amount;
        this.type = type;
        this.createdAt = createdAt;
    }
}
