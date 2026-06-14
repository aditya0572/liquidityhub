package org.cash.liquidityhub.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

import java.time.LocalDate;

@Entity
public class IntercompanyLoan {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long loanId;

    private Long lenderEntityId;
    private Long borrowerEntityId;
    private Double loanAmount;
    private String currency;
    private Double interestRate;
    private LocalDate valueDate;
    private LocalDate maturityDate;
    private Double outstandingBalance;
    private String status;

    public Long getLoanId() {
        return loanId;
    }

    public void setLoanId(Long loanId) {
        this.loanId = loanId;
    }

    public Long getLenderEntityId() {
        return lenderEntityId;
    }

    public void setLenderEntityId(Long lenderEntityId) {
        this.lenderEntityId = lenderEntityId;
    }

    public Long getBorrowerEntityId() {
        return borrowerEntityId;
    }

    public void setBorrowerEntityId(Long borrowerEntityId) {
        this.borrowerEntityId = borrowerEntityId;
    }

    public Double getLoanAmount() {
        return loanAmount;
    }

    public void setLoanAmount(Double loanAmount) {
        this.loanAmount = loanAmount;
    }

    public String getCurrency() {
        return currency;
    }

    public void setCurrency(String currency) {
        this.currency = currency;
    }

    public Double getInterestRate() {
        return interestRate;
    }

    public void setInterestRate(Double interestRate) {
        this.interestRate = interestRate;
    }

    public LocalDate getValueDate() {
        return valueDate;
    }

    public void setValueDate(LocalDate valueDate) {
        this.valueDate = valueDate;
    }

    public LocalDate getMaturityDate() {
        return maturityDate;
    }

    public void setMaturityDate(LocalDate maturityDate) {
        this.maturityDate = maturityDate;
    }

    public Double getOutstandingBalance() {
        return outstandingBalance;
    }

    public void setOutstandingBalance(Double outstandingBalance) {
        this.outstandingBalance = outstandingBalance;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public IntercompanyLoan(Long loanId, Long lenderEntityId, Long borrowerEntityId, Double loanAmount, String currency, Double interestRate, LocalDate valueDate, LocalDate maturityDate, Double outstandingBalance, String status) {
        this.loanId = loanId;
        this.lenderEntityId = lenderEntityId;
        this.borrowerEntityId = borrowerEntityId;
        this.loanAmount = loanAmount;
        this.currency = currency;
        this.interestRate = interestRate;
        this.valueDate = valueDate;
        this.maturityDate = maturityDate;
        this.outstandingBalance = outstandingBalance;
        this.status = status;
    }

    public IntercompanyLoan() {
    }

    @Override
    public String toString() {
        return "IntercompanyLoan{" +
                "loanId=" + loanId +
                ", lenderEntityId=" + lenderEntityId +
                ", borrowerEntityId=" + borrowerEntityId +
                ", loanAmount=" + loanAmount +
                ", currency='" + currency + '\'' +
                ", interestRate=" + interestRate +
                ", valueDate=" + valueDate +
                ", maturityDate=" + maturityDate +
                ", outstandingBalance=" + outstandingBalance +
                ", status='" + status + '\'' +
                '}';
    }
}
