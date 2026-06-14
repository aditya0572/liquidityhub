package org.cash.liquidityhub.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

import java.time.LocalDate;

@Entity
public class PlacementRollover {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long rolloverId;

    private Long placementId;
    private LocalDate rolloverDate;
    private Double newPrincipal;
    private Double newInterestRate;
    private LocalDate newMaturityDate;
    private Long authorisedById;
    private String status;

    public Long getRolloverId() {
        return rolloverId;
    }

    public void setRolloverId(Long rolloverId) {
        this.rolloverId = rolloverId;
    }

    public Long getPlacementId() {
        return placementId;
    }

    public void setPlacementId(Long placementId) {
        this.placementId = placementId;
    }

    public LocalDate getRolloverDate() {
        return rolloverDate;
    }

    public void setRolloverDate(LocalDate rolloverDate) {
        this.rolloverDate = rolloverDate;
    }

    public Double getNewPrincipal() {
        return newPrincipal;
    }

    public void setNewPrincipal(Double newPrincipal) {
        this.newPrincipal = newPrincipal;
    }

    public Double getNewInterestRate() {
        return newInterestRate;
    }

    public void setNewInterestRate(Double newInterestRate) {
        this.newInterestRate = newInterestRate;
    }

    public LocalDate getNewMaturityDate() {
        return newMaturityDate;
    }

    public void setNewMaturityDate(LocalDate newMaturityDate) {
        this.newMaturityDate = newMaturityDate;
    }

    public Long getAuthorisedById() {
        return authorisedById;
    }

    public void setAuthorisedById(Long authorisedById) {
        this.authorisedById = authorisedById;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public PlacementRollover(Long rolloverId, Long placementId, LocalDate rolloverDate, Double newPrincipal, Double newInterestRate, LocalDate newMaturityDate, Long authorisedById, String status) {
        this.rolloverId = rolloverId;
        this.placementId = placementId;
        this.rolloverDate = rolloverDate;
        this.newPrincipal = newPrincipal;
        this.newInterestRate = newInterestRate;
        this.newMaturityDate = newMaturityDate;
        this.authorisedById = authorisedById;
        this.status = status;
    }

    public PlacementRollover() {
    }

    @Override
    public String toString() {
        return "PlacementRollover{" +
                "rolloverDate=" + rolloverDate +
                ", rolloverId=" + rolloverId +
                ", placementId=" + placementId +
                ", newPrincipal=" + newPrincipal +
                ", newInterestRate=" + newInterestRate +
                ", newMaturityDate=" + newMaturityDate +
                ", authorisedById=" + authorisedById +
                ", status='" + status + '\'' +
                '}';
    }
}
