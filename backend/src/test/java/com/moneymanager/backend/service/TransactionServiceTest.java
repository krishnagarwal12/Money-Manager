package com.moneymanager.backend.service;

import com.moneymanager.backend.dto.DailySummaryResponse;
import com.moneymanager.backend.model.MoneyTransaction;
import com.moneymanager.backend.model.TransactionType;
import com.moneymanager.backend.model.User;
import com.moneymanager.backend.repository.TransactionRepository;
import com.moneymanager.backend.repository.UserRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.security.core.Authentication;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class TransactionServiceTest {

    @Mock
    private TransactionRepository transactionRepository;

    @Mock
    private UserRepository userRepository;

    @Mock
    private Authentication authentication;

    @InjectMocks
    private TransactionService transactionService;

    @Test
    void shouldCalculateDailySummary() {
        User user = new User();
        user.setEmail("test@example.com");
        LocalDate date = LocalDate.now();

        MoneyTransaction expense = new MoneyTransaction();
        expense.setType(TransactionType.EXPENSE);
        expense.setAmount(BigDecimal.valueOf(500));
        expense.setTransactionDate(date);
        expense.setUser(user);

        MoneyTransaction income = new MoneyTransaction();
        income.setType(TransactionType.INCOME);
        income.setAmount(BigDecimal.valueOf(1000));
        income.setTransactionDate(date);
        income.setUser(user);

        when(authentication.getName()).thenReturn("test@example.com");
        when(userRepository.findByEmail("test@example.com")).thenReturn(Optional.of(user));
        when(transactionRepository.findByUserAndTransactionDate(user, date)).thenReturn(List.of(expense, income));

        DailySummaryResponse summary = transactionService.getDailySummary(authentication, date);

        assertEquals(BigDecimal.valueOf(500), summary.getTotalExpense());
        assertEquals(BigDecimal.valueOf(1000), summary.getTotalIncome());
        assertEquals(BigDecimal.ZERO, summary.getTotalBalanceAdded());
        assertEquals(BigDecimal.valueOf(500), summary.getNetChange());
    }
}
