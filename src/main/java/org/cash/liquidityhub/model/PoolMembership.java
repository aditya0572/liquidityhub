package org.cash.liquidityhub.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class PoolMembership {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long membershipId;

    private Long poolId;
    private Long memberAccountId;
    private Double targetBalance;
    private Double minimumBalance;
    private String sweepDirection;
    private String status;

    public Long getMembershipId() {
        return membershipId;
    }

    public void setMembershipId(Long membershipId) {
        this.membershipId = membershipId;
    }

    public Long getPoolId() {
        return poolId;
    }

    public void setPoolId(Long poolId) {
        this.poolId = poolId;
    }

    public Long getMemberAccountId() {
        return memberAccountId;
    }

    public void setMemberAccountId(Long memberAccountId) {
        this.memberAccountId = memberAccountId;
    }

    public Double getTargetBalance() {
        return targetBalance;
    }

    public void setTargetBalance(Double targetBalance) {
        this.targetBalance = targetBalance;
    }

    public Double getMinimumBalance() {
        return minimumBalance;
    }

    public void setMinimumBalance(Double minimumBalance) {
        this.minimumBalance = minimumBalance;
    }

    public String getSweepDirection() {
        return sweepDirection;
    }

    public void setSweepDirection(String sweepDirection) {
        this.sweepDirection = sweepDirection;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public PoolMembership(Long membershipId, Long poolId, Long memberAccountId, Double targetBalance, Double minimumBalance, String sweepDirection, String status) {
        this.membershipId = membershipId;
        this.poolId = poolId;
        this.memberAccountId = memberAccountId;
        this.targetBalance = targetBalance;
        this.minimumBalance = minimumBalance;
        this.sweepDirection = sweepDirection;
        this.status = status;
    }

    public PoolMembership() {
    }

    @Override
    public String toString() {
        return "PoolMembership{" +
                "membershipId=" + membershipId +
                ", poolId=" + poolId +
                ", memberAccountId=" + memberAccountId +
                ", targetBalance=" + targetBalance +
                ", minimumBalance=" + minimumBalance +
                ", sweepDirection='" + sweepDirection + '\'' +
                ", status='" + status + '\'' +
                '}';
    }
}
