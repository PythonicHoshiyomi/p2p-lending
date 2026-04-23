package com.p2p.service;

import com.p2p.domain.*;

import java.math.BigDecimal;

public class LoanService {
    public Loan createLoan(Borrower borrower, BigDecimal amount) {
        validateBorrower(borrower);

        validateAmount(amount);

        Loan loan = new Loan();

        determineLoanStatus(borrower, loan);

        return loan;
    }

    private void validateBorrower(Borrower borrower) {
        if (!borrower.canApplyLoan()) {
            throw new IllegalArgumentException("Borrower not verified");
        }
    }

    private void validateAmount(BigDecimal amount) {
        if (amount.compareTo(BigDecimal.ZERO) <= 0) {
            throw  new IllegalArgumentException("Amount cannot be zero or negative!");
        }
    }

    private void determineLoanStatus(Borrower borrower, Loan loan) {
        if (borrower.getCreditScore() >= 600) {
            loan.approved();
        } else {
            loan.reject();
        }
    }
}
