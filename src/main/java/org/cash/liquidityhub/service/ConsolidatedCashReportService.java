package org.cash.liquidityhub.service;

import lombok.RequiredArgsConstructor;
import org.cash.liquidityhub.model.ConsolidatedCashReport;
import org.cash.liquidityhub.repository.ConsolidatedCashReportRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDate;

@Service
@RequiredArgsConstructor
public class ConsolidatedCashReportService {

    private final ConsolidatedCashReportRepository repo;
    private final BankAccountService bankService;

    public ConsolidatedCashReport generate() {
        double totalCash = bankService.getTotalBalance();

        ConsolidatedCashReport report = new ConsolidatedCashReport();
        report.setReportDate(LocalDate.now());
        report.setTotalCashInHand(totalCash);
        report.setNetCashPosition(totalCash);
        report.setStatus("FINALISED");

        return repo.save(report);
    }
}