package org.cash.liquidityhub.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

import java.time.LocalDate;

@Entity
public class Placement {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long placementId;

    private Long entityId;
    private Long bankId;
    private String placementType;
    private Double principal;
    private String currency;
    private Double interestRate;
    private LocalDate placementDate;
    private LocalDate maturityDate;
    private Double expectedInterest;
    private String status;

    public Long getPlacementId() {
        return placementId;
    }

    public void setPlacementId(Long placementId) {
        this.placementId = placementId;
    }

    public Long getEntityId() {
        return entityId;
    }

    public void setEntityId(Long entityId) {
        this.entityId = entityId;
    }

    public Long getBankId() {
        return bankId;
    }

    public void setBankId(Long bankId) {
        this.bankId = bankId;
    }

    public String getPlacementType() {
        return placementType;
    }

    public void setPlacementType(String placementType) {
        this.placementType = placementType;
    }

    public Double getPrincipal() {
        return principal;
    }

    public void setPrincipal(Double principal) {
        this.principal = principal;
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

    public LocalDate getPlacementDate() {
        return placementDate;
    }

    public void setPlacementDate(LocalDate placementDate) {
        this.placementDate = placementDate;
    }

    public LocalDate getMaturityDate() {
        return maturityDate;
    }

    public void setMaturityDate(LocalDate maturityDate) {
        this.maturityDate = maturityDate;
    }

    public Double getExpectedInterest() {
        return expectedInterest;
    }

    public void setExpectedInterest(Double expectedInterest) {
        this.expectedInterest = expectedInterest;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public Placement(Long placementId, Long entityId, Long bankId, String placementType, Double principal, String currency, Double interestRate, LocalDate placementDate, LocalDate maturityDate, Double expectedInterest, String status) {
        this.placementId = placementId;
        this.entityId = entityId;
        this.bankId = bankId;
        this.placementType = placementType;
        this.principal = principal;
        this.currency = currency;
        this.interestRate = interestRate;
        this.placementDate = placementDate;
        this.maturityDate = maturityDate;
        this.expectedInterest = expectedInterest;
        this.status = status;
    }

    public Placement() {
    }

    @Override
    public String toString() {
        return "Placement{" +
                "placementId=" + placementId +
                ", entityId=" + entityId +
                ", bankId=" + bankId +
                ", placementType='" + placementType + '\'' +
                ", principal=" + principal +
                ", currency='" + currency + '\'' +
                ", interestRate=" + interestRate +
                ", placementDate=" + placementDate +
                ", maturityDate=" + maturityDate +
                ", expectedInterest=" + expectedInterest +
                ", status='" + status + '\'' +
                '}';
    }
}
