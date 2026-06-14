package org.cash.liquidityhub.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

import java.time.LocalDate;

@Entity
public class AccountSignatory {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long signatoryId;

    private Long accountId;
    private Long userId;
    private String authorisationLevel;
    private LocalDate effectiveDate;
    private String status;

    public Long getSignatoryId() {
        return signatoryId;
    }

    public void setSignatoryId(Long signatoryId) {
        this.signatoryId = signatoryId;
    }

    public Long getAccountId() {
        return accountId;
    }

    public void setAccountId(Long accountId) {
        this.accountId = accountId;
    }

    public Long getUserId() {
        return userId;
    }

    public void setUserId(Long userId) {
        this.userId = userId;
    }

    public String getAuthorisationLevel() {
        return authorisationLevel;
    }

    public void setAuthorisationLevel(String authorisationLevel) {
        this.authorisationLevel = authorisationLevel;
    }

    public LocalDate getEffectiveDate() {
        return effectiveDate;
    }

    public void setEffectiveDate(LocalDate effectiveDate) {
        this.effectiveDate = effectiveDate;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public AccountSignatory(Long signatoryId, Long accountId, Long userId, String authorisationLevel, LocalDate effectiveDate, String status) {
        this.signatoryId = signatoryId;
        this.accountId = accountId;
        this.userId = userId;
        this.authorisationLevel = authorisationLevel;
        this.effectiveDate = effectiveDate;
        this.status = status;
    }

    public AccountSignatory() {

    }

    @Override
    public String toString() {
        return "AccountSignatory{" +
                "signatoryId=" + signatoryId +
                ", accountId=" + accountId +
                ", userId=" + userId +
                ", authorisationLevel='" + authorisationLevel + '\'' +
                ", effectiveDate=" + effectiveDate +
                ", status='" + status + '\'' +
                '}';
    }
}
