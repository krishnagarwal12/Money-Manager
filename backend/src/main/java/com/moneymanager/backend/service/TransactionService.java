package com.moneymanager.backend.service;

import com.moneymanager.backend.dto.DailySummaryResponse;
import com.moneymanager.backend.dto.TransactionRequest;
import com.moneymanager.backend.dto.TransactionResponse;
import com.moneymanager.backend.model.MoneyTransaction;
import com.moneymanager.backend.model.TransactionType;
import com.moneymanager.backend.model.User;
import com.moneymanager.backend.repository.TransactionRepository;
import com.moneymanager.backend.repository.UserRepository;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

@Service
public class TransactionService {

    private final TransactionRepository transactionRepository;
    private final UserRepository userRepository;

    public TransactionService(TransactionRepository transactionRepository, UserRepository userRepository) {
        this.transactionRepository = transactionRepository;
        this.userRepository = userRepository;
    }

    public TransactionResponse addTransaction(Authentication authentication, TransactionRequest request) {
        User user = getCurrentUser(authentication);
        MoneyTransaction tx = new MoneyTransaction();
        tx.setUser(user);
        tx.setType(request.getType());
        tx.setAmount(request.getAmount());
        tx.setCategory(request.getCategory());
        tx.setNote(request.getNote());
        tx.setTransactionDate(request.getTransactionDate() == null ? LocalDate.now() : request.getTransactionDate());
        MoneyTransaction saved = transactionRepository.save(tx);
        return toResponse(saved);
    }

    public List<TransactionResponse> getAllTransactions(Authentication authentication) {
        User user = getCurrentUser(authentication);
        return transactionRepository.findByUserOrderByTransactionDateDescCreatedAtDesc(user)
                .stream()
                .map(this::toResponse)
                .toList();
    }

    public DailySummaryResponse getDailySummary(Authentication authentication, LocalDate date) {
        User user = getCurrentUser(authentication);
        LocalDate queryDate = date == null ? LocalDate.now() : date;
        List<MoneyTransaction> transactions = transactionRepository.findByUserAndTransactionDate(user, queryDate);

        BigDecimal totalExpense = sumByType(transactions, TransactionType.EXPENSE);
        BigDecimal totalIncome = sumByType(transactions, TransactionType.INCOME);
        BigDecimal totalBalanceAdded = sumByType(transactions, TransactionType.BALANCE);
        BigDecimal netChange = totalIncome.add(totalBalanceAdded).subtract(totalExpense);

        return new DailySummaryResponse(queryDate, totalExpense, totalIncome, totalBalanceAdded, netChange);
    }

    private BigDecimal sumByType(List<MoneyTransaction> transactions, TransactionType type) {
        return transactions.stream()
                .filter(t -> t.getType() == type)
                .map(MoneyTransaction::getAmount)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
    }

    private TransactionResponse toResponse(MoneyTransaction t) {
        return new TransactionResponse(t.getId(), t.getType(), t.getAmount(), t.getCategory(), t.getNote(), t.getTransactionDate());
    }

    private User getCurrentUser(Authentication authentication) {
        String email = authentication.getName();
        return userRepository.findByEmail(email)
                .orElseThrow(() -> new IllegalArgumentException("User not found"));
    }
}
