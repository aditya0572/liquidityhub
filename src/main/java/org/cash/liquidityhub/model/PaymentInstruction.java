package org.cash.liquidityhub.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

import java.time.LocalDate;

@Entity
public class PaymentInstruction {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long instructionId;

    private Long initiatingEntityId;
    private Long payingEntityId;
    private String beneficiaryName;
    private String beneficiaryAccountRef;
    private Double amount;
    private String currency;
    private LocalDate paymentDate;
    private String purpose;
    private Long authorisedById;
    private String status;

    public Long getInstructionId() {
        return instructionId;
    }

    public void setInstructionId(Long instructionId) {
        this.instructionId = instructionId;
    }

    public Long getInitiatingEntityId() {
        return initiatingEntityId;
    }

    public void setInitiatingEntityId(Long initiatingEntityId) {
        this.initiatingEntityId = initiatingEntityId;
    }

    public Long getPayingEntityId() {
        return payingEntityId;
    }

    public void setPayingEntityId(Long payingEntityId) {
        this.payingEntityId = payingEntityId;
    }

    public String getBeneficiaryName() {
        return beneficiaryName;
    }

    public void setBeneficiaryName(String beneficiaryName) {
        this.beneficiaryName = beneficiaryName;
    }

    public String getBeneficiaryAccountRef() {
        return beneficiaryAccountRef;
    }

    public void setBeneficiaryAccountRef(String beneficiaryAccountRef) {
        this.beneficiaryAccountRef = beneficiaryAccountRef;
    }

    public Double getAmount() {
        return amount;
    }

    public void setAmount(Double amount) {
        this.amount = amount;
    }

    public String getCurrency() {
        return currency;
    }

    public void setCurrency(String currency) {
        this.currency = currency;
    }

    public LocalDate getPaymentDate() {
        return paymentDate;
    }

    public void setPaymentDate(LocalDate paymentDate) {
        this.paymentDate = paymentDate;
    }

    public String getPurpose() {
        return purpose;
    }

    public void setPurpose(String purpose) {
        this.purpose = purpose;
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

    public PaymentInstruction(Long instructionId, Long initiatingEntityId, Long payingEntityId, String beneficiaryName, String beneficiaryAccountRef, Double amount, String currency, LocalDate paymentDate, String purpose, Long authorisedById, String status) {
        this.instructionId = instructionId;
        this.initiatingEntityId = initiatingEntityId;
        this.payingEntityId = payingEntityId;
        this.beneficiaryName = beneficiaryName;
        this.beneficiaryAccountRef = beneficiaryAccountRef;
        this.amount = amount;
        this.currency = currency;
        this.paymentDate = paymentDate;
        this.purpose = purpose;
        this.authorisedById = authorisedById;
        this.status = status;
    }

    public PaymentInstruction() {
    }

    @Override
    public String toString() {
        return "PaymentInstruction{" +
                "instructionId=" + instructionId +
                ", initiatingEntityId=" + initiatingEntityId +
                ", payingEntityId=" + payingEntityId +
                ", beneficiaryName='" + beneficiaryName + '\'' +
                ", beneficiaryAccountRef='" + beneficiaryAccountRef + '\'' +
                ", amount=" + amount +
                ", currency='" + currency + '\'' +
                ", paymentDate=" + paymentDate +
                ", purpose='" + purpose + '\'' +
                ", authorisedById=" + authorisedById +
                ", status='" + status + '\'' +
                '}';
    }
}
