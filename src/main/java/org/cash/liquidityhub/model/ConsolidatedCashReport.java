package org.cash.liquidityhub.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

import java.time.LocalDate;

@Entity

public class ConsolidatedCashReport {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long reportId;

    private LocalDate reportDate;
    private String entityScope;
    private Double totalCashInHand;
    private Double totalBorrowings;
    private Double netCashPosition;
    private String fxExposureSummary;
    private Long generatedById;
    private String status;

    public Long getReportId() {
        return reportId;
    }

    public void setReportId(Long reportId) {
        this.reportId = reportId;
    }

    public LocalDate getReportDate() {
        return reportDate;
    }

    public void setReportDate(LocalDate reportDate) {
        this.reportDate = reportDate;
    }

    public String getEntityScope() {
        return entityScope;
    }

    public void setEntityScope(String entityScope) {
        this.entityScope = entityScope;
    }

    public Double getTotalCashInHand() {
        return totalCashInHand;
    }

    public void setTotalCashInHand(Double totalCashInHand) {
        this.totalCashInHand = totalCashInHand;
    }

    public Double getTotalBorrowings() {
        return totalBorrowings;
    }

    public void setTotalBorrowings(Double totalBorrowings) {
        this.totalBorrowings = totalBorrowings;
    }

    public Double getNetCashPosition() {
        return netCashPosition;
    }

    public void setNetCashPosition(Double netCashPosition) {
        this.netCashPosition = netCashPosition;
    }

    public String getFxExposureSummary() {
        return fxExposureSummary;
    }

    public void setFxExposureSummary(String fxExposureSummary) {
        this.fxExposureSummary = fxExposureSummary;
    }

    public Long getGeneratedById() {
        return generatedById;
    }

    public void setGeneratedById(Long generatedById) {
        this.generatedById = generatedById;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public ConsolidatedCashReport(Double netCashPosition, Long reportId, LocalDate reportDate, String entityScope, Double totalCashInHand, Double totalBorrowings, String fxExposureSummary, Long generatedById, String status) {
        this.netCashPosition = netCashPosition;
        this.reportId = reportId;
        this.reportDate = reportDate;
        this.entityScope = entityScope;
        this.totalCashInHand = totalCashInHand;
        this.totalBorrowings = totalBorrowings;
        this.fxExposureSummary = fxExposureSummary;
        this.generatedById = generatedById;
        this.status = status;
    }

    public ConsolidatedCashReport() {
    }

    @Override
    public String toString() {
        return "ConsolidatedCashReport{" +
                "reportId=" + reportId +
                ", reportDate=" + reportDate +
                ", entityScope='" + entityScope + '\'' +
                ", totalCashInHand=" + totalCashInHand +
                ", totalBorrowings=" + totalBorrowings +
                ", netCashPosition=" + netCashPosition +
                ", fxExposureSummary='" + fxExposureSummary + '\'' +
                ", generatedById=" + generatedById +
                ", status='" + status + '\'' +
                '}';
    }
}

