package com.workintech.library.service;

import com.workintech.library.model.Invoice;
import com.workintech.library.model.Library;
import com.workintech.library.model.Loan;

import java.math.BigDecimal;

public class InvoiceService {

    private final Library library;
    private static final BigDecimal DAILY_FINE = BigDecimal.valueOf(5);

    public InvoiceService(Library library) {
        this.library = library;
    }

    public BigDecimal calculateFine(Loan loan) {
        return DAILY_FINE.multiply(BigDecimal.valueOf(loan.getLateDays()));
    }

    public boolean createInvoice(int invoiceId, int loanId) {
        Loan loan = library.getLoans().get(loanId);

        if (loan == null || !loan.isReturned() || loan.getLateDays() == 0) {
            return false;
        }

        for (Invoice invoice : library.getInvoices().values()) {
            if (invoice.getLoan().getId() == loanId) {
                return false;
            }
        }

        BigDecimal amount = calculateFine(loan);
        Invoice invoice = new Invoice(invoiceId, loan, amount);

        return library.addInvoice(invoice);
    }

    public boolean payInvoice(int invoiceId) {
        Invoice invoice = library.getInvoices().get(invoiceId);

        if (invoice == null) {
            return false;
        }

        return invoice.markAsPaid();
    }
}
