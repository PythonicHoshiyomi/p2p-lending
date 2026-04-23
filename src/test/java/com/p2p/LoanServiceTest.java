package com.p2p;

import com.p2p.domain.Borrower;
import com.p2p.domain.Loan;
import com.p2p.service.LoanService;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

import java.math.BigDecimal;

public class LoanServiceTest {
    @Test
    void shouldRejectLoanWhenBorrowerNotVerified() {

        // =====================================================
        // SCENARIO:
        // Borrower tidak terverifikasi (KYC = false)
        // Ketika borrower mengajukan pinjaman
        // Maka sistem harus menolak dengan melempar exception
        // =====================================================

        // =========================
        // Arrange (Initial Condition)
        // =========================
        // Borrower belum lolos proses KYC
        Borrower borrower = new Borrower(false, 700);

        // Service untuk pengajuan loan
        LoanService loanService = new LoanService();

        // Jumlah pinjaman valid
        BigDecimal amount = BigDecimal.valueOf(1000);

        // =========================
        // Act (Action) + Assert
        // =========================
        // Saat Borrower mencoba mengajukan loan,
        // Sistem Menolak dengan cara melempar exception
        assertThrows(IllegalArgumentException.class, () -> loanService.createLoan(borrower, amount));
    }
    @Test
    public void shouldRejectLoanWhenAmountIsZeroOrNegative() {
        // Scenario:
        // Borrower valid (KYC = true, creditScore >= 700)
        // Amount <= 0
        // Ketika amount <= 0 sistem harus melempar exception

        // Borrower lolos KYC
        Borrower borrower = new Borrower(true, 700);
        // Service untuk pengajuan Loan
        LoanService loanService = new LoanService();
        // Jumlah pinjaman tidak valid
        BigDecimal amount = new BigDecimal(-1000);
        // Action + Assertion
        // Ketika borrower mengajukan pinjam dibawah atau sama dengan 0,
        // Sistem akan melemparkan Exception.
        assertThrows(IllegalArgumentException.class, () -> loanService.createLoan(borrower, amount));
        assertTrue(true);
    }

    @Test
    public void shouldApprovedLoanWhenCreditScoreHigh() {
        // Scenario:
        // Borrower terverifikasi (KYC = true)
        // creditScore >= threeshold (700)
        // Ketika kedua kondisi tersebut true,
        // Maka sistem harus membuat status borrower APPROVED

        // Borrower lolos KYC
        Borrower borrower = new Borrower(true,700);
        // Service untuk pengajuan loan
        LoanService loanService = new LoanService();
        // Nominal peminjaman
        BigDecimal amount = new BigDecimal(1000);
        // Hasil pembuatan peminjaman
        Loan resultLoan = loanService.createLoan(borrower, amount);
        // Assert
        // Sistem membuat status APPROVED
        assertEquals(Loan.Status.APPROVED, resultLoan.getStatus());
    }

    @Test
    public void shouldRejectLoanWhenCreditScoreLow() {
        // Scenario
        // Borrower terverifikasi (KYC = true)
        // creditScore < threeshold (700)

        // Borrower lolos KYC
        Borrower borrower = new Borrower(true, 500);
        // service untuk pengajuan loan
        LoanService loanService = new LoanService();
        // Nominal peminjaman
        BigDecimal amount = new BigDecimal(1000);
        // Hasil pembuatan peminjaman
        Loan resultLoan = loanService.createLoan(borrower, amount);
        // Assert
        // Sistem harus membuat status borrower menjadi REJECTED
        assertEquals(Loan.Status.REJECTED, resultLoan.getStatus());
    }
}
