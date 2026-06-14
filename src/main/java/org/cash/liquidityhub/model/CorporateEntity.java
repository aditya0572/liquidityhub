package org.cash.liquidityhub.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class CorporateEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long entityId;
    private String entityName;
    private String registrationNumber;
    private String country;
    private String currency;
    private Long parentEntityId;
    private String status;

    public Long getEntityId() {
        return entityId;
    }

    public void setEntityId(Long entityId) {
        this.entityId = entityId;
    }

    public String getEntityName() {
        return entityName;
    }

    public void setEntityName(String entityName) {
        this.entityName = entityName;
    }

    public String getRegistrationNumber() {
        return registrationNumber;
    }

    public void setRegistrationNumber(String registrationNumber) {
        this.registrationNumber = registrationNumber;
    }

    public String getCountry() {
        return country;
    }

    public void setCountry(String country) {
        this.country = country;
    }

    public String getCurrency() {
        return currency;
    }

    public void setCurrency(String currency) {
        this.currency = currency;
    }

    public Long getParentEntityId() {
        return parentEntityId;
    }

    public void setParentEntityId(Long parentEntityId) {
        this.parentEntityId = parentEntityId;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public CorporateEntity(Long entityId, String entityName, String registrationNumber, String country, String currency, Long parentEntityId, String status) {
        this.entityId = entityId;
        this.entityName = entityName;
        this.registrationNumber = registrationNumber;
        this.country = country;
        this.currency = currency;
        this.parentEntityId = parentEntityId;
        this.status = status;
    }

    public CorporateEntity() {
    }

    @Override
    public String toString() {
        return "CorporateEntity{" +
                "entityId=" + entityId +
                ", entityName='" + entityName + '\'' +
                ", registrationNumber='" + registrationNumber + '\'' +
                ", country='" + country + '\'' +
                ", currency='" + currency + '\'' +
                ", parentEntityId=" + parentEntityId +
                ", status='" + status + '\'' +
                '}';
    }
}
