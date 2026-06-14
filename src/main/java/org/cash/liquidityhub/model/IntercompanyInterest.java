package org.cash.liquidityhub.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

import java.time.LocalDate;

@Entity
public class IntercompanyInterest {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long interestId;

    private Long loanId;
    private String accrualPeriod;
    private Double accruedAmount;
    private Double settledAmount;
    private LocalDate settlementDate;
    private String status;

    public Long getInterestId() {
        return interestId;
    }

    public void setInterestId(Long interestId) {
        this.interestId = interestId;
    }

    public Long getLoanId() {
        return loanId;
    }

    public void setLoanId(Long loanId) {
        this.loanId = loanId;
    }

    public String getAccrualPeriod() {
        return accrualPeriod;
    }

    public void setAccrualPeriod(String accrualPeriod) {
        this.accrualPeriod = accrualPeriod;
    }

    public Double getAccruedAmount() {
        return accruedAmount;
    }

    public void setAccruedAmount(Double accruedAmount) {
        this.accruedAmount = accruedAmount;
    }

    public Double getSettledAmount() {
        return settledAmount;
    }

    public void setSettledAmount(Double settledAmount) {
        this.settledAmount = settledAmount;
    }

    public LocalDate getSettlementDate() {
        return settlementDate;
    }

    public void setSettlementDate(LocalDate settlementDate) {
        this.settlementDate = settlementDate;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public IntercompanyInterest(Long interestId, Long loanId, String accrualPeriod, Double accruedAmount, Double settledAmount, LocalDate settlementDate, String status) {
        this.interestId = interestId;
        this.loanId = loanId;
        this.accrualPeriod = accrualPeriod;
        this.accruedAmount = accruedAmount;
        this.settledAmount = settledAmount;
        this.settlementDate = settlementDate;
        this.status = status;
    }

    public IntercompanyInterest() {
    }

    @Override
    public String toString() {
        return "IntercompanyInterest{" +
                "interestId=" + interestId +
                ", loanId=" + loanId +
                ", accrualPeriod='" + accrualPeriod + '\'' +
                ", accruedAmount=" + accruedAmount +
                ", settledAmount=" + settledAmount +
                ", settlementDate=" + settlementDate +
                ", status='" + status + '\'' +
                '}';
    }
}