package com.moneymanager.backend.dto;

import java.math.BigDecimal;
import java.time.LocalDate;

public class DailySummaryResponse {
    private LocalDate date;
    private BigDecimal totalExpense;
    private BigDecimal totalIncome;
    private BigDecimal totalBalanceAdded;
    private BigDecimal netChange;

    public DailySummaryResponse(LocalDate date, BigDecimal totalExpense, BigDecimal totalIncome, BigDecimal totalBalanceAdded, BigDecimal netChange) {
        this.date = date;
        this.totalExpense = totalExpense;
        this.totalIncome = totalIncome;
        this.totalBalanceAdded = totalBalanceAdded;
        this.netChange = netChange;
    }

    public LocalDate getDate() {
        return date;
    }

    public BigDecimal getTotalExpense() {
        return totalExpense;
    }

    public BigDecimal getTotalIncome() {
        return totalIncome;
    }

    public BigDecimal getTotalBalanceAdded() {
        return totalBalanceAdded;
    }

    public BigDecimal getNetChange() {
        return netChange;
    }
}
