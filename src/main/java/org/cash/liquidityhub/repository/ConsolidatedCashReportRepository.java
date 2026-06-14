package org.cash.liquidityhub.repository;

import org.cash.liquidityhub.model.ConsolidatedCashReport;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

@Repository
public interface ConsolidatedCashReportRepository extends JpaRepository<ConsolidatedCashReport, Long> {
    List<ConsolidatedCashReport> findByReportDate(LocalDate reportDate);
}