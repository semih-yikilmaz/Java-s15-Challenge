package com.workintech.library.model;

import java.math.BigDecimal;

public class Invoice {
    private final int id;
    private final Loan loan;
    private final BigDecimal amount;
    private boolean paid = false;

    public Invoice(int id, Loan loan, BigDecimal amount) {
        this.id = id;
        this.loan = loan;
        this.amount = amount;
    }

    public int getId() {
        return id;
    }

    public Loan getLoan() {
        return loan;
    }

    public BigDecimal getAmount() {
        return amount;
    }

    public boolean isPaid() {
        return paid;
    }

    public boolean markAsPaid(){
        if (isPaid()) {
            return false;
        }

        paid = true;
        return true;
    }

    @Override
    public String toString() {
        return "Invoice{" +
                "id=" + id +
                ", loan=" + loan +
                ", amount=" + amount +
                ", paid=" + paid +
                '}';
    }
}
