package org.cash.liquidityhub.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

import java.time.LocalDate;

@Entity

public class DailyPosition {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long positionId;

    private Long accountId;
    private Long entityId;
    private LocalDate positionDate;
    private Double openingBalance;
    private Double totalCredits;
    private Double totalDebits;
    private Double closingBalance;
    private String currency;
    private String status;

    public Long getPositionId() {
        return positionId;
    }

    public void setPositionId(Long positionId) {
        this.positionId = positionId;
    }

    public Long getAccountId() {
        return accountId;
    }

    public void setAccountId(Long accountId) {
        this.accountId = accountId;
    }

    public Long getEntityId() {
        return entityId;
    }

    public void setEntityId(Long entityId) {
        this.entityId = entityId;
    }

    public LocalDate getPositionDate() {
        return positionDate;
    }

    public void setPositionDate(LocalDate positionDate) {
        this.positionDate = positionDate;
    }

    public Double getOpeningBalance() {
        return openingBalance;
    }

    public void setOpeningBalance(Double openingBalance) {
        this.openingBalance = openingBalance;
    }

    public Double getTotalCredits() {
        return totalCredits;
    }

    public void setTotalCredits(Double totalCredits) {
        this.totalCredits = totalCredits;
    }

    public Double getTotalDebits() {
        return totalDebits;
    }

    public void setTotalDebits(Double totalDebits) {
        this.totalDebits = totalDebits;
    }

    public Double getClosingBalance() {
        return closingBalance;
    }

    public void setClosingBalance(Double closingBalance) {
        this.closingBalance = closingBalance;
    }

    public String getCurrency() {
        return currency;
    }

    public void setCurrency(String currency) {
        this.currency = currency;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public DailyPosition(Long positionId, Long accountId, Long entityId, LocalDate positionDate, Double openingBalance, Double totalCredits, Double totalDebits, Double closingBalance, String currency, String status) {
        this.positionId = positionId;
        this.accountId = accountId;
        this.entityId = entityId;
        this.positionDate = positionDate;
        this.openingBalance = openingBalance;
        this.totalCredits = totalCredits;
        this.totalDebits = totalDebits;
        this.closingBalance = closingBalance;
        this.currency = currency;
        this.status = status;
    }

    public DailyPosition() {
    }

    @Override
    public String toString() {
        return "DailyPosition{" +
                "positionId=" + positionId +
                ", accountId=" + accountId +
                ", entityId=" + entityId +
                ", positionDate=" + positionDate +
                ", openingBalance=" + openingBalance +
                ", totalCredits=" + totalCredits +
                ", totalDebits=" + totalDebits +
                ", closingBalance=" + closingBalance +
                ", currency='" + currency + '\'' +
                ", status='" + status + '\'' +
                '}';
    }
}
