package org.cash.liquidityhub.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class PoolStructure {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long poolId;

    private String poolName;
    private String poolType;
    private Long headerAccountId;
    private String currency;
    private String sweepFrequency;
    private String status;

    public Long getPoolId() {
        return poolId;
    }

    public void setPoolId(Long poolId) {
        this.poolId = poolId;
    }

    public String getPoolName() {
        return poolName;
    }

    public void setPoolName(String poolName) {
        this.poolName = poolName;
    }

    public String getPoolType() {
        return poolType;
    }

    public void setPoolType(String poolType) {
        this.poolType = poolType;
    }

    public Long getHeaderAccountId() {
        return headerAccountId;
    }

    public void setHeaderAccountId(Long headerAccountId) {
        this.headerAccountId = headerAccountId;
    }

    public String getCurrency() {
        return currency;
    }

    public void setCurrency(String currency) {
        this.currency = currency;
    }

    public String getSweepFrequency() {
        return sweepFrequency;
    }

    public void setSweepFrequency(String sweepFrequency) {
        this.sweepFrequency = sweepFrequency;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public PoolStructure(Long poolId, String poolName, String poolType, Long headerAccountId, String currency, String sweepFrequency, String status) {
        this.poolId = poolId;
        this.poolName = poolName;
        this.poolType = poolType;
        this.headerAccountId = headerAccountId;
        this.currency = currency;
        this.sweepFrequency = sweepFrequency;
        this.status = status;
    }

    public PoolStructure() {
    }

    @Override
    public String toString() {
        return "PoolStructure{" +
                "poolId=" + poolId +
                ", poolName='" + poolName + '\'' +
                ", poolType='" + poolType + '\'' +
                ", headerAccountId=" + headerAccountId +
                ", currency='" + currency + '\'' +
                ", sweepFrequency='" + sweepFrequency + '\'' +
                ", status='" + status + '\'' +
                '}';
    }
}
