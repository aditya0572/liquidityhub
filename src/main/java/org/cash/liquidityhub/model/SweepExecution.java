package org.cash.liquidityhub.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

import java.time.LocalDate;

@Entity
public class SweepExecution {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long sweepId;

    private Long poolId;
    private LocalDate executionDate;
    private Double totalSweepAmount;
    private Integer membersSwept;
    private Double headerBalanceAfter;
    private String status;

    public Long getSweepId() {
        return sweepId;
    }

    public void setSweepId(Long sweepId) {
        this.sweepId = sweepId;
    }

    public Long getPoolId() {
        return poolId;
    }

    public void setPoolId(Long poolId) {
        this.poolId = poolId;
    }

    public LocalDate getExecutionDate() {
        return executionDate;
    }

    public void setExecutionDate(LocalDate executionDate) {
        this.executionDate = executionDate;
    }

    public Double getTotalSweepAmount() {
        return totalSweepAmount;
    }

    public void setTotalSweepAmount(Double totalSweepAmount) {
        this.totalSweepAmount = totalSweepAmount;
    }

    public Integer getMembersSwept() {
        return membersSwept;
    }

    public void setMembersSwept(Integer membersSwept) {
        this.membersSwept = membersSwept;
    }

    public Double getHeaderBalanceAfter() {
        return headerBalanceAfter;
    }

    public void setHeaderBalanceAfter(Double headerBalanceAfter) {
        this.headerBalanceAfter = headerBalanceAfter;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public SweepExecution(Long sweepId, Long poolId, LocalDate executionDate, Double totalSweepAmount, Integer membersSwept, Double headerBalanceAfter, String status) {
        this.sweepId = sweepId;
        this.poolId = poolId;
        this.executionDate = executionDate;
        this.totalSweepAmount = totalSweepAmount;
        this.membersSwept = membersSwept;
        this.headerBalanceAfter = headerBalanceAfter;
        this.status = status;
    }

    public SweepExecution() {
    }

    @Override
    public String toString() {
        return "SweepExecution{" +
                "sweepId=" + sweepId +
                ", poolId=" + poolId +
                ", executionDate=" + executionDate +
                ", totalSweepAmount=" + totalSweepAmount +
                ", membersSwept=" + membersSwept +
                ", headerBalanceAfter=" + headerBalanceAfter +
                ", status='" + status + '\'' +
                '}';
    }
}
