package com.moneymanager.backend.repository;

import com.moneymanager.backend.model.MoneyTransaction;
import com.moneymanager.backend.model.TransactionType;
import com.moneymanager.backend.model.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;
import java.util.List;

public interface TransactionRepository extends JpaRepository<MoneyTransaction, Long> {
    List<MoneyTransaction> findByUserOrderByTransactionDateDescCreatedAtDesc(User user);
    List<MoneyTransaction> findByUserAndTransactionDate(User user, LocalDate transactionDate);
    List<MoneyTransaction> findByUserAndType(User user, TransactionType type);
}
