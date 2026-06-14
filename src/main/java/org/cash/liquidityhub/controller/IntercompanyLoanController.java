package org.cash.liquidityhub.controller;

import lombok.RequiredArgsConstructor;
import org.cash.liquidityhub.model.IntercompanyLoan;
import org.cash.liquidityhub.service.IntercompanyLoanService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/loans")
@RequiredArgsConstructor
public class IntercompanyLoanController {

    private final IntercompanyLoanService service;

    @PostMapping
    public IntercompanyLoan create(@RequestBody IntercompanyLoan loan) {
        return service.create(loan);
    }
}