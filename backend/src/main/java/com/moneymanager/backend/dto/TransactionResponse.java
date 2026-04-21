package com.moneymanager.backend.dto;

import com.moneymanager.backend.model.TransactionType;

import java.math.BigDecimal;
import java.time.LocalDate;

public class TransactionResponse {
    private Long id;
    private TransactionType type;
    private BigDecimal amount;
    private String category;
    private String note;
    private LocalDate transactionDate;

    public TransactionResponse(Long id, TransactionType type, BigDecimal amount, String category, String note, LocalDate transactionDate) {
        this.id = id;
        this.type = type;
        this.amount = amount;
        this.category = category;
        this.note = note;
        this.transactionDate = transactionDate;
    }

    public Long getId() {
        return id;
    }

    public TransactionType getType() {
        return type;
    }

    public BigDecimal getAmount() {
        return amount;
    }

    public String getCategory() {
        return category;
    }

    public String getNote() {
        return note;
    }

    public LocalDate getTransactionDate() {
        return transactionDate;
    }
}
