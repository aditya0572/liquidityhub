package org.cash.liquidityhub.controller;

import lombok.RequiredArgsConstructor;
import org.cash.liquidityhub.model.ConsolidatedCashReport;
import org.cash.liquidityhub.service.ConsolidatedCashReportService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/reports")
@RequiredArgsConstructor
public class ConsolidatedCashReportController {

    private final ConsolidatedCashReportService service;

    @PostMapping("/generate")
    public ConsolidatedCashReport generate() {
        return service.generate();
    }
}
